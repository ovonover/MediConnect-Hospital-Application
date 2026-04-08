package com.ov.mediconnecthopsitalapplication.crud;

import com.ov.mediconnecthopsitalapplication.DatabaseConnection;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.sql.*;

public class TableLoader {

    /**
     * Creates a dynamic TableView with real-time search functionality
     */
    public static TableView<ObservableList<String>> createDynamicTable(String sql, TextField searchField) {
        TableView<ObservableList<String>> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            ResultSetMetaData meta = rs.getMetaData();
            int colCount = meta.getColumnCount();

            ObservableList<ObservableList<String>> data = FXCollections.observableArrayList();

            // Populate data
            while (rs.next()) {
                ObservableList<String> row = FXCollections.observableArrayList();
                for (int i = 1; i <= colCount; i++) {
                    String value = rs.getString(i);
                    row.add(value != null ? value : "");
                }
                data.add(row);
            }

            // Create columns dynamically
            for (int i = 1; i <= colCount; i++) {
                final int colIndex = i - 1;
                String colName = meta.getColumnName(i).replace("_", " ");
                TableColumn<ObservableList<String>, String> column = new TableColumn<>(colName);
                column.setCellValueFactory(cellData ->
                        new SimpleStringProperty(cellData.getValue().get(colIndex)));
                table.getColumns().add(column);
            }

            // Enable real-time search using FilteredList
            FilteredList<ObservableList<String>> filteredData = new FilteredList<>(data, p -> true);

            searchField.textProperty().addListener((observable, oldValue, newValue) -> {
                filteredData.setPredicate(row -> {
                    if (newValue == null || newValue.isEmpty()) {
                        return true;
                    }
                    String lowerFilter = newValue.toLowerCase();
                    return row.stream().anyMatch(cell ->
                            cell != null && cell.toLowerCase().contains(lowerFilter));
                });
            });

            // Bind sorted list to table
            SortedList<ObservableList<String>> sortedData = new SortedList<>(filteredData);
            sortedData.comparatorProperty().bind(table.comparatorProperty());
            table.setItems(sortedData);

        } catch (SQLException e) {
            System.err.println("Error loading table data: " + e.getMessage());
            e.printStackTrace();
        }

        return table;
    }
}