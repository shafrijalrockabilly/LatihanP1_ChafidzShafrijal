// FILE: app/src/main/java/com/latihan/mobilelanjut/MainActivity.kt
package com.latihan.mobilelanjut

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                DashboardP1Screen()
            }
        }
    }
}

@Composable
fun DashboardP1Screen() {
    // Palet warna kustomisasi (Indigo)
    val themeColor = Color(0xFF3730A3)
    val cardTint = Color(0xFFEEF2FF)
    val bgColor = Color(0xFFF8FAFC)

    val nama = stringResource(R.string.student_name)
    val nim = stringResource(R.string.student_nim)
    val kelas = stringResource(R.string.student_class)
    val targetTitle = stringResource(R.string.learning_target_title)
    val targetDesc = stringResource(R.string.learning_target_desc)

    var klikCount by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColor)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Kartu Identitas Mahasiswa
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = themeColor),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.22f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = nama.take(2).uppercase(),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                }
                Spacer(Modifier.width(14.dp))
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = nama,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                    Text(
                        text = "$nim • $kelas",
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 12.sp
                    )
                }
            }
        }

        // 2. Kartu Info Proyek
        ElevatedCard(
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Informasi Proyek Latihan P1",
                    fontWeight = FontWeight.Bold,
                    color = themeColor
                )
                Text("Package: com.latihan.mobilelanjut", fontSize = 13.sp)
                Text("Status Tombol Uji: Diklik $klikCount kali", fontSize = 13.sp)
            }
        }

        // 3. Tombol Uji Klik & Logcat
        Button(
            onClick = {
                klikCount++
                Log.d("LatihanP1", "Tombol diklik ke-$klikCount oleh $nama ($nim)")
            },
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = themeColor),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Uji Klik & Catat ke Logcat ($klikCount)")
        }

        // 4. Kartu Target Belajar (Pengembangan Mandiri)
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = cardTint),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = targetTitle,
                    fontWeight = FontWeight.Bold,
                    color = themeColor,
                    fontSize = 15.sp
                )
                Text(
                    text = targetDesc,
                    color = Color(0xFF1E293B),
                    fontSize = 13.sp,
                    lineHeight = 19.sp
                )
            }
        }
    }
}