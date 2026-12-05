
package id.ac.upb.asetpinjam.api.aset;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/aset")
public class AsetController {

    private final AsetService service;

    public AsetController(AsetService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AsetResponse> buat(
            @Valid @RequestBody AsetRequest permintaan) {

        AsetResponse hasil = service.buat(permintaan);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(hasil);
    }

    @GetMapping
    public List<AsetResponse> semua() {
        return service.semua();
    }

    @GetMapping("/{kode}")
    public AsetResponse cari(@PathVariable String kode) {
        return service.cari(kode);
    }

    @DeleteMapping("/{kode}")
    public ResponseEntity<Void> hapus(@PathVariable String kode) {
        service.hapus(kode);

        return ResponseEntity.noContent().build();
    }
}
