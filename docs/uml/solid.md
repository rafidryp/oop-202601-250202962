
# Penerapan Prinsip SOLID pada Aset-Pinjam

## 1. Single Responsibility Principle (SRP)
Setiap kelas memiliki tanggung jawab masing-masing.
- Aset menyimpan informasi aset.
- Peminjaman mengelola data peminjaman dan perubahan status.
- JadwalPeminjaman mengelola jadwal peminjaman.

## 2. Open/Closed Principle (OCP)
Kelas Aset dibuat abstrak sehingga jenis aset baru dapat ditambahkan melalui pewarisan tanpa harus mengubah seluruh kode yang sudah ada.

## 3. Liskov Substitution Principle (LSP)
Objek Ruang, Laptop, dan AlatLab dapat digunakan sebagai objek Aset karena ketiganya merupakan turunan dari Aset.

## 4. Interface Segregation Principle (ISP)
Kontrak DapatDipinjam menyediakan perilaku yang dibutuhkan oleh kelas yang mengimplementasikannya tanpa memaksakan metode yang tidak diperlukan.

## 5. Dependency Inversion Principle (DIP)
LayananDenda bergantung pada abstraksi AturanDenda, bukan langsung pada implementasi denda tertentu. Dengan demikian, aturan denda dapat diganti tanpa mengubah layanan.
