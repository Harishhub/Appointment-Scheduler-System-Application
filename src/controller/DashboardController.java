package controller;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    public void openAddDoctor() throws Exception {
        Stage stage = new Stage();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/ui/addDoctor.fxml"))));
        stage.show();
    }

    @FXML
    public void openAddAppointment() throws Exception {
        Stage stage = new Stage();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/ui/addAppointment.fxml"))));
        stage.show();
    }

    @FXML
    public void openViewAppointments() throws Exception {
        Stage stage = new Stage();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/ui/viewAppointments.fxml"))));
        stage.show();
    }

    @FXML
    private void viewdoctor(ActionEvent event) throws IOException {
        
        Stage stage = new Stage();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/ui/ViewDoctors.fxml"))));
        stage.show();
    }
}
