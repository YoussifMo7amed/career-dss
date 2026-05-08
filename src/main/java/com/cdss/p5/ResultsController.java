package com.cdss.p5;

import com.cdss.p0.MainApp;
import com.cdss.p0.AppConfig;
import com.cdss.p1.AssessmentResult;
import com.cdss.p1.DepartmentProfile;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.Priority;
import javafx.scene.text.Text;
import javafx.scene.control.Label;

import java.util.List;
import java.util.Map;

public class ResultsController {
    @FXML private Text topDeptTitle;
    @FXML private Text topDeptScore;
    @FXML private Text explanationText;
    @FXML private Text strengthsText;
    @FXML private Text improvementsText;
    @FXML private BarChart<String, Number> scoreChart;
    @FXML private VBox alternativesBox;

    @FXML
    public void initialize() {
        AssessmentResult result = AppConfig.lastResult;
        if (result == null) return;

        DepartmentProfile top = result.getTopMatches().get(0);
        double topMatchVal = result.getScores().get(top.getTitle());
        
        topDeptTitle.setText(top.getTitle().toUpperCase());
        topDeptScore.setText(String.format("%.1f%%", topMatchVal));
        explanationText.setText(result.getExplanation());
        strengthsText.setText(result.getStrengths());
        improvementsText.setText(result.getImprovements());

        // Setup Chart
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        for (Map.Entry<String, Double> entry : result.getScores().entrySet()) {
            series.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
        }
        scoreChart.getData().add(series);

        // Fill Alternatives with Progress Bars
        List<DepartmentProfile> matches = result.getTopMatches();
        for (int i = 1; i < matches.size(); i++) {
            DepartmentProfile d = matches.get(i);
            double score = result.getScores().get(d.getTitle());
            
            VBox item = new VBox(5);
            HBox labels = new HBox();
            Label title = new Label((i+1) + ". " + d.getTitle());
            title.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
            Region spacer = new Region();
            HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);
            Label pct = new Label(String.format("%.1f%%", score));
            pct.setStyle("-fx-text-fill: #94a3b8;");
            labels.getChildren().addAll(title, spacer, pct);
            
            ProgressBar pb = new ProgressBar(score / 100.0);
            pb.setMaxWidth(Double.MAX_VALUE);
            pb.setStyle("-fx-accent: #3a7bd5; -fx-control-inner-background: rgba(255,255,255,0.05);");
            
            item.getChildren().addAll(labels, pb);
            alternativesBox.getChildren().add(item);
        }
    }

    @FXML
    public void viewDetails() {
        AppConfig.selectedDept = AppConfig.lastResult.getTopMatches().get(0);
        MainApp.showView("/com/cdss/view/Details.fxml");
    }

    @FXML
    public void restart() {
        MainApp.showView("/com/cdss/view/Assessment.fxml");
    }

    @FXML
    public void goHome() {
        MainApp.showView("/com/cdss/view/Dashboard.fxml");
    }

    @FXML
    public void goHistory() {
        MainApp.showView("/com/cdss/view/History.fxml");
    }
}
