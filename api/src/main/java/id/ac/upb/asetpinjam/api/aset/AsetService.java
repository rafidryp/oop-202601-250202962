
package id.ac.upb.asetpinjam.api.aset;

import java.util.List;

import org.springframework.stereotype.Service;

import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.Aset;

@Service
public class AsetService {

    private final AsetRepository repository;

    public AsetService(AsetRepository repository) {
        this.repository = repository;
    }

    public AsetResponse buat(AsetRequest permintaan) {

        String kode = permintaan.kode();

        if (repository.cariByKode(kode).isPresent()) {
            throw new AsetSudahAdaException(kode);
        }

        Aset aset = switch (permintaan.jenis()) {
            case RUANG -> AsetFactory.buat(
                    permintaan.jenis(),
                    kode,
                    permintaan.nama(),
                    String.valueOf(permintaan.kapasitas())
            );

            case LAPTOP -> AsetFactory.buat(
                    permintaan.jenis(),
                    kode,
                    permintaan.nama(),
                    permintaan.spesifikasi(),
                    permintaan.nomorInventaris()
            );

            case ALAT_LAB -> AsetFactory.buat(
                    permintaan.jenis(),
                    kode,
                    permintaan.nama(),
                    permintaan.laboratorium(),
                    permintaan.tingkatRisiko()
            );
        };

        repository.simpan(aset);

        return AsetResponse.dari(aset);
    }

    public AsetResponse cari(String kode) {
        Aset aset = repository.cariByKode(kode)
                .orElseThrow(() -> new AsetTidakDitemukanException(kode));

        return AsetResponse.dari(aset);
    }

    public List<AsetResponse> semua() {
        return repository.semua()
                .stream()
                .map(AsetResponse::dari)
                .toList();
    }

    public void hapus(String kode) {
        boolean berhasil = repository.hapus(kode);

        if (!berhasil) {
            throw new AsetTidakDitemukanException(kode);
        }
    
    }
}
