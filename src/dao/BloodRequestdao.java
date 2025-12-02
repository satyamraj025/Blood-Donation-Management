package dao;

import model.BloodRequest;
import util.DBconnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BloodRequestdao {

    public boolean createRequest(BloodRequest br) {
        // If userId > 0 (normal user logged in) we store the mapping,
        // otherwise (admin request) we keep user_id NULL.
        boolean hasUser = br.getUserId() > 0;

        String sql;
        if (hasUser) {
            sql = "INSERT INTO blood_request(patient_name, blood_group, units_needed, status, request_date, user_id) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";
        } else {
            sql = "INSERT INTO blood_request(patient_name, blood_group, units_needed, status, request_date) "
                    + "VALUES (?, ?, ?, ?, ?)";
        }

        try (Connection con = DBconnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, br.getPatientName());
            ps.setString(2, br.getBloodGroup());
            ps.setInt(3, br.getUnitsNeeded());
            ps.setString(4, br.getStatus());
            ps.setDate(5, br.getRequestDate());

            if (hasUser) {
                ps.setInt(6, br.getUserId());
            }

            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<BloodRequest> getAllRequests() {
        List<BloodRequest> list = new ArrayList<>();
        String sql = "SELECT * FROM blood_request";
        try (Connection con = DBconnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                BloodRequest br = new BloodRequest();
                br.setRequestId(rs.getInt("request_id"));
                br.setPatientName(rs.getString("patient_name"));
                br.setBloodGroup(rs.getString("blood_group"));
                br.setUnitsNeeded(rs.getInt("units_needed"));
                br.setStatus(rs.getString("status"));
                br.setRequestDate(rs.getDate("request_date"));
                // IMPORTANT: column name should be user_id in your DB
                br.setUserId(rs.getInt("user_id"));
                list.add(br);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean updateStatus(int requestId, String status) {
        String sql = "UPDATE blood_request SET status=? WHERE request_id=?";
        try (Connection con = DBconnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, requestId);

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
