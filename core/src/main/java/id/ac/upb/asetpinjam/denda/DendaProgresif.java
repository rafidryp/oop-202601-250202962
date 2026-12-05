
package id.ac.upb.asetpinjam.denda;

import id.ac.upb.asetpinjam.kontrak.AturanDenda;
import id.ac.upb.asetpinjam.model.Aset;

public class DendaProgresif implements AturanDenda {

    @Override
    public long hitung(Aset aset, int hariTerlambat) {
        if (aset == null) {
            throw new IllegalArgumentException("Aset tidak boleh null");
        }

        if (hariTerlambat < 0) {
            throw new IllegalArgumentException("Hari terlambat tidak boleh negatif");
        }

        long hari = hariTerlambat;

        long dendaFlat = aset.hitungDenda(hariTerlambat);

        long tambahan = Math.multiplyExact(
            100L,
            Math.multiplyExact(hari, hari - 1) / 2
        );

        return Math.addExact(dendaFlat, tambahan);
    }
}
