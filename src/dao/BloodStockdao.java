/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

/**
 *
 * @author DELL
 */
import model.BloodStock;
import util.DBconnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BloodStockdao {

    public void addOrUpdateStock(String bloodGroup, int units) {
        String select = "SELECT * FROM blood_stock WHERE blood_group=?";
        String insert = "INSERT INTO blood_stock(blood_group, units_available) VALUES(?, ?)";
        String update = "UPDATE blood_stock SET units_available = units_available + ? WHERE blood_group=?";

        try (Connection con = DBconnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(select);
            ps.setString(1, bloodGroup);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                PreparedStatement psUp = con.prepareStatement(update);
                psUp.setInt(1, units);
                psUp.setString(2, bloodGroup);
                psUp.executeUpdate();
            } else {
                PreparedStatement psIn = con.prepareStatement(insert);
                psIn.setString(1, bloodGroup);
                psIn.setInt(2, units);
                psIn.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<BloodStock> getAllStock() {
        List<BloodStock> list = new ArrayList<>();
        String sql = "SELECT * FROM blood_stock";
        try (Connection con = DBconnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                BloodStock b = new BloodStock();
                b.setBloodGroup(rs.getString("blood_group"));
                b.setUnitsAvailable(rs.getInt("units_available"));
                list.add(b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean deductUnits(String bloodGroup, int units) {
        String sql = "UPDATE blood_stock SET units_available = units_available - ? "
                + "WHERE blood_group=? AND units_available >= ?";
        try (Connection con = DBconnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, units);
            ps.setString(2, bloodGroup);
            ps.setInt(3, units);

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
