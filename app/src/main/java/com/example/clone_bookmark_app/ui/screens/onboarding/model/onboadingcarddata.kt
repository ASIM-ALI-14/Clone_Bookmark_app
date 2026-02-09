package com.example.clone_bookmark_app.ui.screens.onboarding.model


import androidx.annotation.DrawableRes
import com.example.clone_bookmark_app.R

// 1. ADD preTitle HERE
data class CardData(
    val preTitle: String,
    val title: String,
    val description: String,
    @param:DrawableRes val image: Int
)
val onboardingSteps = listOf(
    CardData(
        preTitle = "Pixel Bookmarks", // ADD THIS
        title = "All your bookmarks in one place",
        description = "Save anything you like — from TikTok,\nInstagram, YouTube, or any app and link you\ncome across.",
        image = R.drawable.onboarding_1
    ),
    CardData(
        preTitle = "Pixel Bookmarks", // ADD THIS
        title = "Save from any app",
        description = "Use the share menu to bookmark links \n instantly - no extra steps",
        image = R.drawable.onboarding_2 // This is image 4
    ),
    CardData(
        preTitle = "Pixel Bookmarks", // ADD THIS
        title = "Stay organized with collections",
        description = "Group bookmarks into collections and sub-\ncollections for easy access.",
        image = R.drawable.onboarding_3 // This is image 2
    ),
    CardData(
        preTitle = "Pixel Bookmarks", // ADD THIS
        title = "All and More!!",
        description =
            "\u2606 Customize bookmark & collection styles\n\u2606 Organize bookmarks with tags\n\u2606 Backup your data safely\n\u2606 Set reminders or expiration dates\n\u2606 Pin collections & bookmarks\n\u2606 Lock or hide collections",
        image = R.drawable.onboarding_4 // This is image 3
    ),
)
