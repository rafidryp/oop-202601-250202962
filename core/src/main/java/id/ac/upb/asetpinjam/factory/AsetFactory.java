
package id.ac.upb.asetpinjam.factory;

import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;

public final class AsetFactory {

    private AsetFactory() {
    }

    public static Aset buat(JenisAset jenis, String kode, String nama, String... atribut) {

        if (jenis == null || atribut == null) {
            throw new IllegalArgumentException("Jenis dan atribut tidak boleh null");
        }

        switch (jenis) {

            case RUANG:
                if (atribut.length != 1) {
                    throw new IllegalArgumentException("RUANG membutuhkan 1 atribut");
                }

                try {
                    int kapasitas = Integer.parseInt(atribut[0]);

                    if (kapasitas <= 0) {
                        throw new IllegalArgumentException("Kapasitas harus lebih dari 0");
                    }

                    return new Ruang(kode, nama, kapasitas);

                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Kapasitas harus berupa angka", e);
                }

            case LAPTOP:
                if (atribut.length != 2) {
                    throw new IllegalArgumentException("LAPTOP membutuhkan 2 atribut");
                }

                return new Laptop(kode, nama, atribut[0], atribut[1]);

            case ALAT_LAB:
                if (atribut.length != 2) {
                    throw new IllegalArgumentException("ALAT_LAB membutuhkan 2 atribut");
                }

                TingkatRisiko risiko;

                try {
                    risiko = TingkatRisiko.valueOf(atribut[1].trim().toUpperCase());
                } catch (IllegalArgumentException | NullPointerException e) {
                    throw new IllegalArgumentException("Tingkat risiko tidak valid", e);
                }

                return new AlatLab(kode, nama, atribut[0], risiko);

            default:
                throw new IllegalArgumentException("Jenis aset tidak valid");
        }
    }
}
