package com.cdss.p4;

import com.cdss.p0.MainApp;
import com.cdss.p0.AppConfig;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class DashboardController {
    @FXML
    private TextField nameField;
    @FXML
    private Text studentGreeting;

    @FXML
    public void initialize() {
        studentGreeting.setText("Current Session: " + AppConfig.studentName);
        nameField.setText(AppConfig.studentName);
    }

    @FXML
    public void startAssessment() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Identification Required");
            alert.setContentText("Please enter a student name to personalize the decision support process.");
            alert.showAndWait();
            return;
        }
        AppConfig.studentName = name;
        MainApp.showView("/com/cdss/view/Assessment.fxml");
    }

    @FXML
    public void goToHistory() {
        MainApp.showView("/com/cdss/view/History.fxml");
    }

    @FXML
    public void goToAbout() {
        MainApp.showView("/com/cdss/view/About.fxml");
    }
}
