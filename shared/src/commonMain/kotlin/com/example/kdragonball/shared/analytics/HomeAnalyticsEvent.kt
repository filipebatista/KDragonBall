package com.example.kdragonball.shared.analytics

/**
 * Represents the analytics event triggered when the user views the home screen.
 * This event does not track any additional parameters.
 */
class HomeAnalyticsEvent : AnalyticsEvent("home_screen_view", emptySet())
