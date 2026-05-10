package com.intisarmuhib.stackori.models

import kotlinx.serialization.Serializable

@Serializable
data class Project(
    val id: String? = null,
    val name: String,
    val description: String,
    val status: String,
    val user_id: String? = null
)