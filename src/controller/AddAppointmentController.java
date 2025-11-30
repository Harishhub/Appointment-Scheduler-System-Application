package controller;

import dao.AppointmentDAO;
import dao.DoctorDAO;
import model.Appointment;
import model.Doctor;

import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;

public class AddAppointmentController {

    @FXML
    private ComboBox<String> doctorBox;
    @FXML
    private TextField patientField;
    @FXML
    private DatePicker datePicker;
    @FXML
    private ComboBox<String> timeBox;

    public void initialize() {

        for (Doctor d : DoctorDAO.getAllDoctors()) {
            doctorBox.getItems().add(d.getId() + " - " + d.getName());
        }

        // Disable past dates in the date picker (only present day and future days are enabled)
        datePicker.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                setDisable(empty || date.isBefore(LocalDate.now()));
            }
        });

        // Use property listeners to load available times when doctor or date changes
        doctorBox.valueProperty().addListener((obs, oldVal, newVal) -> loadAvailableTime());
        datePicker.valueProperty().addListener((obs, oldVal, newVal) -> loadAvailableTime());
    }

    private void loadAvailableTime() {

        timeBox.getItems().clear();

        if (doctorBox.getValue() == null || datePicker.getValue() == null)
            return;

        String selected = doctorBox.getValue();
        int doctorId = Integer.parseInt(selected.substring(0, selected.indexOf(" - ")));
        LocalDate selectedDate = datePicker.getValue();

        java.util.List<String> slots = AppointmentDAO.getAvailableSlots(doctorId, selectedDate.toString());
        if (selectedDate.isEqual(LocalDate.now())) {
            
            LocalTime now = LocalTime.now();
            
            slots.removeIf(timeStr -> {
                LocalTime t = LocalTime.parse(timeStr);
                return t.isBefore(now);   // hide past slots
            });
        }
        timeBox.getItems().addAll(slots);
    }

    public void saveAppointment() {

        if (doctorBox.getValue() == null ||
                patientField.getText().isEmpty() ||
                datePicker.getValue() == null ||
                timeBox.getValue() == null) {

            new Alert(Alert.AlertType.ERROR, "All fields required!").show();
            return;
        }

        String selected = doctorBox.getValue();
        int doctorId = Integer.parseInt(selected.substring(0, selected.indexOf(" - ")));

        LocalDate selectedDate = datePicker.getValue();
        LocalTime selectedTime = LocalTime.parse(timeBox.getValue());

        // Check if the selected date and time is in the past (additional safety check)
        if (selectedDate.isBefore(LocalDate.now()) || (selectedDate.isEqual(LocalDate.now()) && selectedTime.isBefore(LocalTime.now()))) {
            new Alert(Alert.AlertType.ERROR, "Cannot book appointment in the past!").show();
            return;
        }

        Appointment a = new Appointment(
                doctorId,
                patientField.getText(),
                datePicker.getValue().toString(),
                timeBox.getValue(),
                "Scheduled"
        );

        if (AppointmentDAO.addAppointment(a))
            new Alert(Alert.AlertType.INFORMATION, "Appointment Booked Successfully!").show();
        else
            new Alert(Alert.AlertType.ERROR, "Failed to Book Appointment!").show();
    }
}