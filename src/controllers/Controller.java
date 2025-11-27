package controllers;

import ejercicio10.GestionHoteleria;
import models.Habitacion;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class Controller implements Initializable {
    
    @FXML
    private TableView<Habitacion> tablaHabitaciones;
    
    @FXML
    private TableColumn<Habitacion, Integer> colNumero;
    
    @FXML
    private TableColumn<Habitacion, String> colTipo;
    
    @FXML
    private TableColumn<Habitacion, String> colEstado;
    
    @FXML
    private Button btnReservar;
    
    @FXML
    private Button btnLiberar;
    
    @FXML
    private Button btnHistorial;
    
    private GestionHoteleria gestion;
    private ObservableList<Habitacion> listaHabitaciones;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            gestion = new GestionHoteleria();
            listaHabitaciones = FXCollections.observableArrayList();
            
            colNumero.setCellValueFactory(new PropertyValueFactory<>("numero"));
            colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
            colEstado.setCellValueFactory(cellData -> {
                String estado = cellData.getValue().isOcupada() ? "Ocupada" : "Disponible";
                return new javafx.beans.property.SimpleStringProperty(estado);
            });
            
            cargarHabitaciones();
            
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al inicializar", e.getMessage());
        }
    }
    
    private void cargarHabitaciones() {
        listaHabitaciones.clear();
        listaHabitaciones.addAll(gestion.getHabitaciones());
        tablaHabitaciones.setItems(listaHabitaciones);
        tablaHabitaciones.refresh();
    }
    
    @FXML
    private void abrirVistaRegistro() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("../views/vistaRegistro.fxml"));
            Scene s = new Scene(loader.load());
            ControllerRegistro controller = loader.getController();
            controller.setGestion(gestion);
            Stage st = new Stage();
            controller.setStage(st);
            st.initModality(Modality.APPLICATION_MODAL);
            st.setTitle("Registrar Reserva");
            st.setScene(s);
            st.showAndWait();
            
            cargarHabitaciones();
            
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir la vista de registro: " + e.getMessage());
        }
    }
    
    @FXML
    private void liberarHabitacion() {
        Habitacion seleccionada = tablaHabitaciones.getSelectionModel().getSelectedItem();
        
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Advertencia", "Seleccione una habitación");
            return;
        }
        
        try {
            gestion.liberarHabitacion(seleccionada.getNumero());
            cargarHabitaciones();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Habitación liberada correctamente");
            
        } catch (IllegalStateException | IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", e.getMessage());
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "Error al liberar habitación: " + e.getMessage());
        }
    }
    
    @FXML
    private void abrirVistaHistorial() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("../views/vistaHistorial.fxml"));
            Scene s = new Scene(loader.load());
            ControllerHistorial controller = loader.getController();
            controller.setGestion(gestion);
            Stage st = new Stage();
            controller.setStage(st);
            st.initModality(Modality.APPLICATION_MODAL);
            st.setTitle("Historial de Reservas");
            st.setScene(s);
            st.showAndWait();
            
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir el historial: " + e.getMessage());
        }
    }
    
    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}