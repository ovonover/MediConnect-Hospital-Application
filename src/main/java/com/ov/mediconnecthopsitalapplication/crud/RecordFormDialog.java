package com.ov.mediconnecthopsitalapplication.crud;

import com.ov.mediconnecthopsitalapplication.DatabaseConnection;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class RecordFormDialog {

    /**
     * Shows a form dialog for Add or Edit record
     *
     * @param tableName   The database table name
     * @param rowData     Existing row data (null if adding new record)
     * @param isNew       true = Add New, false = Edit
     * @param onSuccess   Callback to refresh the table after successful operation
     */
    public static void showForm(String tableName, ObservableList<String> rowData, boolean isNew, Runnable onSuccess) {

        Stage formStage = new Stage();
        formStage.setTitle(isNew ? "Add New Record - " + tableName : "Edit Record - " + tableName);

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(12);
        grid.setPadding(new Insets(20));

        List<String> columnNames = getColumnNames(tableName);
        List<TextField> textFields = new ArrayList<>();

        for (int i = 0; i < columnNames.size(); i++) {
            String colName = columnNames.get(i);
            Label label = new Label(colName.replace("_", " ") + ":");

            TextField tf = new TextField();
            if (rowData != null) {
                tf.setText(rowData.get(i));
            }

            // Disable primary key field when editing
            String pkCol = getPrimaryKeyColumn(tableName);
            if (!isNew && colName.equalsIgnoreCase(pkCol)) {
                tf.setEditable(false);
            }

            // For bill_id on new record (auto-increment)
            if (isNew && tableName.equalsIgnoreCase("bill") && colName.equalsIgnoreCase("bill_id")) {
                tf.setEditable(false);
                tf.setPromptText("Auto Generated");
            }

            grid.add(label, 0, i);
            grid.add(tf, 1, i);
            textFields.add(tf);
        }

        Button saveButton = new Button(isNew ? "Add Record" : "Update Record");
        Button cancelButton = new Button("Cancel");

        saveButton.setOnAction(e -> {
            boolean success = saveToDatabase(tableName, columnNames, textFields, isNew, rowData);
            if (success) {
                formStage.close();
                if (onSuccess != null) onSuccess.run();
            }
        });

        cancelButton.setOnAction(e -> formStage.close());

        HBox buttonBox = new HBox(15, saveButton, cancelButton);
        buttonBox.setStyle("-fx-alignment: center; -fx-padding: 10;");

        VBox root = new VBox(20, grid, buttonBox);
        root.setPadding(new Insets(10));

        Scene scene = new Scene(root);
        formStage.setScene(scene);
        formStage.setResizable(false);
        formStage.show();
    }

    private static List<String> getColumnNames(String tableName) {
        List<String> columns = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM " + tableName + " LIMIT 0")) {

            ResultSetMetaData meta = rs.getMetaData();
            for (int i = 1; i <= meta.getColumnCount(); i++) {
                columns.add(meta.getColumnName(i));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return columns;
    }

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

    private static boolean saveToDatabase(String tableName, List<String> columnNames,
                                          List<TextField> textFields, boolean isNew, ObservableList<String> oldRow) {

        List<String> values = new ArrayList<>();
        for (TextField tf : textFields) {
            values.add(tf.getText().trim());
        }

        if (isNew) {
            return DatabaseCRUD.addRecord(tableName, columnNames, values);
        } else {
            String pkCol = getPrimaryKeyColumn(tableName);
            int pkIndex = columnNames.indexOf(pkCol);
            String pkValue = oldRow != null ? oldRow.get(pkIndex) : "";
            return DatabaseCRUD.updateRecord(tableName, columnNames, values, pkValue);
        }
    }
}