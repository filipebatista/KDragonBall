package com.example.kdragonball.shared.analytics

/**
 * Interface defining the contract for tracking user interactions and application state.
 */
interface AnalyticsTracker {
    /**
     * Enables or disables analytics collection.
     *
     * @param enabled True to allow data collection, false to opt-out.
     */
    fun setEnabled(enabled: Boolean)

    /**
     * Associates a unique identifier with the current user session.
     *
     * @param userId The unique ID of the user.
     */
    fun setUserId(userId: String)

    /**
     * Sets a global user property that persists across multiple events.
     */
    fun setProperty(property: AnalyticsProperty)

    /**
     * Logs a specific user action or application event.
     */
    fun track(event: AnalyticsEvent)
}
