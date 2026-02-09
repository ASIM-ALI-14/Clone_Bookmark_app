package com.example.clone_bookmark_app.data.repositry

import android.content.Context
import androidx.core.content.edit

class OnboardingRepo(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    companion object {
        private const val PREFS_NAME = "onboarding"
        private const val KEY_COMPLETE = "complete"
    }

    /** Check if onboarding is completed */
    fun isOnboardingComplete(): Boolean =
        prefs.getBoolean(KEY_COMPLETE, false)

    /** Mark onboarding as completed */
    fun setOnboardingComplete() {
        prefs.edit { putBoolean(KEY_COMPLETE, true) }
    }
}
