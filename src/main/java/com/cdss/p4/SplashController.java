package com.cdss.p4;

import com.cdss.p0.MainApp;
import javafx.fxml.FXML;

public class SplashController {
    @FXML
    public void enter() {
        MainApp.showView("/com/cdss/view/Dashboard.fxml");
    }
}
