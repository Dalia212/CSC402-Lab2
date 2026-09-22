package edu.iau.cshj.csc402.csc402lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.iau.cshj.csc402.csc402lab2.ui.theme.AndroidGreen
import edu.iau.cshj.csc402.csc402lab2.ui.theme.Navy
import edu.iau.cshj.csc402.csc402lab2.ui.theme.ScreenBackground

@Composable
fun AttendanceCounter(modifier: Modifier = Modifier) {

    var count by remember { mutableStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ScreenBackground),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Navy)
                .padding(16.dp)
        ) {
            Text("Attendance Counter", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text("Task 8 - remember & state", color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
        }

        Spacer(modifier = Modifier.height(32.dp))

        //  STUDENTS PRESENT
        Text(
            text = "STUDENTS PRESENT",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = Color.Gray,
            letterSpacing = 2.sp
        )

        Spacer(modifier = Modifier.height(16.dp))


        Card(
            modifier = Modifier.size(120.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "$count",
                    fontWeight = FontWeight.Bold,
                    fontSize = 52.sp,
                    color = Navy
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))


        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            //  (-)
            Button(
                onClick = { if (count > 0) count-- },
                enabled = count > 0,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.LightGray,
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("-", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            }

            //  (+)
            Button(
                onClick = { if (count < 30) count++ },
                enabled = count < 30,
                colors = ButtonDefaults.buttonColors(
                    containerColor = AndroidGreen,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("+", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        //  (Reset)
        TextButton(
            onClick = { count = 0 },
            enabled = count > 0
        ) {
            Text("Reset", color = if (count > 0) Navy else Color.Gray)
        }

        Spacer(modifier = Modifier.height(24.dp))


        Text(
            text = if (count == 0) {
                "Tap + to check a student in."
            } else {
                "$count of 30 students checked in."
            },
            fontSize = 14.sp,
            color = Color.Gray
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AttendanceCounterPreview() {
    AttendanceCounter()
}