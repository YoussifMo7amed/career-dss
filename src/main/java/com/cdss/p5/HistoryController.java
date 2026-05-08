package com.cdss.p5;

import com.cdss.p0.MainApp;
import com.cdss.p0.AppConfig;
import com.cdss.p1.AssessmentResult;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;
import java.util.List;

public class HistoryController {
    @FXML private TableView<AssessmentResult> historyTable;
    @FXML private TableColumn<AssessmentResult, String> nameCol;
    @FXML private TableColumn<AssessmentResult, String> dateCol;
    @FXML private TableColumn<AssessmentResult, String> topCol;
    @FXML private TableColumn<AssessmentResult, String> scoreCol;
    @FXML private TableColumn<AssessmentResult, Void> actionCol;
    @FXML private TextField searchField;

    private static List<AssessmentResult> historyStore = new ArrayList<>();
    private ObservableList<AssessmentResult> masterData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        if (AppConfig.lastResult != null && !historyStore.contains(AppConfig.lastResult)) {
            historyStore.add(AppConfig.lastResult);
        }
        
        masterData.setAll(historyStore);

        nameCol.setCellValueFactory(new PropertyValueFactory<>("studentName"));
        dateCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getTimestamp().toString().replace("T", " ").substring(0, 16)));
        
        topCol.setCellValueFactory(cellData -> {
            if (cellData.getValue().getTopMatches().isEmpty()) return new SimpleStringProperty("N/A");
            return new SimpleStringProperty(cellData.getValue().getTopMatches().get(0).getTitle());
        });

        scoreCol.setCellValueFactory(cellData -> {
            if (cellData.getValue().getTopMatches().isEmpty()) return new SimpleStringProperty("0%");
            String topTitle = cellData.getValue().getTopMatches().get(0).getTitle();
            return new SimpleStringProperty(String.format("%.1f%%", cellData.getValue().getScores().get(topTitle)));
        });

        setupActionColumn();
        setupSearch();
    }

    private void setupActionColumn() {
        actionCol.setCellFactory(param -> new TableCell<>() {
            private final Button btn = new Button("OPEN");
            {
                btn.setStyle("-fx-background-color: #3a7bd5; -fx-text-fill: white; -fx-background-radius: 10; -fx-cursor: hand;");
                btn.setOnAction(event -> {
                    AssessmentResult res = getTableView().getItems().get(getIndex());
                    AppConfig.lastResult = res;
                    MainApp.showView("/com/cdss/view/Results.fxml");
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });
    }

    private void setupSearch() {
        FilteredList<AssessmentResult> filteredData = new FilteredList<>(masterData, p -> true);
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(res -> {
                if (newValue == null || newValue.isEmpty()) return true;
                String lower = newValue.toLowerCase();
                if (res.getStudentName().toLowerCase().contains(lower)) return true;
                if (!res.getTopMatches().isEmpty() && res.getTopMatches().get(0).getTitle().toLowerCase().contains(lower)) return true;
                return false;
            });
        });
        historyTable.setItems(filteredData);
    }

    @FXML
    public void clearHistory() {
        historyStore.clear();
        masterData.clear();
    }

    @FXML
    public void goHome() { MainApp.showView("/com/cdss/view/Dashboard.fxml"); }

    @FXML
    public void restart() { MainApp.showView("/com/cdss/view/Assessment.fxml"); }
}
