package dao;

import config.Koneksi;
import java.sql.*;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class MatakuliahDAO {

    Connection conn = Koneksi.getConnection();

    public void tampilData(JTable table){

        DefaultTableModel model=new DefaultTableModel();

        model.addColumn("Kode MK");
        model.addColumn("Nama MK");
        model.addColumn("SKS");

        try{

            Statement st=conn.createStatement();

            ResultSet rs=st.executeQuery("SELECT * FROM matakuliah");

            while(rs.next()){

                model.addRow(new Object[]{
                    rs.getString("kode_mk"),
                    rs.getString("nama_mk"),
                    rs.getInt("sks")
                });

            }

            table.setModel(model);

        }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }

    public void tambah(String kode,String nama,int sks){

        try{

            PreparedStatement ps=conn.prepareStatement("INSERT INTO matakuliah VALUES(?,?,?)");

            ps.setString(1,kode);
            ps.setString(2,nama);
            ps.setInt(3,sks);

            ps.executeUpdate();

        }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }

    public void ubah(String kode,String nama,int sks){

        try{

            PreparedStatement ps=conn.prepareStatement("UPDATE matakuliah SET nama_mk=?, sks=? WHERE kode_mk=?");

            ps.setString(1,nama);
            ps.setInt(2,sks);
            ps.setString(3,kode);

            ps.executeUpdate();

        }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }

    public void hapus(String kode){

        try{

            PreparedStatement ps=conn.prepareStatement("DELETE FROM matakuliah WHERE kode_mk=?");

            ps.setString(1,kode);

            ps.executeUpdate();

        }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }

    public void cari(String key,JTable table){

        DefaultTableModel model=new DefaultTableModel();

        model.addColumn("Kode MK");
        model.addColumn("Nama MK");
        model.addColumn("SKS");

        try{

            PreparedStatement ps=conn.prepareStatement("SELECT * FROM matakuliah WHERE kode_mk LIKE ? OR nama_mk LIKE ?");

            ps.setString(1,"%"+key+"%");
            ps.setString(2,"%"+key+"%");

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                model.addRow(new Object[]{
                    rs.getString("kode_mk"),
                    rs.getString("nama_mk"),
                    rs.getInt("sks")
                });

            }

            table.setModel(model);

        }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }

}