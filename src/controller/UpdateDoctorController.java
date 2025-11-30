package controller;

import dao.DoctorDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import model.Doctor;

public class UpdateDoctorController {

    public static Doctor selectedDoctor;

    private TextField txtName;
    private TextField txtSpec;
    private TextField txtPhone;

    public void initialize() {
        if (selectedDoctor != null) {
            txtName.setText(selectedDoctor.getName());
            txtSpec.setText(selectedDoctor.getSpecialization());
            txtPhone.setText(selectedDoctor.getPhone());
        }
    }

    public void updateDoctor() {
        selectedDoctor.setName(txtName.getText());
        selectedDoctor.setSpecialization(txtSpec.getText());
        selectedDoctor.setPhone(txtPhone.getText());

        boolean success = DoctorDAO.updateDoctor(selectedDoctor);

        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("Updated");
        a.setHeaderText(null);

        if (success) {
            a.setContentText("Doctor updated successfully.");
        } else {
            a.setContentText("Failed to update doctor.");
        }

        a.show();
    }
}
