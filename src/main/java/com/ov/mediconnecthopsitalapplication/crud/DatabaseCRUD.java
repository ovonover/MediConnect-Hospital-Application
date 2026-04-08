package com.ov.mediconnecthopsitalapplication.crud;

import com.ov.mediconnecthopsitalapplication.DatabaseConnection;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseCRUD {

    // ================== ADD RECORD ==================
    public static boolean addRecord(String tableName, List<String> columnNames, List<String> values) {
        String pkCol = getPrimaryKeyColumn(tableName);

        StringBuilder sql = new StringBuilder("INSERT INTO " + tableName + " (");
        StringBuilder placeholders = new StringBuilder();

        for (String col : columnNames) {
            // Skip auto-increment bill_id
            if (tableName.equalsIgnoreCase("bill") && col.equalsIgnoreCase("bill_id")) continue;
            sql.append(col).append(",");
            placeholders.append("?,");
        }
        sql.setLength(sql.length() - 1);
        placeholders.setLength(placeholders.length() - 1);
        sql.append(") VALUES (").append(placeholders).append(")");

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            int paramIndex = 1;
            for (int i = 0; i < columnNames.size(); i++) {
                String col = columnNames.get(i);
                if (tableName.equalsIgnoreCase("bill") && col.equalsIgnoreCase("bill_id")) continue;
                pstmt.setString(paramIndex++, values.get(i));
            }

            pstmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            showError("Add Record Failed", e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // ================== UPDATE RECORD ==================
    public static boolean updateRecord(String tableName, List<String> columnNames, List<String> values, String pkValue) {
        String pkCol = getPrimaryKeyColumn(tableName);

        StringBuilder sql = new StringBuilder("UPDATE " + tableName + " SET ");
        for (String col : columnNames) {
            if (!col.equalsIgnoreCase(pkCol)) {
                sql.append(col).append(" = ?, ");
            }
        }
        sql.setLength(sql.length() - 2);
        sql.append(" WHERE ").append(pkCol).append(" = ?");

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            int paramIndex = 1;
            for (int i = 0; i < columnNames.size(); i++) {
                if (!columnNames.get(i).equalsIgnoreCase(pkCol)) {
                    pstmt.setString(paramIndex++, values.get(i));
                }
            }
            pstmt.setString(paramIndex, pkValue);

            pstmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            showError("Update Failed", e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // ================== DELETE RECORD ==================
    public static boolean deleteRecord(String tableName, String pkValue) {
        String pkCol = getPrimaryKeyColumn(tableName);

        String sql = "DELETE FROM " + tableName + " WHERE " + pkCol + " = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, pkValue);
            pstmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            showError("Delete Failed", e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // ================== HELPER METHODS ==================
    private static String getPrimaryKeyColumn(String tableName) {
        return switch (tableName.toLowerCase()) {
            case "staff" -> "StaffID";
            case "doctor" -> "DoctorID";
            case "patient" -> "PatientID";
            case "patient_details" -> "patient_details_id";
            case "bill" -> "bill_id";
            default -> "id";
        };
    }

    private static void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}