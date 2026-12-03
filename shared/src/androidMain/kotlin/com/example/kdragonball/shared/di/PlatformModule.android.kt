package com.example.kdragonball.shared.di

import android.content.Context
import com.example.kdragonball.shared.AndroidFirebaseAnalytics
import com.example.kdragonball.shared.analytics.AnalyticsTracker
import org.koin.core.module.Module
import org.koin.dsl.module

// Requires the app to call `androidContext(...)` when starting Koin.
actual val platformModule: Module =
    module {
        single<AnalyticsTracker> { AndroidFirebaseAnalytics(get<Context>()) }
    }
