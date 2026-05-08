package com.cdss.p4;

import com.cdss.p0.MainApp;
import com.cdss.p0.AppConfig;
import com.cdss.p1.Question;
import com.cdss.p2.Repository;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.util.List;

public class AssessmentController {
    @FXML private Text progressText;
    @FXML private ProgressBar progressBar;
    @FXML private Text categoryLabel;
    @FXML private Text questionText;
    @FXML private Text scenarioText;
    @FXML private VBox scenarioBox;
    @FXML private HBox optionsContainer;
    @FXML private Button prevBtn;
    @FXML private Button nextBtn;

    private ToggleGroup ansGroup = new ToggleGroup();
    private List<Question> questions;
    private int currentIndex = 0;
    private Repository repository = new Repository();

    @FXML
    public void initialize() {
        questions = repository.getAllQuestions();
        setupOptions();
        showQuestion();
    }

    private void setupOptions() {
        for (int i = 1; i <= 5; i++) {
            ToggleButton tb = new ToggleButton(String.valueOf(i));
            tb.setToggleGroup(ansGroup);
            tb.setUserData(i);
            tb.getStyleClass().add("rating-toggle");
            tb.setPrefWidth(80);
            optionsContainer.getChildren().add(tb);
        }
    }

    private void showQuestion() {
        Question q = questions.get(currentIndex);
        progressText.setText("Question " + (currentIndex + 1) + " of " + questions.size());
        progressBar.setProgress((double)(currentIndex + 1) / questions.size());
        
        categoryLabel.setText(q.getCategory().toUpperCase());
        questionText.setText(q.getText());
        
        if (q.getScenario() != null && !q.getScenario().isEmpty()) {
            scenarioBox.setVisible(true);
            scenarioText.setText("Context: " + q.getScenario());
        } else {
            scenarioBox.setVisible(false);
        }

        Integer prevAns = AppConfig.responses.get(q.getId());
        if (prevAns != null) {
            ansGroup.getToggles().get(prevAns - 1).setSelected(true);
        } else {
            ansGroup.getToggles().get(2).setSelected(true);
        }

        prevBtn.setVisible(currentIndex > 0);
        nextBtn.setText(currentIndex == questions.size() - 1 ? "FINISH TEST" : "NEXT QUESTION");
    }

    @FXML
    public void nextQuestion() {
        saveCurrentAnswer();
        if (currentIndex < questions.size() - 1) {
            currentIndex++;
            showQuestion();
        } else {
            MainApp.showView("/com/cdss/view/DragDrop.fxml");
        }
    }

    @FXML
    public void previousQuestion() {
        saveCurrentAnswer();
        if (currentIndex > 0) {
            currentIndex--;
            showQuestion();
        }
    }

    private void saveCurrentAnswer() {
        ToggleButton selected = (ToggleButton) ansGroup.getSelectedToggle();
        if (selected != null) {
            int val = (int) selected.getUserData();
            AppConfig.responses.put(questions.get(currentIndex).getId(), val);
        }
    }

    @FXML
    public void cancel() {
        MainApp.showView("/com/cdss/view/Dashboard.fxml");
    }
}
