package com.example.kdragonball.shared.di

import org.koin.core.module.Module

/**
 * Platform-specific Koin bindings (e.g. the Firebase-backed `AnalyticsTracker`).
 * Included in [sharedModules], so apps get them without extra setup.
 */
expect val platformModule: Module
