
# Sequence Diagram Pengajuan Peminjaman

```mermaid
sequenceDiagram
    actor Peminjam
    participant JadwalPeminjaman
    participant Peminjaman

    Peminjam->>JadwalPeminjaman: ajukan(peminjaman)
    JadwalPeminjaman->>JadwalPeminjaman: bentrok(peminjaman)

    alt Jadwal bentrok
        JadwalPeminjaman-->>Peminjam: PeminjamanBentrokException
    else Tidak bentrok
        JadwalPeminjaman->>JadwalPeminjaman: Periksa kuota laptop
        alt Kuota habis
            JadwalPeminjaman-->>Peminjam: KuotaHabisException
        else Kuota tersedia
            JadwalPeminjaman->>JadwalPeminjaman: tambah(peminjaman)
            JadwalPeminjaman-->>Peminjam: Pengajuan berhasil
        end
    end
```
