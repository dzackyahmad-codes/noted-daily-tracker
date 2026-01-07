# 📒 Noted — Daily Tracker Application

Noted adalah aplikasi **Daily Tracker** berbasis **Java (Desktop / Swing)** yang dirancang untuk membantu mahasiswa mengelola **catatan (notes)**, **to-do list**, dan **pengeluaran (expense tracker)** dalam satu aplikasi terintegrasi.

Aplikasi ini dikembangkan sebagai **Tugas Akhir Mata Kuliah Pemrograman Berbasis Objek** di **Universitas Padjadjaran** dan difokuskan pada penerapan konsep **OOP, MVC Architecture, DAO Pattern**, serta **integrasi database MySQL**.

---

## ✨ Fitur Utama

### 🔐 Authentication

* Register akun pengguna
* Login & logout
* Password hashing menggunakan **SHA-256**

### 📝 Notes

* Tambah, baca, update, dan hapus catatan
* Pencarian catatan berdasarkan:

  * ID
  * Judul
  * Tanggal dibuat

### ✅ To-Do List

* Manajemen tugas harian
* Tambah, update, hapus tugas
* Status tugas (pending / completed)
* Deadline management

### 💰 Expense Tracker

* Pencatatan pengeluaran harian
* Kategori pengeluaran
* Perhitungan total pengeluaran otomatis
* Update & hapus data pengeluaran

### 👤 Profile & Biodata

* Data biodata pengguna
* Update biodata
* Hapus akun beserta seluruh data terkait (cascade delete)

---

## 🛠️ Tech Stack

* **Language**: Java
* **UI**: Java Swing
* **Architecture**: MVC (Model–View–Controller)
* **Database**: MySQL
* **Security**: SHA-256 Password Hashing
* **Pattern**: DAO (Data Access Object)

---

## 🧱 Arsitektur Aplikasi

Aplikasi ini menggunakan pendekatan **MVC Architecture**:

* **Model**
  Menyimpan representasi data dan struktur entitas (User, Note, ToDo, Pengeluaran, Biodata).

* **View**
  Antarmuka pengguna berbasis Java Swing (Login, Dashboard, Notes, ToDo, Expense, Profile).

* **Controller**
  Mengatur alur logika aplikasi dan komunikasi antara View dan Model.

* **DAO (Data Access Object)**
  Menangani seluruh operasi database (CRUD).

---

## 🗄️ Database Structure

Database menggunakan MySQL dengan tabel utama:

* `User`
* `Biodata`
* `Note`
* `ToDo`
* `Pengeluaran`

Relasi database dirancang menggunakan **ERD** dan **UML** sesuai laporan proyek.

---

## 🖼️ Tampilan Aplikasi

### 1️⃣ Database & UML

| Diagram     | Preview                   |
| ----------- | ------------------------- |
| ERD Diagram | ![](img/1_diagramerd.png) |
| ERD Tables  | ![](img/2_tabelerd.png)   |
| UML Diagram | ![](img/3_uml.png)        |

### 2️⃣ Authentication

| Login                | Register                |
| -------------------- | ----------------------- |
| ![](img/4_login.png) | ![](img/5_register.png) |

### 3️⃣ Dashboard & Profile

| Dashboard                | Profile                | Update Profile               |
| ------------------------ | ---------------------- | ---------------------------- |
| ![](img/6_dashboard.png) | ![](img/7_profile.png) | ![](img/8_updateprofile.png) |

### 4️⃣ Notes

| Notes               | Add Note                | Read Note                | Update Note                |
| ------------------- | ----------------------- | ------------------------ | -------------------------- |
| ![](img/9_note.png) | ![](img/10_addnote.png) | ![](img/11_readnote.png) | ![](img/12_updatenote.png) |

### 5️⃣ To-Do List

| To-Do                    | Add To-Do                   | Update To-Do                   |
| ------------------------ | --------------------------- | ------------------------------ |
| ![](img/13_todolist.png) | ![](img/14_addtodolist.png) | ![](img/15_updatetodolist.png) |

### 6️⃣ Expense Tracker

| Expense                  | Add Expense                | Update Expense                |
| ------------------------ | -------------------------- | ----------------------------- |
| ![](img/16_expenses.png) | ![](img/17_addexpense.png) | ![](img/18_updateexpense.png) |

---

## 🧪 Testing

Pengujian aplikasi dilakukan menggunakan **test case manual** yang mencakup:

* Authentication flow
* CRUD setiap fitur
* Validasi input
* Integrasi database

📄 **Dokumen Test Case:**
➡️ `Test Aplikasi Noted.pdf`

---

## 🚀 Cara Menjalankan Aplikasi

1. Clone repository ini
2. Import database MySQL sesuai struktur pada laporan
3. Konfigurasi koneksi database di:

   ```
   utils/DatabaseConnection.java
   ```
4. Jalankan file `LoginView.java`

---

## 👥 Tim Pengembang

* **Dzacky Ahmad** — Backend & Architecture
* **Ainur Rafiq N** — Database & Logic
* **Atharik Putra R** — UI & Integration

---

## 📌 Catatan

Proyek ini ditujukan untuk **kebutuhan akademik & portfolio**, dengan fokus pada:

* Clean Architecture
* Penerapan OOP yang baik
* Struktur kode yang scalable

---

⭐ Jika repository ini membantu atau menarik, jangan ragu untuk memberi star!
