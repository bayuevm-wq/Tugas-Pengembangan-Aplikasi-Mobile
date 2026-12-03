package com.example.newsfeedsimulator

data class Profil(
    val nama: String = "Bayu Setiawan",
    val status: String = "Informatics Student",
    val tentang: String = "Saya adalah mahasiswa Teknik Informatika yang tertarik pada pengembangan aplikasi mobile.",
    val email: String = "bayu.evm@gmail.com",
    val telepon: String = "0895392463781",
    val lokasi: String = "Lampung, Indonesia"
)

data class ProfileUiState(
    val profil: Profil = Profil(),
    val draf: Profil = Profil(),
    val sedangEdit: Boolean = false,
    val darkMode: Boolean = false
) {
    // Dihitung, tidak disimpan: tombol Simpan hanya aktif kalau nama terisi dan email valid
    val bisaSimpan: Boolean
        get() = draf.nama.isNotBlank() && draf.email.contains("@")
}