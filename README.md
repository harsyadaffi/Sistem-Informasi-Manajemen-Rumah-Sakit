# 🏥 Sistem Informasi Rawat Inap - RSUD Cibinong

Aplikasi desktop manajemen rawat inap rumah sakit berbasis Java Swing dengan koneksi database MySQL.

## Fitur
- Manajemen data Pasien
- Manajemen data Dokter
- Manajemen data Kamar (status available/occupied)
- Pendaftaran Rawat Inap
- Proses Pembayaran (otomatis hitung tarif × lama inap)

## Teknologi
| Tool | Versi |
|------|-------|
| Java JDK | 17 |
| NetBeans IDE | 29 |
| MySQL Connector/J | 9.6.0 |
| XAMPP (MySQL) | - |

## Cara Menjalankan
1. Import database: buat database `rawat_inap` di phpMyAdmin
2. Sesuaikan path MySQL Connector di Libraries NetBeans
3. Jalankan XAMPP, aktifkan MySQL
4. Clean and Build → Run di NetBeans

## Database
- `pasien` — data pasien
- `dokter` — data dokter
- `kamar` — data kamar + status
- `rawat_inap` — data pendaftaran rawat inap
- `pembayaran` — data transaksi pembayaran
