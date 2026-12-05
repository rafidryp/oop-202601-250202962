
package id.ac.upb.asetpinjam.exception;

public class StatusTidakSahException extends AsetPinjamException {

    public StatusTidakSahException() {
        super("Perpindahan status peminjaman tidak sah");
    }

    public StatusTidakSahException(String pesan) {
        super(pesan);
    }
}
