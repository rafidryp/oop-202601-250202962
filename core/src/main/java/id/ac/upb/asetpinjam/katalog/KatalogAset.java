
package id.ac.upb.asetpinjam.katalog;

import java.util.ArrayList;
import java.util.List;

import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;

/** Katalog aset di memori. */
public class KatalogAset {

    private final List<Aset> daftar = new ArrayList<>();

    public void tambah(Aset aset) {
        daftar.add(aset);
    }

    public List<Aset> semua() {
        return List.copyOf(daftar);
    }

    /** Mencari aset berdasarkan nama tanpa membedakan huruf besar/kecil. */
    public List<Aset> cari(String kata) {
        if (kata == null || kata.isBlank()) {
            return List.of();
        }

        String pencarian = kata.trim().toLowerCase();

        return daftar.stream()
                .filter(aset -> aset.getNama() != null
                        && aset.getNama().toLowerCase().contains(pencarian))
                .toList();
    }

    /** Mencari aset berdasarkan nama dan jenis aset. */
    public List<Aset> cari(String kata, JenisAset jenis) {
        if (jenis == null) {
            return List.of();
        }

        return cari(kata).stream()
                .filter(aset -> aset.getJenis() == jenis)
                .toList();
    }
}
