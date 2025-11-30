package controller;

import dao.AppointmentDAO;
import model.Appointment;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.collections.FXCollections;

public class ViewAppointmentsController {

    @FXML
    private TableView<Appointment> table;

    public void initialize() {
        table.setItems(FXCollections.observableArrayList(AppointmentDAO.getAllAppointments()));
    }
}
