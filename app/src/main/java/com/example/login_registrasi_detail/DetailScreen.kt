package com.example.login_registrasi_detail

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DetailScreen(
    nim: String,
    nama: String,
    email: String,
    onDaftarBaru: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.Start
    ) {
        Text("DETAIL", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(24.dp))

        Text("NIM   : $nim", fontSize = 18.sp)
        Text("Nama  : $nama", fontSize = 18.sp)
        Text("Email : $email", fontSize = 18.sp)

        Spacer(Modifier.height(24.dp))
        Button(onClick = onDaftarBaru, modifier = Modifier.fillMaxWidth()) {
            Text("DAFTAR")
        }
    }
}
