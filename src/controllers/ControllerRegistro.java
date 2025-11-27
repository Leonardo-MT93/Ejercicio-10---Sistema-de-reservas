/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import ejercicio10.GestionHoteleria;
import models.Cliente;
import models.Habitacion;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

/**
 *
 * @author leona
 */


public class ControllerRegistro implements Initializable {
    
    @FXML
    private TextField txtNombre;
    
    @FXML
    private TextField txtDni;
    
    @FXML
    private ComboBox<Habitacion> comboHabitaciones;
    
    @FXML
    private DatePicker dateFecha;
    
    private GestionHoteleria gestion;
    private Stage stage;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }
    
    public void setGestion(GestionHoteleria gestion) {
        this.gestion = gestion;
        cargarHabitacionesDisponibles();
    }
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    private void cargarHabitacionesDisponibles() {
        comboHabitaciones.setItems(FXCollections.observableArrayList(gestion.getHabitacionesDisponibles()));
    }
    
    @FXML
    private void confirmarReserva() {
        String nombre = txtNombre.getText().trim();
        String dni = txtDni.getText().trim();
        Habitacion habitacion = comboHabitaciones.getValue();
        LocalDate fecha = dateFecha.getValue();
        
        if (nombre.isEmpty() || dni.isEmpty() || habitacion == null || fecha == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Advertencia", "Todos los campos son obligatorios");
            return;
        }
        
        try {
            Cliente cliente = new Cliente(nombre, dni);
            gestion.reservarHabitacion(habitacion.getNumero(), cliente, fecha);
            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Reserva realizada correctamente");
            stage.close();
            
        } catch (IllegalStateException | IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", e.getMessage());
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "Error al realizar la reserva: " + e.getMessage());
        }
    }
    
    @FXML
    private void cancelar() {
        stage.close();
    }
    
    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
