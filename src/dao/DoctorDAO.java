package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Doctor;
import util.DBUtil;

public class DoctorDAO {

    private static Connection connect() throws Exception {
        return DriverManager.getConnection(
            "jdbc:postgresql://localhost:5432/appointmentdb",
            "postgres",
            "14063"
        );
    }

    public static ObservableList<Doctor> getAllDoctors() {
        ObservableList<Doctor> list = FXCollections.observableArrayList();

        try (Connection con = connect();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM doctors");
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Doctor(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("specialization"),
                    rs.getString("phone")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public static boolean deleteDoctor(int id) {
        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement("DELETE FROM doctors WHERE id=?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updateDoctor(Doctor d) {
        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(
                "UPDATE doctors SET name=?, specialization=?, phone=? WHERE id=?")) {

            ps.setString(1, d.getName());
            ps.setString(2, d.getSpecialization());
            ps.setString(3, d.getPhone());
            ps.setInt(4, d.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static boolean addDoctor(Doctor d) {
    try (Connection con = connect();
         PreparedStatement ps = con.prepareStatement(
            "INSERT INTO doctors(name, specialization, phone) VALUES (?, ?, ?)"
         )) {

        ps.setString(1, d.getName());
        ps.setString(2, d.getSpecialization());
        ps.setString(3, d.getPhone());

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
    
     public static List<Doctor> getAllDoctor() {
        List<Doctor> list = new ArrayList<>();

        String sql = "SELECT * FROM doctors ORDER BY id";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Doctor(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("specialization"),
                        rs.getString("phone")
                ));
            }

        } catch (Exception e) {
            System.out.println("Get Doctors Error: " + e.getMessage());
        }
        return list;
     }

    
}
