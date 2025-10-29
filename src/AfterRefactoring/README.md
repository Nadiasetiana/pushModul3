# Sistem Booking Futsal
Sistem untuk mengelola pemesanan lapangan futsal dengan sistem diskon otomatis.

## Deskripsi
Sistem Booking Futsal adalah program Java sederhana yang memungkinkan pengguna untuk:
- Melihat daftar lapangan futsal yang tersedia
- Membuat booking lapangan
- Melihat daftar riwayat booking yang sudah dibuat
- Mendapatkan diskon otomatis untuk booking ≥ 3 jam

## Fitur
1. Manajemen Lapangan
- Lapangan A: Vinyl - Rp 100.000/jam
- Lapangan B: Rumput Sintetis - Rp 150.000/jam
- Lapangan C: Vinyl - Rp 120.000/jam

2. Sistem Booking
- Input data pemesan (nama, no telp)
- Pilih tanggal dan jam booking
- Validasi jam operasional (08:00 - 22:00)
- Perhitungan biaya otomatis

3. Diskon Otomatis
- Diskon 10% untuk booking ≥ 3 jam
- Diterapkan secara otomatis saat checkout

4. Riwayat Booking
- Lihat semua booking yang sudah dibuat
- Detail lengkap: pemesan, lapangan, tanggal, jam, total biaya

## Cara Penggunaan
Membuat Booking Baru
1. Pilih menu
2. Booking Lapangan**
3. Pilih ID lapangan (1-3)
4. Masukkan data pemesan:
    - Nama pemesan
    - Nomor telepon
    - Tanggal (format: DD-MM-YYYY)
    - Jam mulai (08-22)
    - Jam selesai (08-22)
5. Sistem akan menghitung total biaya dan menampilkan bukti booking
**Perhitungan:**
- Harga: Rp 150.000/jam
- Durasi: 3 jam
- Subtotal: Rp 450.000
- Diskon 10%: Rp 45.000
- **Total: Rp 405.000**

