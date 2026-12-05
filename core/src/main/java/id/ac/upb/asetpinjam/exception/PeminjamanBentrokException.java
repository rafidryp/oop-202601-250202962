
package id.ac.upb.asetpinjam.exception;

public class PeminjamanBentrokException extends AsetPinjamException {

    public PeminjamanBentrokException() {
        super("Peminjaman bentrok dengan jadwal aset yang sudah ada");
    }

    public PeminjamanBentrokException(String pesan) {
        super(pesan);
    }
}