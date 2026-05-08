package com.cdss.p4;

import com.cdss.p0.MainApp;
import com.cdss.p0.AppConfig;
import com.cdss.p1.DepartmentProfile;
import com.cdss.p2.Repository;
import com.cdss.p3.RecommendationEngine;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.*;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

import java.util.HashSet;
import java.util.Set;

public class DragDropController {
    @FXML private FlowPane sourceContainer;
    @FXML private VBox highZone;
    @FXML private VBox medZone;
    @FXML private VBox lowZone;

    private Repository repository = new Repository();
    private Set<String> high = new HashSet<>();
    private Set<String> med = new HashSet<>();
    private Set<String> low = new HashSet<>();

    @FXML
    public void initialize() {
        for (DepartmentProfile dept : repository.getAllDepartments()) {
            sourceContainer.getChildren().add(createChip(dept));
        }
        setupZone(highZone, high);
        setupZone(medZone, med);
        setupZone(lowZone, low);
    }

    private Label createChip(DepartmentProfile dept) {
        Label chip = new Label(dept.getId());
        chip.getStyleClass().add("dept-chip");
        
        chip.setOnDragDetected(event -> {
            Dragboard db = chip.startDragAndDrop(TransferMode.MOVE);
            ClipboardContent content = new ClipboardContent();
            content.putString(dept.getId());
            db.setContent(content);
            event.consume();
        });

        return chip;
    }

    private void setupZone(VBox zone, Set<String> targetSet) {
        zone.setOnDragOver(event -> {
            if (event.getGestureSource() != zone && event.getDragboard().hasString()) {
                event.acceptTransferModes(TransferMode.MOVE);
                zone.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-border-color: white;");
            }
            event.consume();
        });

        zone.setOnDragExited(event -> {
            zone.setStyle("");
            event.consume();
        });

        zone.setOnDragDropped(event -> {
            Dragboard db = event.getDragboard();
            boolean success = false;
            if (db.hasString()) {
                String id = db.getString();
                // Ensure it's not already in ANY zone
                if (!high.contains(id) && !med.contains(id) && !low.contains(id)) {
                    targetSet.add(id);
                    Label chip = new Label(id);
                    chip.getStyleClass().add("dept-chip");
                    zone.getChildren().add(chip);
                    sourceContainer.getChildren().removeIf(n -> ((Label)n).getText().equals(id));
                }
                success = true;
            }
            event.setDropCompleted(success);
            event.consume();
        });
    }

    @FXML
    public void calculate() {
        AppConfig.highPriorityDepts = high;
        AppConfig.medPriorityDepts = med;
        AppConfig.lowPriorityDepts = low;
        
        RecommendationEngine engine = new RecommendationEngine(repository);
        AppConfig.lastResult = engine.runDSS(AppConfig.studentName, AppConfig.responses, high, med, low);
        MainApp.showView("/com/cdss/view/Results.fxml");
    }

    @FXML
    public void back() {
        MainApp.showView("/com/cdss/view/Assessment.fxml");
    }
}
