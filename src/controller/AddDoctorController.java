package controller;

import dao.DoctorDAO;
import model.Doctor;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;

public class AddDoctorController {

    @FXML private TextField nameField;
    @FXML private TextField specializationField;
    @FXML private TextField phoneField;

    public void saveDoctor() {
        String name = nameField.getText();
        String spec = specializationField.getText();
        String phone = phoneField.getText();

        // Validate empty fields
        if (name.isEmpty() || spec.isEmpty() || phone.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "All fields are required!").show();
            return;
        }

        // Create doctor object
        Doctor d = new Doctor(0, name, spec, phone);   // id = 0 (auto-generated)

        if (DoctorDAO.addDoctor(d))
            new Alert(Alert.AlertType.INFORMATION, "Doctor Added!").show();
        else
            new Alert(Alert.AlertType.ERROR, "Failed to Add Doctor!").show();
    }
}
