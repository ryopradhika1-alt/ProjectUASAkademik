package dao;

import config.Koneksi;
import java.sql.*;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class DosenDAO {

    Connection conn = Koneksi.getConnection();

    public void tampilData(JTable table){

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("NIDN");
        model.addColumn("Nama");
        model.addColumn("No HP");

        try{

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM dosen");

            while(rs.next()){

                model.addRow(new Object[]{
                    rs.getString("nidn"),
                    rs.getString("nama"),
                    rs.getString("nohp")
                });

            }

            table.setModel(model);

        }catch(Exception e){

            System.out.println(e.getMessage());

        }

    }

    public void tambah(String nidn,String nama,String nohp){

        try{

            String sql="INSERT INTO dosen VALUES(?,?,?)";

            PreparedStatement ps=conn.prepareStatement(sql);

            ps.setString(1,nidn);
            ps.setString(2,nama);
            ps.setString(3,nohp);

            ps.executeUpdate();

        }catch(Exception e){

            System.out.println(e.getMessage());

        }

    }

    public void ubah(String nidn,String nama,String nohp){

        try{

            String sql="UPDATE dosen SET nama=?, nohp=? WHERE nidn=?";

            PreparedStatement ps=conn.prepareStatement(sql);

            ps.setString(1,nama);
            ps.setString(2,nohp);
            ps.setString(3,nidn);

            ps.executeUpdate();

        }catch(Exception e){

            System.out.println(e.getMessage());

        }

    }

    public void hapus(String nidn){

        try{

            String sql="DELETE FROM dosen WHERE nidn=?";

            PreparedStatement ps=conn.prepareStatement(sql);

            ps.setString(1,nidn);

            ps.executeUpdate();

        }catch(Exception e){

            System.out.println(e.getMessage());

        }

    }

    public void cari(String keyword,JTable table){

        DefaultTableModel model=new DefaultTableModel();

        model.addColumn("NIDN");
        model.addColumn("Nama");
        model.addColumn("No HP");

        try{

            String sql="SELECT * FROM dosen WHERE nidn LIKE ? OR nama LIKE ?";

            PreparedStatement ps=conn.prepareStatement(sql);

            ps.setString(1,"%"+keyword+"%");
            ps.setString(2,"%"+keyword+"%");

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                model.addRow(new Object[]{
                    rs.getString("nidn"),
                    rs.getString("nama"),
                    rs.getString("nohp")
                });

            }

            table.setModel(model);

        }catch(Exception e){

            System.out.println(e.getMessage());

        }

    }

}