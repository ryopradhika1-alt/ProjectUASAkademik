package dao;

import config.Koneksi;
import java.sql.*;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class KrsDAO {

    Connection conn=Koneksi.getConnection();

    public void tampilData(JTable table){

        DefaultTableModel model=new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("NIM");
        model.addColumn("Kode MK");
        model.addColumn("NIDN");
        model.addColumn("Semester");

        try{

            Statement st=conn.createStatement();

            ResultSet rs=st.executeQuery("SELECT * FROM krs");

            while(rs.next()){

                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nim"),
                    rs.getString("kode_mk"),
                    rs.getString("nidn"),
                    rs.getInt("semester")
                });

            }

            table.setModel(model);

        }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }

    public void tambah(String nim,String kode,String nidn,int semester){

        try{

            PreparedStatement ps=conn.prepareStatement("INSERT INTO krs(nim,kode_mk,nidn,semester) VALUES(?,?,?,?)");

            ps.setString(1,nim);
            ps.setString(2,kode);
            ps.setString(3,nidn);
            ps.setInt(4,semester);

            ps.executeUpdate();

        }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }

    public void hapus(int id){

        try{

            PreparedStatement ps=conn.prepareStatement("DELETE FROM krs WHERE id=?");

            ps.setInt(1,id);

            ps.executeUpdate();

        }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }

    public void Tambah(String toString, String toString0) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}