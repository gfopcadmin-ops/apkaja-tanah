# Kalkulator Luas Tanah — APK Aja

**Persegi panjang/persegi**: panjang × lebar (meter). — aplikasi Android offline buatan [APK Aja](https://apkaja.com/apk/kalkulator-tanah/). Tanpa iklan, tanpa pelacakan, tanpa izin apa pun.

## Fitur

- **Persegi panjang/persegi**: panjang × lebar (meter).
- **Tanah 4 sisi tidak beraturan**: masukkan sisi A, B, C, D dan satu diagonal; luas = segitiga A-B-diagonal + segitiga C-D-diagonal (rumus Heron).
- **Konversi satuan**: m², bata/ubin/ru/tumbak (patokan 14 m² atau 14,0625 m²), are, hektare, dan bau.
- **Tanpa iklan, tanpa izin, tanpa internet**.

## Patokan perhitungan

| Satuan | Nilai |
|---|---|
| 1 ubin = 1 ru = 1 tumbak | ±14 m² (tepat 3,75 × 3,75 m = 14,0625 m²) |
| 1 are | 100 m² |
| 1 hektare | 10.000 m² |
| 1 bau | ±7.096 m² (500 ubin) |

Nilai bata/tumbak/ru bisa berbeda antardaerah; pilih patokan yang biasa dipakai setempat. Untuk transaksi resmi, luas di sertifikat/BPN yang berlaku.

## Unduh

APK resmi hanya dirilis lewat **GitHub Releases** repositori ini:

- [Rilis terbaru](../../releases/latest) — `apkaja-tanah-1.0.0.apk` + `.sha256`
- Halaman informasi & tautan: https://apkaja.com/apk/kalkulator-tanah/

Verifikasi file setelah diunduh:

```bash
sha256sum apkaja-tanah-1.0.0.apk
```

Bandingkan dengan isi `apkaja-tanah-1.0.0.apk.sha256` di halaman rilis.

## Kompatibilitas

| | |
|---|---|
| Paket | `com.apkaja.tanah` |
| Versi | 1.0.0 (versionCode 1) |
| Android minimal | 7.0 (API 24) |
| Target SDK | 35 (Android 15) |
| Lisensi | MIT |
| Izin | tidak ada |
| Ukuran APK | ±50 KB |

## Privasi

Semua data (isian terakhir) disimpan lokal memakai `SharedPreferences`. Aplikasi tidak memiliki izin internet dan tidak mengirim data ke mana pun.

## Struktur proyek

```
AndroidManifest.xml          manifest (tanpa izin)
app.json                     metadata build (versionCode/versionName/minSdk/targetSdk)
res/values/strings.xml       nama aplikasi
res/mipmap-*/ic_launcher.png ikon peluncur
src/com/apkaja/tanah/MainActivity.java
```

Aplikasi ini ditulis dengan **Java 8 murni + Android framework** (tanpa AndroidX, tanpa Gradle) agar mudah diaudit dan APK-nya kecil. UI disusun programatik di `MainActivity.java`.

## Cara build

Prasyarat: JDK 17, Android SDK build-tools 35.0.0 + platform `android-35`. Skrip yang dipakai APK Aja ada di `tools/build_apk.py` (aapt2 → javac → d8 → zipalign → apksigner):

```bash
python build_apk.py path/ke/proyek-ini
# hasil: dist/tanah-1.0.0.apk + dist/tanah-1.0.0.apk.sha256
```

APK publik ditandatangani dengan kunci rilis APK Aja (bukan kunci debug). Jika kamu build sendiri, tanda tangan akan berbeda sehingga harus uninstall dulu sebelum memasang build lain.

## English

**Land Area Calculator** — offline Android app for rectangular and irregular 4-sided land area (Heron's formula via diagonal) with conversions to m², bata/ubin/ru/tumbak, are, hectare and bau. No ads, no permissions, no internet. MIT.

## Lisensi

[MIT](LICENSE) © 2026 APK Aja (apkaja.com)
