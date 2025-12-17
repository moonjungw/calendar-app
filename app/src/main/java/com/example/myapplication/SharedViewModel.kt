package com.example.myapplication

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf

class SharedViewModel {

    // 각 참여자가 올린 가능 시간대
    val availableTimes = mutableStateListOf<String>()

    // 최종 확정 시간
    val finalTime = mutableStateOf<String?>(null)
}

