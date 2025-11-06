package com.example.projectapi.Model

data class Post(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String
)

class User(
    val userName: String,
    val email: String,
    val password: String
)