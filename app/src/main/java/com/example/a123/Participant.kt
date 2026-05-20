package com.example.a123

import java.io.Serializable

data class Participant(
    val fullName: String,
    val position: String,
    val nsName: String,
    val date: String
) : Serializable