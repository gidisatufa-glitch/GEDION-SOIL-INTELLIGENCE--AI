package com.gedion.soilintelligence.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.gedion.soilintelligence.data.local.SoilAnalysisEntity
import com.gedion.soilintelligence.data.local.SoilDatabase
import com.gedion.soilintelligence.data.preferences.UserPreferencesRepository
import com.gedion.soilintelligence.domain.analyzer.LocalPreliminarySoilAnalyzer
import com.gedion.soilintelligence.domain.analyzer.SoilAnalyzerService
import com.gedion.soilintelligence.domain.model.AgroZone
import com.gedion.soilintelligence.domain.model.CropRecommendation
import com.gedion.soilintelligence.domain.model.SoilAnalysisInput
import com.gedion.soilintelligence.domain.model.SoilAnalysisReport
import com.gedion.soilintelligence.domain.model.SoilType
import com.gedion.soilintelligence.localization.AppLanguage
import com.gedion.soilintelligence.localization.AppStrings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SoilViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = SoilDatabase.getInstance(application).soilAnalysisDao()
    private val prefs = UserPreferencesRepository(application)
    private val analyzer: SoilAnalyzerService = LocalPreliminarySoilAnalyzer()

    val language: StateFlow<AppLanguage> = prefs.languageFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), AppLanguage.ENGLISH)

    val defaultZone: StateFlow<AgroZone> = prefs.defaultZoneFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), AgroZone.MIDLAND_WEYNA_DEGA)

    val onboardingDone: StateFlow<Boolean?> = prefs.onboardingDoneFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val history: StateFlow<List<SoilAnalysisReport>> = dao.observeAll()
        .map { list -> list.map { it.toDomain() } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _capturedImagePath = MutableStateFlow<String?>(null)
    val capturedImagePath: StateFlow<String?> = _capturedImagePath.asStateFlow()

    private val _activeReport = MutableStateFlow<SoilAnalysisReport?>(null)
    val activeReport: StateFlow<SoilAnalysisReport?> = _activeReport.asStateFlow()

    private val _selectedCropZone = MutableStateFlow(AgroZone.MIDLAND_WEYNA_DEGA)
    val selectedCropZone: StateFlow<AgroZone> = _selectedCropZone.asStateFlow()

    init {
        viewModelScope.launch {
            prefs.defaultZoneFlow.collect { zone ->
                _selectedCropZone.value = zone
            }
        }
    }

    fun setLanguage(lang: AppLanguage) {
        viewModelScope.launch {
            prefs.setLanguage(lang)
        }
    }

    fun setDefaultZone(zone: AgroZone) {
        viewModelScope.launch {
            prefs.setDefaultZone(zone)
            _selectedCropZone.value = zone
        }
    }

    fun completeWelcome() {
        viewModelScope.launch {
            prefs.markOnboardingDone()
        }
    }

    fun setCapturedImagePath(path: String?) {
        _capturedImagePath.value = path
    }

    fun setCropZone(zone: AgroZone) {
        _selectedCropZone.value = zone
    }

    fun runAndSaveAnalysis(
        input: SoilAnalysisInput,
        strings: AppStrings,
        onCompleted: (Long) -> Unit
    ) {
        viewModelScope.launch {
            val report = analyzer.analyze(input, strings)
            val newId = dao.insert(SoilAnalysisEntity.fromDomain(report))
            val savedReport = report.copy(id = newId)
            _activeReport.value = savedReport
            _selectedCropZone.value = savedReport.agroZone
            onCompleted(newId)
        }
    }

    fun openReport(report: SoilAnalysisReport) {
        _activeReport.value = report
        _selectedCropZone.value = report.agroZone
    }

    fun deleteReport(id: Long) {
        viewModelScope.launch {
            dao.deleteById(id)
            if (_activeReport.value?.id == id) {
                _activeReport.value = null
            }
        }
    }

    fun getCropRecommendations(strings: AppStrings): List<CropRecommendation> {
        val current = _activeReport.value
        val soilType = current?.soilType ?: SoilType.RED_NITISOL_LOAM
        val ph = current?.ph
        return analyzer.recommendCrops(
            soilType = soilType,
            agroZone = _selectedCropZone.value,
            ph = ph,
            strings = strings
        )
    }
}
