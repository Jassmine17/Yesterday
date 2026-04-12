package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JTable;
import net.proteanit.sql.DbUtils;

public class config {

    // DATABASE CONNECTION
    public Connection connectDB(){
    try{
        return DriverManager.getConnection(
        "jdbc:sqlite:yesterdayDB.db?busy_timeout=5000&journal_mode=WAL"
        );
    }catch(SQLException e){
        System.out.println(e);
        return null;
    }
}

    public void addRecord(String sql, Object... values) {
    try (Connection conn = connectDB();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        for (int i = 0; i < values.length; i++) {
            pst.setObject(i + 1, values[i]);
        }

        pst.executeUpdate();

        System.out.println("Record added successfully!");

    } catch (SQLException e) {
        System.out.println("Error adding record: " + e.getMessage());
    }
}
    
    public ResultSet getData(String sql) {

    try {
        Connection conn = connectDB();
        PreparedStatement pst = conn.prepareStatement(sql);

        return pst.executeQuery();

    } catch (SQLException e) {
        System.out.println("Get Data Error: " + e.getMessage());
        return null;
    }
    }

    // UPDATE RECORD
    public void updateData(String sql, Object... values) {
        try (Connection conn = connectDB();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            for (int i = 0; i < values.length; i++) {
                pst.setObject(i + 1, values[i]);
            }

            pst.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }

    // DELETE RECORD
    public void deleteData(String sql, Object... values) {
        try (Connection conn = connectDB();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            for (int i = 0; i < values.length; i++) {
                pst.setObject(i + 1, values[i]);
            }

            pst.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Delete Error: " + e.getMessage());
        }
    }

    // DISPLAY DATA TO JTABLE
    public void displayData(String sql, JTable table) {
        try (Connection conn = connectDB();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            table.setModel(DbUtils.resultSetToTableModel(rs));

        } catch (SQLException e) {
            System.out.println("Display Error: " + e.getMessage());
        }
    }

    // DISPLAY DATA WITH PARAMETERS (SEARCH)
    public void displayData(String sql, JTable table, Object... values) {
        try (Connection conn = connectDB();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            for (int i = 0; i < values.length; i++) {
                pst.setObject(i + 1, values[i]);
            }

            ResultSet rs = pst.executeQuery();
            table.setModel(DbUtils.resultSetToTableModel(rs));

        } catch (SQLException e) {
            System.out.println("Search Error: " + e.getMessage());
        }
    }

    // AUTHENTICATION (LOGIN)
    public String authenticate(String sql, Object... values) {
        try (Connection conn = connectDB();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            for (int i = 0; i < values.length; i++) {
                pst.setObject(i + 1, values[i]);
            }

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getString("type");
            }

        } catch (SQLException e) {
            System.out.println("Login Error: " + e.getMessage());
        }

        return null;
    }
}