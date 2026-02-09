package com.example.clone_bookmark_app.ui.screens.onboarding

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.clone_bookmark_app.data.repositry.OnboardingRepo
import com.example.clone_bookmark_app.ui.screens.onboarding.model.onboardingSteps

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class OnboardingViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val onboardingRepo = OnboardingRepo(application)

    private val _currentStep = MutableStateFlow(0)
    val currentStep: StateFlow<Int> = _currentStep

    // ⭐ move data here (UI should not access directly)
    val steps = onboardingSteps
    val totalSteps = steps.size

    fun nextStep(onFinished: () -> Unit) {
        if (_currentStep.value < totalSteps - 1) {
            _currentStep.value++
        } else {
            onboardingRepo.setOnboardingComplete()
            onFinished()
        }
    }

    fun previousStep() {
        if (_currentStep.value > 0) _currentStep.value--
    }
}
