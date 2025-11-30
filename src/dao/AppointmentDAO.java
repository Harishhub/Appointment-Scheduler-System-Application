package dao;

import model.Appointment;
import java.sql.*;
import java.util.*;

public class AppointmentDAO {

    // ---------- DB CONNECTION ----------
    private static Connection getConnection() throws Exception {
        return DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/yourdb",
                "postgres",
                "yourpassword"
        );
    }

    // ---------- ADD APPOINTMENT ----------
    public static boolean addAppointment(Appointment a) {

        String sql = "INSERT INTO appointments (doctor_id, patient_name, date, time, status) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, a.getDoctorId());
            ps.setString(2, a.getPatientName());
            ps.setString(3, a.getDate());
            ps.setString(4, a.getTime());
            ps.setString(5, a.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ---------- GET AVAILABLE TIME SLOTS ----------
    public static List<String> getAvailableSlots(int doctorId, String date) {

        List<String> allSlots = Arrays.asList(
                "09:00", "10:00", "11:00",
                "12:00", "14:00", "15:00"
        );

        List<String> booked = new ArrayList<>();

        String sql = "SELECT time FROM appointments WHERE doctor_id = ? AND date = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, doctorId);
            ps.setString(2, date);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                booked.add(rs.getString("time"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        List<String> available = new ArrayList<>();

        for (String slot : allSlots) {
            if (!booked.contains(slot)) {
                available.add(slot);
            }
        }

        return available;
    }

    // ---------- GET ALL APPOINTMENTS ----------
    public static List<Appointment> getAllAppointments() {

        List<Appointment> list = new ArrayList<>();

        String sql = "SELECT * FROM appointments ORDER BY date, time";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Appointment a = new Appointment(
                        rs.getInt("doctor_id"),
                        rs.getString("patient_name"),
                        rs.getString("date"),
                        rs.getString("time"),
                        rs.getString("status")
                );

                a.setId(rs.getInt("id")); // include ID

                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
