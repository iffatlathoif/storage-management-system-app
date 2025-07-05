# Sistem Informasi Penitipan Gerobak Dagang dengan Pembayaran Bulanan
## Latar Belakang
Sebuah koperasi di perkotaan menyediakan layanan penitipan gerobak bagi para pedagang kaki lima. Para pedagang dapat menitipkan gerobaknya di berbagai lokasi penitipan dengan biaya bulanan tertentu yang ditentukan berdasarkan ukuran gerobak. Pihak koperasi ingin membangun sebuah sistem backend untuk mengelola data pedagang, gerobak, lokasi penitipan, transaksi penitipan, dan pembayaran.
## Tujuan
Anda diminta untuk membangun sistem backend (API dan database) dari aplikasi penitipan gerobak dagang, mulai dari desain basis data hingga pembuatan endpoint API untuk mengelola data dan proses bisnis.
Fitur Utama Sistem
1. Manajemen Pedagang
   -  Menambahkan data pedagang baru
   -  Melihat daftar dan detail pedagang
2. Manajemen Gerobak
   -  Mendaftarkan gerobak baru milik pedagang
   -  Gerobak memiliki ukuran: kecil atau besar
3. Manajemen Lokasi Penitipan
   -  Lokasi penitipan memiliki kapasitas maksimum
   -  Lokasi menyimpan informasi jam operasional
4. Transaksi Penitipan
   -  Penitipan dilakukan berdasarkan periode tanggal (minimal satu bulan)
   -  Gerobak tidak boleh dititipkan di lebih dari satu lokasi secara bersamaan
   -  Sistem harus menghitung biaya penitipan otomatis berdasarkan ukuran dan lama penitipan:
   -  Gerobak kecil: Rp 200.000 per bulan
   -  Gerobak besar: Rp 300.000 per bulan
5. Pembayaran
   -  Setiap transaksi penitipan harus dibayar
   -  Sistem harus mencatat metode pembayaran dan statusnya:
   -  Metode: tunai, transfer, qris
   -  Status: pending, lunas, gagal
6. Laporan dan Statistik
   -  Riwayat penitipan dan pembayaran per pedagang
   -  Laporan pendapatan bulanan
   -  Jumlah gerobak aktif yang sedang dititipkan
   -  Informasi kapasitas dan ketersediaan lokasi penitipan

## Tugas Anda
###  Desain Database Relasional
Buat desain skema database relasional dengan minimal tabel berikut:
1.	pedagang
2.	gerobak
3.	lokasi_penitipan
4.	transaksi_penitipan
5.	pembayaran
6.	admin (untuk login dan pengelolaan sistem) Desain harus menyertakan: 
      - Primary key dan foreign key
      - Tipe data yang sesuai
      - Constraint validasi (contoh: NOT NULL, ENUM, UNIQUE)
### Rancang dan Buat RESTful API
> Bangun minimal 12 endpoint API yang mencakup:
Endpoint Input
1. Menambahkan data pedagang
2.	Mendaftarkan gerobak 
3. Menambahkan lokasi penitipan 
4. Membuat transaksi penitipan 
5. Mencatat pembayaran
> Endpoint Output
1. Melihat semua pedagang, gerobak, dan lokasi 
2. Melihat riwayat penitipan per pedagang 
3. Melihat status pembayaran 
4. Melihat laporan pendapatan per bulan
> Logika Bisnis yang Harus Diimplementasikan
1. Tidak boleh menitipkan gerobak pada tanggal yang sama di dua tempat berbeda 
2. Sistem harus memvalidasi kapasitas maksimum lokasi penitipan 
3. Sistem menghitung biaya berdasarkan ukuran gerobak dan jumlah bulan penitipan 
4. Pembayaran harus bisa dicatat dan dicek statusnya


> Autentikasi dan Keamanan (Opsional + Nilai Tambahan)
1. Tambahkan sistem login admin menggunakan JWT 
2. Buat middleware untuk membatasi akses ke endpoint tertentu
> Contoh Studi Kasus 
- Seorang pedagang bernama Ibu Siti memiliki dua gerobak (1 besar dan 1 kecil). Ia menitipkan gerobak kecilnya selama 2 bulan di lokasi A. Biaya yang harus dibayar adalah 2 x 200.000 = Rp 400.000. Pembayaran dilakukan secara transfer dan berhasil (status: lunas). Ia ingin mencetak riwayat penitipan dan pembayaran gerobaknya dari dashboard koperasi.
________________________________________

Push di gitlab Enigma masing-masing dengan nama repo elimination-task-individu-java