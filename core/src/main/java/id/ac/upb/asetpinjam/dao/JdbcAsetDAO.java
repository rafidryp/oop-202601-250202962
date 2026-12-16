
package id.ac.upb.asetpinjam.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

import id.ac.upb.asetpinjam.exception.DataAksesException;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Kondisi;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.StatusAset;

public class JdbcAsetDAO implements AsetDAO {

    private final Supplier<Connection> sumberKoneksi;

    public JdbcAsetDAO(Supplier<Connection> sumberKoneksi) {
        this.sumberKoneksi = sumberKoneksi;
    }

    @Override
    public void simpan(Aset aset) {
        String sql = "INSERT INTO aset "
                + "(kode, nama, jenis, status, kondisi, kapasitas, "
                + "spesifikasi, nomor_inventaris, laboratorium, tingkat_risiko) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection c = sumberKoneksi.get();
             PreparedStatement ps = c.prepareStatement(sql)) {

            isiParameter(ps, aset);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException("Gagal menyimpan aset", e);
        }
    }

    @Override
    public Optional<Aset> cariByKode(String kode) {
        String sql = "SELECT * FROM aset WHERE kode = ?";

        try (Connection c = sumberKoneksi.get();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, kode);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(bacaAset(rs));
                }
            }

            return Optional.empty();

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari aset", e);
        }
    }

    @Override
    public List<Aset> semua() {
        String sql = "SELECT * FROM aset ORDER BY kode";
        List<Aset> daftar = new ArrayList<>();

        try (Connection c = sumberKoneksi.get();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftar.add(bacaAset(rs));
            }

            return daftar;

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mengambil semua aset", e);
        }
    }

    @Override
    public void perbarui(Aset aset) {
        String sql = "UPDATE aset SET nama = ?, status = ?, kondisi = ? "
                + "WHERE kode = ?";

        try (Connection c = sumberKoneksi.get();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, aset.getNama());
            ps.setString(2, aset.getStatus().name());
            ps.setString(3, aset.getKondisi().name());
            ps.setString(4, aset.getKode());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException("Gagal memperbarui aset", e);
        }
    }

    @Override
    public boolean hapus(String kode) {
        String sql = "DELETE FROM aset WHERE kode = ?";

        try (Connection c = sumberKoneksi.get();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, kode);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DataAksesException("Gagal menghapus aset", e);
        }
    }

    private void isiParameter(PreparedStatement ps, Aset aset)
            throws SQLException {

        ps.setString(1, aset.getKode());
        ps.setString(2, aset.getNama());
        ps.setString(3, aset.getJenis().name());
        ps.setString(4, aset.getStatus().name());
        ps.setString(5, aset.getKondisi().name());

        if (aset instanceof Ruang) {
            Ruang ruang = (Ruang) aset;

            ps.setInt(6, ruang.getKapasitas());
            ps.setNull(7, Types.VARCHAR);
            ps.setNull(8, Types.VARCHAR);
            ps.setNull(9, Types.VARCHAR);
            ps.setNull(10, Types.VARCHAR);

        } else if (aset instanceof Laptop) {
            Laptop laptop = (Laptop) aset;

            ps.setNull(6, Types.INTEGER);
            ps.setString(7, laptop.getSpesifikasi());
            ps.setString(8, laptop.getNomorInventaris());
            ps.setNull(9, Types.VARCHAR);
            ps.setNull(10, Types.VARCHAR);

        } else if (aset instanceof AlatLab) {
            AlatLab alat = (AlatLab) aset;

            ps.setNull(6, Types.INTEGER);
            ps.setNull(7, Types.VARCHAR);
            ps.setNull(8, Types.VARCHAR);
            ps.setString(9, alat.getLaboratorium());
            ps.setString(10, alat.getTingkatRisiko().name());

        } else {
            throw new IllegalArgumentException("Jenis aset tidak dikenal");
        }
    }

    private Aset bacaAset(ResultSet rs) throws SQLException {

        JenisAset jenis = JenisAset.valueOf(rs.getString("jenis"));

        String kode = rs.getString("kode");
        String nama = rs.getString("nama");

        String[] atribut;

        switch (jenis) {
            case RUANG:
                int kapasitas = rs.getInt("kapasitas");
                atribut = new String[]{String.valueOf(kapasitas)};
                break;

            case LAPTOP:
                atribut = new String[]{
                    rs.getString("spesifikasi"),
                    rs.getString("nomor_inventaris")
                };
                break;

            case ALAT_LAB:
                atribut = new String[]{
                    rs.getString("laboratorium"),
                    rs.getString("tingkat_risiko")
                };
                break;

            default:
                throw new IllegalArgumentException("Jenis aset tidak dikenal");
        }

        Aset aset = AsetFactory.buat(jenis, kode, nama, atribut);

        aset.setStatus(
                StatusAset.valueOf(rs.getString("status"))
        );

        aset.setKondisi(
                Kondisi.valueOf(rs.getString("kondisi"))
        );

        return aset;
    }
}
