package com.example.myapplication

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.util.*

@Composable
fun AppointmentCreateScreen() {

    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    //기본정보
    var title by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var startTime by remember { mutableStateOf("") }
    var endTime by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }

    //참여자(firebase 연동)
    var participants by remember { mutableStateOf<List<String>>(emptyList()) }

    //시간 겹침 경고
    var showOverlapWarning by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {

        Text("약속 생성", style = MaterialTheme.typography.titleLarge)

        //제목
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("제목") },
            modifier = Modifier.fillMaxWidth()
        )

       //날짜선택
        Button(onClick = {
            DatePickerDialog(
                context,
                { _, y, m, d ->
                    date = "${y}년 ${m + 1}월 ${d}일"
                    checkTimeOverlap(date, startTime, endTime) {
                        showOverlapWarning = it
                    }
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }) {
            Text(if (date.isEmpty()) "날짜 선택" else date)
        }

        //시작 시간
        Button(onClick = {
            TimePickerDialog(
                context,
                { _, h, min ->
                    startTime = String.format("%02d:%02d", h, min)
                    checkTimeOverlap(date, startTime, endTime) {
                        showOverlapWarning = it
                    }
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true
            ).show()
        }) {
            Text(if (startTime.isEmpty()) "시작 시간" else "시작: $startTime")
        }

        //종료시간
        Button(onClick = {
            TimePickerDialog(
                context,
                { _, h, min ->
                    endTime = String.format("%02d:%02d", h, min)
                    checkTimeOverlap(date, startTime, endTime) {
                        showOverlapWarning = it
                    }
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true
            ).show()
        }) {
            Text(if (endTime.isEmpty()) "종료 시간" else "종료: $endTime")
        }

        //자동경고
        if (showOverlapWarning) {
            Text(
                "⚠️ 선택한 시간에 이미 일정이 있을 수 있어요",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }

        //위치
        OutlinedTextField(
            value = location,
            onValueChange = { location = it },
            label = { Text("위치") },
            modifier = Modifier.fillMaxWidth()
        )

        //참여자
        Text("참여자", style = MaterialTheme.typography.titleSmall)

        if (participants.isEmpty()) {
            Text(
                "참여자가 없습니다 (Firebase 연동 예정)",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.outline
            )
        }

            //단체일정
        if (participants.size >= 2) {
            Text(
                "👥 단체 일정",
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.bodySmall
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        //저장
        Button(
            onClick = {
                // 🔥 실제 앱에서는 여기서
                // ViewModel → Firebase에 일정 저장
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("저장")
        }
    }
}


 //시간 겹침 검사
 //현재는 서버 연동 전 구조만 유지
 // Firebase 연동 시 이 함수 안에서 쿼리로 대체

fun checkTimeOverlap(
    date: String,
    start: String,
    end: String,
    onResult: (Boolean) -> Unit
) {
    if (date.isNotEmpty() && start.isNotEmpty() && end.isNotEmpty()) {
        onResult(false) // 실제 로직은 Firebase에서 처리
    }
}
