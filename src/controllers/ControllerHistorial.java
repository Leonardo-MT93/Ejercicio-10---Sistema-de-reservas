/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import ejercicio10.GestionHoteleria;
import models.Reserva;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

/**
 *
 * @author leona
 */


public class ControllerHistorial implements Initializable {
    
    @FXML
    private TableView<Reserva> tablaReservas;
    
    @FXML
    private TableColumn<Reserva, Integer> colHabitacion;
    
    @FXML
    private TableColumn<Reserva, String> colTipoHab;
    
    @FXML
    private TableColumn<Reserva, String> colCliente;
    
    @FXML
    private TableColumn<Reserva, String> colDni;
    
    @FXML
    private TableColumn<Reserva, LocalDate> colFecha;
    
    private GestionHoteleria gestion;
    private Stage stage;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colHabitacion.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getHabitacion().getNumero()).asObject());
        
        colTipoHab.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(cellData.getValue().getHabitacion().getTipo()));
        
        colCliente.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(cellData.getValue().getCliente().getNombre()));
        
        colDni.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(cellData.getValue().getCliente().getDni()));
        
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
    }
    
    public void setGestion(GestionHoteleria gestion) {
        this.gestion = gestion;
        cargarReservas();
    }
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    private void cargarReservas() {
        tablaReservas.setItems(FXCollections.observableArrayList(gestion.getReservas()));
    }
    
    @FXML
    private void cerrar() {
        stage.close();
    }
}