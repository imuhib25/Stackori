package com.intisarmuhib.stackori.models

import kotlinx.serialization.Serializable

@Serializable
data class VaultItem(
    val id: String? = null,
    val title: String,
    val content: String,
    val type: String, // "IDEA", "SNIPPET", "DOC"
    val tags: List<String>? = null,
    val user_id: String? = null
)