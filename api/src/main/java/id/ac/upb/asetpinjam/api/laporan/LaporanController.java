
package id.ac.upb.asetpinjam.api.laporan;

import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import id.ac.upb.asetpinjam.api.aset.AsetRepository;

@RestController
@RequestMapping("/api/laporan")
public class LaporanController {

    private final AsetRepository repository;

    public LaporanController(AsetRepository repository) {
        this.repository = repository;
    }

    /**
     * Jumlah aset berdasarkan jenis.
     */
    @GetMapping("/aset-per-jenis")
    public Map<String, Long> asetPerJenis() {
        return repository.semua()
                .stream()
                .collect(Collectors.groupingBy(
                        aset -> aset.getJenis().name(),
                        Collectors.counting()
                ));
    }
}
