package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Patient;
import util.DBConnection;

public class PatientDAO {

    // ---------------- ADD PATIENT ----------------
    public void addPatient(Patient p) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO patients(name, age, gender, disease) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.setString(3, p.getGender());
            ps.setString(4, p.getDisease());

            ps.executeUpdate();

            System.out.println("Patient Added!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------- VIEW ALL ----------------
    public List<Patient> getAllPatients() {

        List<Patient> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM patients";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Patient p = new Patient();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setAge(rs.getInt("age"));
                p.setGender(rs.getString("gender"));
                p.setDisease(rs.getString("disease"));

                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ---------------- SEARCH PATIENT ----------------
    public Patient searchPatient(int id) {

        Patient p = null;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM patients WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                p = new Patient();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setAge(rs.getInt("age"));
                p.setGender(rs.getString("gender"));
                p.setDisease(rs.getString("disease"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return p;
    }

    // ---------------- UPDATE PATIENT ----------------
    public void updatePatient(Patient p) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE patients SET name=?, age=?, gender=?, disease=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.setString(3, p.getGender());
            ps.setString(4, p.getDisease());
            ps.setInt(5, p.getId());

            ps.executeUpdate();

            System.out.println("Patient Updated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------- DELETE PATIENT ----------------
    public void deletePatient(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM patients WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Patient Deleted!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}