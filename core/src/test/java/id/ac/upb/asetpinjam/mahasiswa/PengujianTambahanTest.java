
package id.ac.upb.asetpinjam.mahasiswa;

import id.ac.upb.asetpinjam.model.*;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.exception.StatusTidakSahException;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

class PengujianTambahanTest {

    private Peminjam buatPeminjam() {
        return new Peminjam("P001", "Andi");
    }

    private Ruang buatRuang() {
        return new Ruang("R001", "Ruang Kelas", 30);
    }

    private Peminjaman buatPeminjaman(
            String id, LocalDateTime mulai, LocalDateTime selesai) {
        return new Peminjaman(
                id, buatPeminjam(), buatRuang(), mulai, selesai
        );
    }

    @Test
    void statusAwalPeminjamanAdalahDiajukan() {
        Peminjaman p = buatPeminjaman(
                "PM001",
                LocalDateTime.of(2026, 12, 7, 8, 0),
                LocalDateTime.of(2026, 12, 7, 10, 0)
        );

        assertEquals(StatusPeminjaman.DIAJUKAN, p.getStatus());
    }

    @Test
    void statusDiajukanBisaDisetujui() {
        Peminjaman p = buatPeminjaman(
                "PM002",
                LocalDateTime.of(2026, 12, 7, 8, 0),
                LocalDateTime.of(2026, 12, 7, 10, 0)
        );

        p.ubahStatus(StatusPeminjaman.DISETUJUI);

        assertEquals(StatusPeminjaman.DISETUJUI, p.getStatus());
    }

    @Test
    void statusDiajukanTidakBisaLangsungDipinjam() {
        Peminjaman p = buatPeminjaman(
                "PM003",
                LocalDateTime.of(2026, 12, 7, 8, 0),
                LocalDateTime.of(2026, 12, 7, 10, 0)
        );

        assertThrows(
                StatusTidakSahException.class,
                () -> p.ubahStatus(StatusPeminjaman.DIPINJAM)
        );

        assertEquals(StatusPeminjaman.DIAJUKAN, p.getStatus());
    }

    @Test
    void jadwalMendeteksiBentrokAsetYangSama() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);

        jadwal.tambah(buatPeminjaman(
                "PM004",
                LocalDateTime.of(2026, 12, 7, 8, 0),
                LocalDateTime.of(2026, 12, 7, 11, 0)
        ));

        Peminjaman baru = buatPeminjaman(
                "PM005",
                LocalDateTime.of(2026, 12, 7, 10, 0),
                LocalDateTime.of(2026, 12, 7, 12, 0)
        );

        assertTrue(jadwal.bentrok(baru));
    }

    @Test
    void jadwalTidakBentrokJikaWaktuBerurutan() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);

        jadwal.tambah(buatPeminjaman(
                "PM006",
                LocalDateTime.of(2026, 12, 7, 8, 0),
                LocalDateTime.of(2026, 12, 7, 10, 0)
        ));

        Peminjaman baru = buatPeminjaman(
                "PM007",
                LocalDateTime.of(2026, 12, 7, 10, 0),
                LocalDateTime.of(2026, 12, 7, 12, 0)
        );

        assertFalse(jadwal.bentrok(baru));
    }

    @Test
    void jadwalMengurutkanPeminjamanBerdasarkanMulai() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);

        Peminjaman kedua = buatPeminjaman(
                "PM008",
                LocalDateTime.of(2026, 12, 7, 10, 0),
                LocalDateTime.of(2026, 12, 7, 12, 0)
        );

        Peminjaman pertama = buatPeminjaman(
                "PM009",
                LocalDateTime.of(2026, 12, 7, 8, 0),
                LocalDateTime.of(2026, 12, 7, 9, 0)
        );

        jadwal.tambah(kedua);
        jadwal.tambah(pertama);

        assertEquals(
                "PM009",
                jadwal.semuaUrutMulai().get(0).getId()
        );
    }

    @Test
    void jadwalMengelompokkanPeminjamanBerdasarkanAset() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);

        jadwal.tambah(buatPeminjaman(
                "PM010",
                LocalDateTime.of(2026, 12, 7, 8, 0),
                LocalDateTime.of(2026, 12, 7, 9, 0)
        ));

        assertTrue(jadwal.perAset().containsKey("R001"));
        assertEquals(1, jadwal.perAset().get("R001").size());
    }

    @Test
    void jadwalBisaMenghapusPeminjamanBerdasarkanId() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);

        jadwal.tambah(buatPeminjaman(
                "PM011",
                LocalDateTime.of(2026, 12, 7, 8, 0),
                LocalDateTime.of(2026, 12, 7, 9, 0)
        ));

        assertTrue(jadwal.hapus("PM011"));
        assertTrue(jadwal.semuaUrutMulai().isEmpty());
    }
}
