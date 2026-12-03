package com.example.kdragonball.shared

import android.content.Context
import androidx.core.os.bundleOf
import com.example.kdragonball.shared.analytics.AnalyticsEvent
import com.example.kdragonball.shared.analytics.AnalyticsProperty
import com.example.kdragonball.shared.analytics.AnalyticsTracker
import com.google.firebase.FirebaseApp
import com.google.firebase.analytics.FirebaseAnalytics

/**
 * [AnalyticsTracker] backed by Firebase Analytics on Android.
 *
 * If Firebase isn't configured (no google-services.json), every call is a no-op instead of crashing.
 */
class AndroidFirebaseAnalytics(private val context: Context) : AnalyticsTracker {
    private val analytics: FirebaseAnalytics? by lazy {
        if (FirebaseApp.getApps(context).isEmpty()) null else FirebaseAnalytics.getInstance(context)
    }

    override fun setEnabled(enabled: Boolean) {
        analytics?.setAnalyticsCollectionEnabled(enabled)
    }

    override fun setUserId(userId: String) {
        analytics?.setUserId(userId)
    }

    override fun setProperty(property: AnalyticsProperty) {
        analytics?.setUserProperty(property.name, property.value)
    }

    override fun track(event: AnalyticsEvent) {
        val params = bundleOf(*event.parameters.map { it.name to it.value }.toTypedArray())
        analytics?.logEvent(event.name, params)
    }
}
