package com.cdss.p5;

import com.cdss.p0.MainApp;
import com.cdss.p0.AppConfig;
import com.cdss.p1.DepartmentProfile;
import javafx.fxml.FXML;
import javafx.scene.text.Text;

public class DetailsController {
    @FXML private Text titleText;
    @FXML private Text descText;
    @FXML private Text studentText;
    @FXML private Text skillsText;
    @FXML private Text subjectsText;
    @FXML private Text careerText;

    @FXML
    public void initialize() {
        DepartmentProfile dept = AppConfig.selectedDept;
        if (dept == null) return;

        titleText.setText(dept.getTitle().toUpperCase());
        descText.setText(dept.getDescription());
        studentText.setText(dept.getSuitableStudent());
        skillsText.setText(dept.getCoreSkills());
        subjectsText.setText(dept.getSubjects());
        careerText.setText(dept.getCareerPaths());
    }

    @FXML
    public void back() {
        MainApp.showView("/com/cdss/view/Results.fxml");
    }
}
