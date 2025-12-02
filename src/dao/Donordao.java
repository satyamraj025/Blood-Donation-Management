package dao;

import model.Donor;
import util.DBconnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Donordao {

    public boolean addDonor(Donor d) {
        String sql = "INSERT INTO donor("
                + "name, age, gender, blood_group, phone, address, last_donation_date"
                + ") VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBconnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getName());
            ps.setInt(2, d.getAge());
            ps.setString(3, d.getGender());
            ps.setString(4, d.getBloodGroup());
            ps.setString(5, d.getPhone());
            ps.setString(6, d.getAddress());
            ps.setDate(7, d.getLastDonationDate());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Donor> getAllDonors() {
        List<Donor> list = new ArrayList<>();
        String sql = "SELECT * FROM donor";
        try (Connection con = DBconnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Donor d = new Donor();
                d.setDonorId(rs.getInt("donor_id"));
                d.setName(rs.getString("name"));
                d.setAge(rs.getInt("age"));
                d.setGender(rs.getString("gender"));
                d.setBloodGroup(rs.getString("blood_group"));
                d.setPhone(rs.getString("phone"));
                d.setAddress(rs.getString("address"));
                d.setLastDonationDate(rs.getDate("last_donation_date"));
                list.add(d);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
