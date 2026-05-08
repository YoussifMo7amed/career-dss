package com.cdss.p5;

import com.cdss.p0.MainApp;
import javafx.fxml.FXML;

public class AboutController {
    @FXML
    public void back() {
        MainApp.showView("/com/cdss/view/Dashboard.fxml");
    }
}
