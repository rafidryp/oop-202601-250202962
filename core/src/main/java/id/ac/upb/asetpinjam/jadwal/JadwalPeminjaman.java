
package id.ac.upb.asetpinjam.jadwal;

import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.exception.PeminjamanBentrokException;
import id.ac.upb.asetpinjam.exception.KuotaHabisException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class JadwalPeminjaman {

    private final List<Peminjaman> daftar = new ArrayList<>();
    private final int kuotaLaptop;

    public JadwalPeminjaman(int kuotaLaptop) {
        this.kuotaLaptop = kuotaLaptop;
    }

    protected int kuotaLaptop() {
        return kuotaLaptop;
    }

    protected List<Peminjaman> daftarMutable() {
        return daftar;
    }

    public void tambah(Peminjaman p) {
        daftar.add(p);
    }

    private boolean masihMenempatiJadwal(Peminjaman p) {
        StatusPeminjaman status = p.getStatus();

        return status != StatusPeminjaman.DITOLAK
                && status != StatusPeminjaman.DIBATALKAN
                && status != StatusPeminjaman.DIKEMBALIKAN;
    }

    public boolean bentrok(Peminjaman baru) {
        if (baru == null) {
            return false;
        }

        return daftar.stream()
                .filter(this::masihMenempatiJadwal)
                .filter(lama -> lama.getAset().getKode()
                        .equals(baru.getAset().getKode()))
                .anyMatch(lama ->
                        baru.getMulai().isBefore(lama.getSelesai())
                        && baru.getSelesai().isAfter(lama.getMulai())
                );
    }

    public List<Peminjaman> semuaUrutMulai() {
        return daftar.stream()
                .sorted(Comparator.comparing(Peminjaman::getMulai))
                .toList();
    }

    public Map<String, List<Peminjaman>> perAset() {
        Map<String, List<Peminjaman>> hasil = new LinkedHashMap<>();

        for (Peminjaman p : daftar) {
            String kode = p.getAset().getKode();

            hasil.computeIfAbsent(kode, k -> new ArrayList<>())
                    .add(p);
        }

        hasil.replaceAll((kode, daftarPeminjaman) ->
                List.copyOf(daftarPeminjaman));

        return hasil;
    }

    public boolean hapus(String id) {
        if (id == null) {
            return false;
        }

        return daftar.removeIf(p -> p.getId().equals(id));
    }

    public void ajukan(Peminjaman baru) {
        if (baru == null) {
            throw new IllegalArgumentException(
                    "Peminjaman tidak boleh null"
            );
        }

        if (bentrok(baru)) {
            throw new PeminjamanBentrokException(
                    "Peminjaman bentrok untuk aset "
                    + baru.getAset().getKode()
            );
        }

        if (baru.getAset() instanceof Laptop) {
            long jumlahLaptopAktif = daftar.stream()
                    .filter(p -> p.getPeminjam().equals(baru.getPeminjam()))
                    .filter(p -> p.getAset() instanceof Laptop)
                    .filter(p ->
                            p.getStatus() == StatusPeminjaman.DISETUJUI
                            || p.getStatus() == StatusPeminjaman.DIPINJAM
                    )
                    .count();

            if (jumlahLaptopAktif >= kuotaLaptop) {
                throw new KuotaHabisException(
                        "Kuota laptop peminjam "
                        + baru.getPeminjam().nama()
                        + " (" + baru.getPeminjam().id() + ") sudah habis. "
                        + "Kuota: " + kuotaLaptop
                );
            }
        }

        daftar.add(baru);
    }
}