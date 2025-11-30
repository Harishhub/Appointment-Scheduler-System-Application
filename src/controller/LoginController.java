package controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;

public class LoginController {

    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;

    public void login() {
        if(usernameField.getText().equals("harish") && passwordField.getText().equals("123")) {
            try {
                Stage stage = new Stage();
                stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/ui/dashboard.fxml"))));
                stage.show();
                usernameField.getScene().getWindow().hide();
            } catch (Exception e) { e.printStackTrace(); }
        } else {
            new Alert(Alert.AlertType.ERROR, "Invalid Login").show();
        }
    }
}
