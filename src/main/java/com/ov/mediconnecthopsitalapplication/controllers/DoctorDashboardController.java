package com.ov.mediconnecthopsitalapplication.controllers;

import com.ov.mediconnecthopsitalapplication.crud.DatabaseCRUD;
import com.ov.mediconnecthopsitalapplication.crud.RecordFormDialog;
import com.ov.mediconnecthopsitalapplication.crud.TableLoader;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class DoctorDashboardController {

    @FXML private Label doctorNameLabel;
    @FXML private Button logoutButton;
    @FXML private Button btnPatients;
    @FXML private Button btnPatientDetails;
    @FXML private Button btnBills;
    @FXML private Button btnRefresh;
    @FXML private StackPane contentArea;

    private String currentSql = null;
    private String currentTitle = null;
    private String currentTableName = null;

    public void setUserName(String name) {
        if (doctorNameLabel != null) {
            doctorNameLabel.setText(name != null ? "Dr. " + name : "Doctor");
        }
    }

    @FXML
    private void initialize() {
        // Button actions - Doctor can only access these three sections
        btnPatients.setOnAction(e -> loadTable("SELECT * FROM Patient", "My Patients", "Patient"));
        btnPatientDetails.setOnAction(e -> loadTable("SELECT * FROM patient_details", "Patient Visits / Details", "patient_details"));
        btnBills.setOnAction(e -> loadTable("SELECT * FROM bill", "Billing Records", "bill"));

        btnRefresh.setOnAction(e -> refreshCurrentTable());
        logoutButton.setOnAction(e -> logout());

        // Load initial view
        loadTable("SELECT * FROM Patient", "My Patients", "Patient");
    }

    private void loadTable(String sql, String title, String tableName) {
        currentSql = sql;
        currentTitle = title;
        currentTableName = tableName;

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

        // Search Field
        TextField searchField = new TextField();
        searchField.setPromptText("Search in any column...");
        searchField.setPrefWidth(400);
        HBox searchBox = new HBox(10, new Label("Search:"), searchField);

        // Create dynamic table with search
        TableView<ObservableList<String>> tableView = TableLoader.createDynamicTable(sql, searchField);
        tableView.setId("dataTable");

        container.getChildren().addAll(titleLabel, toolbar, searchBox, tableView);
        contentArea.getChildren().add(container);
    }

    private void deleteSelectedRecord(String tableName, ObservableList<String> row) {
        String pkValue = row.get(0); // Usually the first column is the Primary Key

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Delete");
        confirm.setHeaderText(null);
        confirm.setContentText("Are you sure you want to delete this record?");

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
}