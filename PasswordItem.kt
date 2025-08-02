package com.secure.passagent.data.model

data class PasswordItem(
    val id: Long,
    val title: String,
    val url: String,
    val username: String,
    val password: String,
    val tag: String,
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)