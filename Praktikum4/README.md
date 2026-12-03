# Praktikum 4 — My Profile App dengan ViewModel

## Identitas

**Nama:** Bayu Setiawan  
**NIM:** 124140177  
**Mata Kuliah:** Pengembangan Aplikasi Mobile  
**Praktikum:** Minggu 4

## Deskripsi

Pengembangan My Profile App dari Praktikum 3 dengan pola **MVVM**:
state layar dipindah ke `ProfileViewModel`, profil bisa diedit, dan
tersedia dark mode yang disimpan di ViewModel.

## Fitur

| Fitur | Penerapan |
|-------|-----------|
| **ProfileUiState** | Satu data class untuk seluruh layar: `profil`, `draf`, `sedangEdit`, `darkMode`, dan `bisaSimpan` yang dihitung |
| **ProfileViewModel** | `MutableStateFlow` private, `StateFlow` publik, perubahan lewat `update { it.copy(...) }` |
| **Edit profil** | `EditProfileForm` dan `KolomEdit` stateless (state hoisting): nilai turun, event naik ke ViewModel |
| **Validasi** | Tombol Simpan aktif hanya jika nama terisi dan email mengandung `@` |
| **Dark mode** | Switch di atas layar, nilai `darkMode` disimpan di ViewModel sehingga tetap saat layar diputar |
| **Komponen reusable** | `ProfileHeader`, `InfoItem`, `ProfileCard` dari Praktikum 3 dipakai ulang tanpa diubah |

## Struktur

```
shared/src/commonMain/kotlin/com/example/newsfeedsimulator/
├── App.kt              → Entry point, memanggil ProfileApp()
├── ProfileApp.kt       → Komponen reusable: ProfileHeader, InfoItem, ProfileCard
├── ProfileScreen.kt    → ProfileApp (layar), EditProfileForm, KolomEdit
├── ProfileUiState.kt   → Profil dan ProfileUiState
└── ProfileViewModel.kt → ProfileViewModel
```

## Alur Data

```
ProfileViewModel (uiState: StateFlow)
      │ state turun                ▲ event naik
      ▼                            │
ProfileApp ── EditProfileForm ── KolomEdit
             (onUbah, onSimpan, onBatal, toggleDarkMode)
```

## Screenshot

![Screenshot](screenshot.png)