package com.example.kdragonball.shared

import com.example.kdragonball.shared.analytics.AnalyticsEvent
import com.example.kdragonball.shared.analytics.AnalyticsProperty
import com.example.kdragonball.shared.analytics.AnalyticsTracker
import kotlinx.cinterop.ExperimentalForeignApi
import swiftPMImport.KDragonBall.shared.FIRAnalytics

@OptIn(ExperimentalForeignApi::class)
class IosFirebaseAnalytics : AnalyticsTracker {
    override fun setEnabled(enabled: Boolean) {
        FIRAnalytics.setAnalyticsCollectionEnabled(enabled)
    }

    override fun setUserId(userId: String) {
        FIRAnalytics.setUserID(userId)
    }

    override fun setProperty(property: AnalyticsProperty) {
        FIRAnalytics.setUserPropertyString(property.value, forName = property.name)
    }

    override fun track(event: AnalyticsEvent) {
        val parameters = event.parameters.associate { it.name to it.value }
        FIRAnalytics.logEventWithName(event.name, parameters = parameters as Map<Any?, *>)
    }
}
