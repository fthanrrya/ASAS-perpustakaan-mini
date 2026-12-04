# 📚 PUSTAKA PUSAKA
### Projek ASAS – Perpustakaan Mini

---

## 1. Identitas Pembuat

- **Nama:** Fathan Nararya Athaya
- **Absen:** 16
- **Kelas:** X-PPLG
- **Projek:** kejuruan PPLG
---

## 2. Deskripsi Projek

PUSTAKA PUSAKA merupakan aplikasi Perpustakaan Mini yang dirancang untuk membantu pengelolaan data buku, peminjaman buku, pengembalian buku, serta pencatatan riwayat aktivitas perpustakaan.

Aplikasi ini memiliki dua jenis pengguna, yaitu **Admin** dan **Member**.

## 3. Tujuan Aplikasi

- Mempermudah pengelolaan data buku.
- Mempermudah proses peminjaman dan pengembalian buku.
- Menampilkan informasi ketersediaan buku.
- Mencatat riwayat aktivitas perpustakaan.

## 4. Fitur Aplikasi

### A. Fitur Admin

| No | Fitur | Penjelasan |
|---|---|---|
| 1 | Beranda | Menampilkan halaman utama Admin. |
| 2 | Tampilan Buku | Menampilkan daftar seluruh buku. |
| 3 | Tambah Buku | Menambahkan data buku baru. |
| 4 | Ubah Buku | Mengubah informasi buku. |
| 5 | Hapus Buku | Menghapus data buku. |
| 6 | Riwayat Aktivitas | Melihat catatan aktivitas perpustakaan. |
| 7 | Logout | Keluar dari akun Admin. |

### B. Fitur Member

| No | Fitur | Penjelasan |
|---|---|---|
| 1 | Beranda | Menampilkan halaman utama Member. |
| 2 | Tampilan Buku | Melihat daftar dan status buku. |
| 3 | Pinjam Buku | Melakukan peminjaman buku. |
| 4 | Kembalikan Buku | Melakukan pengembalian buku. |
| 5 | Riwayat Aktivitas | Melihat riwayat peminjaman dan pengembalian. |
| 6 | Logout | Keluar dari akun Member. |

## 5. Penjelasan Logika Pemrograman

### 1. Pemilihan Akun

Pengguna dapat memilih masuk sebagai Admin atau Member.

- Admin diarahkan ke menu Admin.
- Member diarahkan ke menu Member.
- Keluar digunakan untuk menghentikan program.

### 2. Pengelolaan Data Buku

Data buku memiliki informasi:
- ID Buku
- Judul Buku
- Penulis
- Status Buku

Status buku terdiri dari:
- TERSEDIA
- DIPINJAM

### 3. Tambah Buku

1. Admin memilih menu Tambah Buku.
2. Memasukkan judul buku.
3. Memasukkan nama penulis.
4. Sistem memberikan ID buku.
5. Status buku otomatis menjadi TERSEDIA.
6. Data disimpan ke dalam daftar buku.

### 4. Ubah Buku

1. Admin memasukkan ID buku.
2. Sistem mencari buku berdasarkan ID.
3. Jika ditemukan, Admin dapat mengubah judul atau penulis.
4. Jika tidak ditemukan, sistem menampilkan pesan kesalahan.

### 5. Hapus Buku

1. Admin memasukkan ID buku.
2. Sistem mencari data buku.
3. Admin mengonfirmasi penghapusan.
4. Jika disetujui, data buku dihapus.

### 6. Peminjaman Buku

1. Member memasukkan ID buku.
2. Sistem mencari data buku.
3. Sistem memeriksa status buku.
4. Jika tersedia, Member memasukkan nama peminjam.
5. Peminjaman dikonfirmasi.
6. Status buku berubah menjadi DIPINJAM.
7. Aktivitas dicatat ke dalam riwayat.

### 7. Pengembalian Buku

1. Member memilih menu pengembalian.
2. Sistem mencari data peminjaman.
3. Jika peminjaman ditemukan, proses pengembalian dilakukan.
4. Status buku berubah menjadi TERSEDIA.
5. Aktivitas pengembalian dicatat.

