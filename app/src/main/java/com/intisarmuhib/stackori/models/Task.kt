package com.intisarmuhib.stackori.models

import kotlinx.serialization.Serializable

@Serializable
data class Task(
    val id: String? = null,
    val title: String,
    val status: String,
    val priority: String,
    val user_id: String? = null
)