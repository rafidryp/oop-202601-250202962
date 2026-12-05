
package id.ac.upb.asetpinjam.model;

import java.time.LocalDateTime;

import id.ac.upb.asetpinjam.exception.StatusTidakSahException;

public class Peminjaman {

    private final String id;
    private final Peminjam peminjam;
    private final Aset aset;
    private final LocalDateTime mulai;
    private final LocalDateTime selesai;
    private StatusPeminjaman status = StatusPeminjaman.DIAJUKAN;

    public Peminjaman(String id, Peminjam peminjam, Aset aset,
            LocalDateTime mulai, LocalDateTime selesai) {

        if (id == null || id.isBlank() || peminjam == null
                || aset == null || mulai == null || selesai == null) {
            throw new IllegalArgumentException(
                    "semua data peminjaman wajib diisi"
            );
        }

        if (!selesai.isAfter(mulai)) {
            throw new IllegalArgumentException(
                    "waktu selesai harus setelah waktu mulai"
            );
        }

        this.id = id;
        this.peminjam = peminjam;
        this.aset = aset;
        this.mulai = mulai;
        this.selesai = selesai;
    }

    public String getId() {
        return id;
    }

    public Peminjam getPeminjam() {
        return peminjam;
    }

    public Aset getAset() {
        return aset;
    }

    public LocalDateTime getMulai() {
        return mulai;
    }

    public LocalDateTime getSelesai() {
        return selesai;
    }

    public StatusPeminjaman getStatus() {
        return status;
    }

    public void setStatusDariPenyimpanan(StatusPeminjaman status) {
        this.status = status;
    }

    public void ubahStatus(StatusPeminjaman baru) {

        if (baru == null) {
            throw new StatusTidakSahException(
                    "Status asal " + status + " tidak dapat berpindah ke null"
            );
        }

        boolean sah = switch (status) {
            case DIAJUKAN ->
                    baru == StatusPeminjaman.DISETUJUI
                    || baru == StatusPeminjaman.DITOLAK;

            case DISETUJUI ->
                    baru == StatusPeminjaman.DIPINJAM
                    || baru == StatusPeminjaman.DIBATALKAN;

            case DIPINJAM ->
                    baru == StatusPeminjaman.DIKEMBALIKAN
                    || baru == StatusPeminjaman.TERLAMBAT;

            case TERLAMBAT ->
                    baru == StatusPeminjaman.DIKEMBALIKAN;

            case DITOLAK, DIBATALKAN, DIKEMBALIKAN -> false;
        };

        if (!sah) {
            throw new StatusTidakSahException(
                    "Perpindahan status dari " + status
                    + " ke " + baru + " tidak sah"
            );
        }

        this.status = baru;
    }
}
