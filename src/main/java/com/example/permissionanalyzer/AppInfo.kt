package com.example.permissionanalyzer

data class AppInfo(
    val appName: String,
    val packageName: String,
    val permissions: List<String>
)