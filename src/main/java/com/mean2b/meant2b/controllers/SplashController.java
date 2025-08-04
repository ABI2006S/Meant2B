package com.mean2b.meant2b.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SplashController {
    @FXML
    private Button getStartedButton;

    @FXML
    private void handleGetStarted(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/ui/login.fxml"));
            Stage stage = (Stage) getStartedButton.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
