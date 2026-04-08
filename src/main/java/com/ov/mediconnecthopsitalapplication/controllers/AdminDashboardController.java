package com.ov.mediconnecthopsitalapplication.controllers;

import com.ov.mediconnecthopsitalapplication.DatabaseConnection;
import com.ov.mediconnecthopsitalapplication.crud.DatabaseCRUD;
import com.ov.mediconnecthopsitalapplication.crud.RecordFormDialog;
import com.ov.mediconnecthopsitalapplication.crud.TableLoader;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AdminDashboardController {

    @FXML private Label adminNameLabel;
    @FXML private Button logoutButton;
    @FXML private Button btnStaff, btnDoctors, btnPatients, btnPatientDetails, btnBills, btnDashboardOverview, btnRefreshAll;
    @FXML private StackPane contentArea;

    private String currentSql = null;
    private String currentTitle = null;
    private String currentTableName = null;

    public void setUserName(String name) {
        if (adminNameLabel != null) adminNameLabel.setText(name != null ? name : "Admin");
    }

    @FXML
    private void initialize() {
        btnStaff.setOnAction(e -> loadTable("SELECT * FROM Staff", "Staff Management", "Staff"));
        btnDoctors.setOnAction(e -> loadTable("SELECT * FROM Doctor", "Doctors", "Doctor"));
        btnPatients.setOnAction(e -> loadTable("SELECT * FROM Patient", "Patients", "Patient"));
        btnPatientDetails.setOnAction(e -> loadTable("SELECT * FROM patient_details", "Patient Visits", "patient_details"));
        btnBills.setOnAction(e -> loadTable("SELECT * FROM bill", "Billing Records", "bill"));
        btnDashboardOverview.setOnAction(e -> loadOverview());
        btnRefreshAll.setOnAction(e -> refreshCurrentTable());

        logoutButton.setOnAction(e -> logout());
        loadOverview();
    }

    private void loadTable(String sql, String title, String tableName) {
        currentSql = sql;
        currentTitle = title;
        currentTableName = tableName;

        // Clear previous content
        contentArea.getChildren().clear();

        VBox container = new VBox(15);
        container.setStyle("-fx-padding: 20;");

        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        // Toolbar with CRUD buttons
        Button addBtn = new Button("➕ Add New");
        Button editBtn = new Button("✏️ Edit Selected");
        Button deleteBtn = new Button("🗑️ Delete Selected");

        addBtn.setOnAction(e -> RecordFormDialog.showForm(tableName, null, true, this::refreshCurrentTable));
        editBtn.setOnAction(e -> {
            TableView<ObservableList<String>> table = findTableView();
            if (table != null) {
                ObservableList<String> selected = table.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    RecordFormDialog.showForm(tableName, selected, false, this::refreshCurrentTable);
                } else {
                    showAlert("Warning", "Please select a row to edit.");
                }
            }
        });

        deleteBtn.setOnAction(e -> {
            TableView<ObservableList<String>> table = findTableView();
            if (table != null) {
                ObservableList<String> selected = table.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    deleteSelectedRecord(tableName, selected);
                } else {
                    showAlert("Warning", "Please select a row to delete.");
                }
            }
        });

        HBox toolbar = new HBox(10, addBtn, editBtn, deleteBtn);

        TextField searchField = new TextField();
        searchField.setPromptText("Search in any column...");
        searchField.setPrefWidth(400);
        HBox searchBox = new HBox(10, new Label("Search:"), searchField);

        TableView<ObservableList<String>> tableView = TableLoader.createDynamicTable(sql, searchField);
        tableView.setId("dataTable");

        container.getChildren().addAll(titleLabel, toolbar, searchBox, tableView);
        contentArea.getChildren().add(container);
    }

    private void deleteSelectedRecord(String tableName, ObservableList<String> row) {
        String pkValue = row.get(0); // Usually first column is PK
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Delete this record permanently?", ButtonType.YES, ButtonType.NO);
        confirm.setTitle("Confirm Delete");

        if (confirm.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) {
            if (DatabaseCRUD.deleteRecord(tableName, pkValue)) {
                showAlert("Success", "Record deleted successfully!");
                refreshCurrentTable();
            }
        }
    }

    private TableView<ObservableList<String>> findTableView() {
        return (TableView<ObservableList<String>>) contentArea.lookup("#dataTable");
    }

    private void refreshCurrentTable() {
        if (currentSql != null && currentTableName != null) {
            loadTable(currentSql, currentTitle, currentTableName);
        }
    }

    private void logout() {
        ((Stage) logoutButton.getScene().getWindow()).close();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    // Keep your loadOverview() method here...
    private void loadOverview() {
        currentSql = null;
        currentTitle = null;
        currentTableName = null;

        contentArea.getChildren().clear();

        VBox container = new VBox(20);
        container.setStyle("-fx-padding: 30;");

        Label titleLabel = new Label("Admin Dashboard Overview");
        titleLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        GridPane statsGrid = new GridPane();
        statsGrid.setHgap(30);
        statsGrid.setVgap(20);

        // Live statistics cards
        statsGrid.add(createStatCard("Total Staff", getRowCount("Staff")), 0, 0);
        statsGrid.add(createStatCard("Total Doctors", getRowCount("Doctor")), 1, 0);
        statsGrid.add(createStatCard("Total Patients", getRowCount("Patient")), 0, 1);
        statsGrid.add(createStatCard("Total Visits", getRowCount("patient_details")), 1, 1);
        statsGrid.add(createStatCard("Total Bills", getRowCount("bill")), 0, 2);

        container.getChildren().addAll(titleLabel, statsGrid);
        contentArea.getChildren().add(container);
    }

    private Label createStatCard(String label, int count) {
        Label card = new Label(label + "\n\n" + count);
        card.setStyle("-fx-background-color: #3498db; " +
                "-fx-text-fill: white; " +
                "-fx-font-size: 18px; " +
                "-fx-font-weight: bold; " +
                "-fx-padding: 25; " +
                "-fx-background-radius: 12; " +
                "-fx-alignment: center;");
        card.setMinWidth(220);
        card.setMinHeight(100);
        return card;
    }

    private int getRowCount(String tableName) {
        String sql = "SELECT COUNT(*) FROM " + tableName;
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Error getting count for " + tableName + ": " + e.getMessage());
        }
        return 0;
    }
}