
# Class Diagram Aset-Pinjam

```mermaid
classDiagram
    class Aset {
        <<abstract>>
        -String kode
        -String nama
        -StatusAset status
        -Kondisi kondisi
        +bisaDipinjam() boolean
        +getJenis() JenisAset
    }

    class Ruang
    class Laptop
    class AlatLab

    class Peminjam {
        +String id
        +String nama
    }

    class Peminjaman {
        -String id
        -LocalDateTime mulai
        -LocalDateTime selesai
        -StatusPeminjaman status
        +ubahStatus()
    }

    class JadwalPeminjaman {
        -List~Peminjaman~ daftar
        -int kuotaLaptop
        +tambah()
        +bentrok()
        +ajukan()
        +hapus()
    }

    Aset <|-- Ruang
    Aset <|-- Laptop
    Aset <|-- AlatLab
    Peminjaman --> Aset
    Peminjaman --> Peminjam
    JadwalPeminjaman o-- Peminjaman
```
