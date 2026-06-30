package dao;

import config.Koneksi;
import java.sql.*;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class MahasiswaDAO {

    Connection conn = Koneksi.getConnection();

    public void tampilData(JTable table) {

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("NIM");
        model.addColumn("Nama");
        model.addColumn("Jurusan");
        model.addColumn("Semester");

        try {

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM mahasiswa");

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getString("nim"),
                    rs.getString("nama"),
                    rs.getString("jurusan"),
                    rs.getInt("semester")
                });

            }

            table.setModel(model);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public void tambah(String nim, String nama, String jurusan, int semester) {

        try {

            String sql = "INSERT INTO mahasiswa VALUES(?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nim);
            ps.setString(2, nama);
            ps.setString(3, jurusan);
            ps.setInt(4, semester);

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public void ubah(String nim, String nama, String jurusan, int semester) {

        try {

            String sql = "UPDATE mahasiswa SET nama=?,jurusan=?,semester=? WHERE nim=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nama);
            ps.setString(2, jurusan);
            ps.setInt(3, semester);
            ps.setString(4, nim);

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public void hapus(String nim) {

        try {

            String sql = "DELETE FROM mahasiswa WHERE nim=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nim);

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public void cari(String keyword, JTable table) {

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("NIM");
        model.addColumn("Nama");
        model.addColumn("Jurusan");
        model.addColumn("Semester");

        try {

            String sql = "SELECT * FROM mahasiswa WHERE nama LIKE ? OR nim LIKE ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getString("nim"),
                    rs.getString("nama"),
                    rs.getString("jurusan"),
                    rs.getInt("semester")
                });

            }

            table.setModel(model);

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

}