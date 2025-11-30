package controller;

import dao.DoctorDAO;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.Doctor;

public class ViewDoctorsController {

    @FXML private TableView<Doctor> doctorTable;
    @FXML private TableColumn<Doctor, Integer> colId;
    @FXML private TableColumn<Doctor, String> colName;
    @FXML private TableColumn<Doctor, String> colSpec;
    @FXML private TableColumn<Doctor, String> colPhone;

    @FXML private Button btnUpdate;
    @FXML private Button btnDelete;

    private Doctor selectedDoctor;

    @FXML
    public void initialize() {
        // set cell value factories - these use the Doctor getters (getId, getName, getSpecialization, getPhone)
        colId.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("name"));
        colSpec.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("specialization"));
        colPhone.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("phone"));

        loadDoctors();

        // row selection listener
        doctorTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            selectedDoctor = newSel;
            boolean rowSelected = newSel != null;
            btnUpdate.setDisable(!rowSelected);
            btnDelete.setDisable(!rowSelected);
        });

        btnDelete.setOnAction(e -> deleteSelected());
        btnUpdate.setOnAction(e -> openUpdateWindow());
    }

    private void loadDoctors() {
        ObservableList<Doctor> list = DoctorDAO.getAllDoctors();
        doctorTable.setItems(list);
    }

    private void deleteSelected() {
        if (selectedDoctor == null) return;

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, 
            "Delete doctor " + selectedDoctor.getName() + "?", ButtonType.YES, ButtonType.NO);
        confirm.setHeaderText(null);
        confirm.showAndWait().ifPresent(btn -> {
            if (btn == ButtonType.YES) {
                boolean ok = DoctorDAO.deleteDoctor(selectedDoctor.getId());
                if (ok) {
                    loadDoctors();
                    showInfo("Deleted", "Doctor removed successfully.");
                } else {
                    showError("Error", "Failed to delete doctor.");
                }
            }
        });
    }

    private void openUpdateWindow() {
        if (selectedDoctor == null) return;

        try {
            // set static field in UpdateDoctorController for simplicity (as before)
            controller.UpdateDoctorController.selectedDoctor = selectedDoctor;

            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                getClass().getResource("/appointment/fxml/UpdateDoctor.fxml")
            );
            javafx.scene.Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new javafx.scene.Scene(root));
            stage.setTitle("Update Doctor");
            stage.show();

        } catch (Exception ex) {
            ex.printStackTrace();
            showError("Error", "Unable to open update window: " + ex.getMessage());
        }
    }

    private void showInfo(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }

    private void showError(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }
}
