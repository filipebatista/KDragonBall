package com.example.kdragonball.shared.di

import com.example.kdragonball.shared.IosFirebaseAnalytics
import com.example.kdragonball.shared.analytics.AnalyticsTracker
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformModule: Module =
    module {
        single<AnalyticsTracker> { IosFirebaseAnalytics() }
    }
