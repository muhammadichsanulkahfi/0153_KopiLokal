# KopiLokal Backend

Backend REST API KopiLokal menggunakan Node.js, Express, MySQL (XAMPP), JWT, dan bcrypt.

## 1. Persiapan database
1. Jalankan MySQL di XAMPP.
2. Buka phpMyAdmin.
3. Pilih menu Import dan impor `database/kopilokal.sql`.
   - Jika database `kopilokal` dan tabel `user` sudah ada, SQL menggunakan `IF NOT EXISTS`, sehingga tabel yang sudah ada tidak ditimpa.
   - Pastikan kolom `user.email` memiliki indeks UNIQUE. Jika belum, tambahkan melalui Structure > Index > UNIQUE.

## 2. Konfigurasi
Salin `.env.example` menjadi `.env`, lalu sesuaikan konfigurasi MySQL. Untuk XAMPP default biasanya:
- DB_HOST=localhost
- DB_PORT=3306
- DB_USER=root
- DB_PASSWORD= (kosong jika belum diatur)
- DB_NAME=kopilokal

Ganti kedua JWT secret dengan nilai acak yang panjang dan berbeda.

## 3. Instalasi dan menjalankan
```bash
npm install
npm run dev
```
Tes `http://localhost:5000/health`.

## Endpoint
Semua endpoint API menggunakan prefix `/api/v1`.

| Method | Endpoint | Akses |
|---|---|---|
| POST | /auth/register | Publik |
| POST | /auth/login | Publik |
| POST | /auth/refresh | Publik |
| POST | /auth/logout | Login |
| GET | /kategori | Publik |
| POST/PUT/DELETE | /kategori | Admin |
| GET | /coffee | Publik |
| GET | /coffee/:id | Publik |
| POST/PUT/DELETE | /coffee | Admin |
| POST | /pesanan | Login |
| GET | /pesanan/me | Login |
| PATCH | /pesanan/:id/status | Admin |
| POST | /transaksi | Login |
| GET | /transaksi/me | Login |
| PATCH | /transaksi/:id/status | Admin |

Untuk endpoint admin, ubah role akun admin menjadi `admin` melalui phpMyAdmin setelah akun dibuat.

## Catatan
- API ini merupakan starter backend dan perlu diuji dengan data serta aplikasi Android.
- Checkout menerima `items`, contoh:
```json
{
  "items": [
    { "coffee_id": 1, "jumlah": 2 },
    { "coffee_id": 2, "jumlah": 1 }
  ]
}
```
- Transaksi hanya mencatat metode dan status pembayaran; belum terhubung ke payment gateway.
- Nama tabel dan kolom mengikuti rancangan tabel KopiLokal: `user`, `kategori`, `coffee`, `pesanan`, `detail_pesanan`, `transaksi`.
