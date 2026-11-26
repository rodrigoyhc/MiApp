package com.example.miapp.state

data class CronosState(
    val cronometroActivo : Boolean = false,
    val showSaveButton : Boolean = false,
    val showTextField : Boolean = false,
    val title : String = ""
)
