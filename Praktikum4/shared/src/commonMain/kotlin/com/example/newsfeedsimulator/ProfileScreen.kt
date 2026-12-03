package com.example.newsfeedsimulator

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

// Stateless: menerima nilai, melaporkan ketikan (state hoisting)
@Composable
fun KolomEdit(label: String, value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth()
    )
}

// Stateless: semua nilai dari luar, semua aksi dilaporkan ke atas
@Composable
fun EditProfileForm(
    draf: Profil,
    bisaSimpan: Boolean,
    onUbah: (Profil) -> Unit,
    onSimpan: () -> Unit,
    onBatal: () -> Unit
) {
    ProfileCard(title = "Edit Profile") {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            KolomEdit("Nama", draf.nama) { onUbah(draf.copy(nama = it)) }
            KolomEdit("Status", draf.status) { onUbah(draf.copy(status = it)) }
            KolomEdit("About Me", draf.tentang) { onUbah(draf.copy(tentang = it)) }
            KolomEdit("Email", draf.email) { onUbah(draf.copy(email = it)) }
            KolomEdit("Phone", draf.telepon) { onUbah(draf.copy(telepon = it)) }
            KolomEdit("Location", draf.lokasi) { onUbah(draf.copy(lokasi = it)) }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onBatal, modifier = Modifier.weight(1f)) {
                    Text("Batal")
                }
                Button(onClick = onSimpan, enabled = bisaSimpan, modifier = Modifier.weight(1f)) {
                    Text("Simpan")
                }
            }
        }
    }
}

@Composable
fun ProfileApp(vm: ProfileViewModel = viewModel { ProfileViewModel() }) {
    val state by vm.uiState.collectAsState()

    MaterialTheme(colorScheme = if (state.darkMode) darkColorScheme() else lightColorScheme()) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "My Profile App",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.weight(1f)
                    )
                    Text("Dark mode", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.width(8.dp))
                    Switch(checked = state.darkMode, onCheckedChange = { vm.toggleDarkMode() })
                }

                val p = state.profil
                ProfileHeader(name = p.nama, status = p.status)

                if (state.sedangEdit) {
                    EditProfileForm(
                        draf = state.draf,
                        bisaSimpan = state.bisaSimpan,
                        onUbah = vm::ubahDraf,
                        onSimpan = vm::simpan,
                        onBatal = vm::batal
                    )
                } else {
                    ProfileCard(title = "About Me") {
                        Text(p.tentang, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Spacer(Modifier.height(16.dp))
                    ProfileCard(title = "Contact Information") {
                        InfoItem(icon = "📧", label = "Email", value = p.email)
                        InfoItem(icon = "📱", label = "Phone", value = p.telepon)
                        InfoItem(icon = "📍", label = "Location", value = p.lokasi)
                    }
                    Spacer(Modifier.height(24.dp))
                    Button(
                        onClick = vm::mulaiEdit,
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Edit Profile", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}