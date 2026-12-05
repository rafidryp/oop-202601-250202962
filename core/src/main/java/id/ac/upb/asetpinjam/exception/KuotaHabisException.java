
package id.ac.upb.asetpinjam.exception;

public class KuotaHabisException extends AsetPinjamException {

    public KuotaHabisException() {
        super("Kuota peminjaman laptop sudah habis");
    }

    public KuotaHabisException(String pesan) {
        super(pesan);
    }
}