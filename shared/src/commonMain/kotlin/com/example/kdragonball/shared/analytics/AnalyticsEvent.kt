package com.example.kdragonball.shared.analytics

/**
 * Base class for all tracking events within the application.
 *
 * @property name The unique identifier for the event.
 * @property parameters A set of [EventParameter]s providing additional context for the event.
 */
sealed class AnalyticsEvent(val name: String, val parameters: Set<EventParameter>)

/**
 * A key-value pair used to provide metadata for an [AnalyticsEvent].
 *
 * @property name The key of the parameter.
 * @property value The string representation of the parameter value.
 */
data class EventParameter(val name: String, val value: String)

/**
 * Represents a global property or user trait that persists across multiple events.
 * Used for user segmentation and filtering.
 *
 * @property name The name of the property.
 * @property value The value assigned to the property.
 */
class AnalyticsProperty(val name: String, val value: String)
