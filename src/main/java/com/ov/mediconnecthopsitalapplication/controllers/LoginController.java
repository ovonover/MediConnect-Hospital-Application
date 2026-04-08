package com.ov.mediconnecthopsitalapplication.controllers;

import com.ov.mediconnecthopsitalapplication.DatabaseConnection;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.*;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;

    @FXML
    private void initialize() {
        loginButton.setOnAction(e -> handleLogin());
    }

    private void handleLogin() {
        String input = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if (input.isEmpty() || password.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Input Error", "Username and password are required.");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {

            String sql = "SELECT StaffID, StaffName FROM Staff WHERE (StaffID = ? OR StaffName = ?) AND Password = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, input);
                pstmt.setString(2, input);
                pstmt.setString(3, password);

                ResultSet rs = pstmt.executeQuery();

                if (rs.next()) {
                    String staffID = rs.getString("StaffID");
                    String staffName = rs.getString("StaffName");

                    boolean isDoctor = isDoctor(conn, staffID);

                    // Close login window
                    Stage loginStage = (Stage) loginButton.getScene().getWindow();
                    loginStage.close();

                    // Open correct dashboard and pass the name
                    if (isDoctor) {
                        loadDashboard("/doctors_dashboard.fxml", "Doctor Dashboard - MediConnect", staffName);
                    } else {
                        loadDashboard("/admin_dashboard.fxml", "Admin Dashboard - MediConnect", staffName);
                    }

                } else {
                    showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid username or password.");
                }
            }

        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to connect to database.\n" + e.getMessage());
            e.printStackTrace();
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Loading Error", "Could not load dashboard.");
            e.printStackTrace();
        }
    }

    private boolean isDoctor(Connection conn, String staffID) throws SQLException {
        String sql = "SELECT 1 FROM Doctor WHERE DoctorID = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, staffID);
            return pstmt.executeQuery().next();
        }
    }

    private void loadDashboard(String fxmlPath, String title, String userName) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
        Parent root = loader.load();

        // Pass the user name to the dashboard controller
        Object controller = loader.getController();
        if (controller instanceof AdminDashboardController) {
            ((AdminDashboardController) controller).setUserName(userName);
        } else if (controller instanceof DoctorDashboardController) {
            ((DoctorDashboardController) controller).setUserName(userName);
        }

        Stage stage = new Stage();
        stage.setTitle(title);
        stage.setScene(new Scene(root));
        stage.setResizable(true);
        stage.show();
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}