### 8. Riwayat Aktivitas

Digunakan untuk mencatat:
- Nama peminjam.
- ID dan judul buku.
- Aktivitas peminjaman.
- Aktivitas pengembalian.

## 6. Konsep Pemrograman yang Digunakan

| Konsep | Fungsi |
|---|---|
| Variabel | Menyimpan data. |
| Tipe Data | Menentukan jenis data. |
| Struct | Mengelompokkan data buku. |
| Array | Menyimpan banyak data buku. |
| If-Else | Menentukan kondisi program. |
| Switch-Case | Mengatur pilihan menu. |
| Looping | Mengulang menu program. |
| Function | Memisahkan program berdasarkan fitur. |

## 7. Rancangan Tampilan Aplikasi

Desain aplikasi dibuat menggunakan Figma dengan kombinasi warna cokelat keemasan, abu-abu, dan putih.

Halaman yang dirancang:
1. Homepage / Pemilihan Akun.
2. Dashboard Admin.
3. Tampilan Daftar Buku.
4. Halaman Peminjaman Buku.
5. Halaman Tambah Buku.

**Link Figma:**

https://www.figma.com/design/5ZEwvP5v7AKk52lq7Ab8w5/Untitled

## 8. Alur Kerja Aplikasi

1. Pengguna membuka aplikasi.
2. Memilih akun Admin atau Member.
3. Sistem menampilkan menu sesuai akun.
4. Pengguna memilih fitur.
5. Sistem memproses perintah.
6. Data diperbarui jika diperlukan.
7. Pengguna dapat kembali ke menu atau Logout.
   
![mockup.perpus](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/f2a8a7105fc71768b999f76c918526b11509d6fa/Screenshot%202026-12-04%20111932.png?raw=true) 

![mockup.perpus](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/23bccc2ba6f0f4f329c0b3f6e3c677c47ccf3f5d/Screenshot%202026-12-04%20112043.png)?raw=true) 

![mockup.perpus](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/23bccc2ba6f0f4f329c0b3f6e3c677c47ccf3f5d/Screenshot%202026-12-04%20112140.png?raw=true) 

![mockup.perpus](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/23bccc2ba6f0f4f329c0b3f6e3c677c47ccf3f5d/Screenshot%202026-12-04%20112358.png?raw=true) 

![mockup.perpus](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/e0a826ded8967b85cebd2a70a03da35e87d79155/Screenshot%202026-12-04%20112211.png?raw=true) 

## use case diagram
![usecase](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Usecase%20Diagram.drawio%20(1).png?raw=true) 

## code java
![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/PustakaPusaka.java?raw=true) 

## admin
![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Screenshot%202026-12-04%20133244.png?raw=true) 

![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Screenshot%202026-12-04%20133318.png?raw=true) 

![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Screenshot%202026-12-04%20133405.png?raw=true) 

![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Screenshot%202026-12-04%20133436.png?raw=true) 

![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Screenshot%202026-12-04%20133737.png?raw=true) 

![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Screenshot%202026-12-04%20134055.png?raw=true) 

![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Screenshot%202026-12-04%20134146.png?raw=true) 

![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Screenshot%202026-12-04%20134453.png?raw=true) 

![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Screenshot%202026-12-04%20134504.png?raw=true) 

![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Screenshot%202026-12-04%20134523.png?raw=true) 

![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Screenshot%202026-12-04%20134549.png?raw=true) 

## member
![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Screenshot%202026-12-04%20134713.png?raw=true) 

![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Screenshot%202026-12-04%20134834.png?raw=true) 

![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Screenshot%202026-12-04%20134852.png?raw=true) 

![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Screenshot%202026-12-04%20134928.png?raw=true) 

![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Screenshot%202026-12-04%20135003.png?raw=true) 

![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Screenshot%202026-12-04%20135034.png?raw=true) 

![code java](https://github.com/fthanrrya/ASAS-perpustakaan-mini/blob/cf521c02f76e882d5d2dab87823b5ccd06efd1c9/Screenshot%202026-12-04%20135207.png?raw=true) 
