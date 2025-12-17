package com.example.myapplication

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun GroupScheduleScreen(
    navController: NavController,
    sharedViewModel: SharedViewModel
) {
    var selectedTime by remember { mutableStateOf<String?>(null) }

    Column(Modifier.padding(16.dp)) {

        Text("단체 일정 조율", style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(16.dp))

        Text("가능한 시간대")

        sharedViewModel.availableTimes.forEach { time ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp)
                    .clickable { selectedTime = time },
                colors = CardDefaults.cardColors(
                    containerColor =
                    if (selectedTime == time) MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.surface
                )
            ) {
                Text(
                    text = time,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        Button(
            enabled = selectedTime != null,
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                sharedViewModel.finalTime.value = selectedTime
                println("단체 약속 확정: $selectedTime")
                navController.popBackStack() // 4페이지로 복귀
            }
        ) {
            Text("약속 확정")
        }

        Spacer(Modifier.height(8.dp))

        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                navController.popBackStack()
            }
        ) {
            Text("재조율")
        }
    }
}
