/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.io.Serializable;
import java.time.LocalDate;

/**
 *
 * @author leona
 */

public class Reserva implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Habitacion habitacion;
    private Cliente cliente;
    private LocalDate fecha;
    
    public Reserva(Habitacion habitacion, Cliente cliente, LocalDate fecha) {
        this.habitacion = habitacion;
        this.cliente = cliente;
        this.fecha = fecha;
    }
    
    public Habitacion getHabitacion() {
        return habitacion;
    }
    
    public void setHabitacion(Habitacion habitacion) {
        this.habitacion = habitacion;
    }
    
    public Cliente getCliente() {
        return cliente;
    }
    
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
    public LocalDate getFecha() {
        return fecha;
    }
    
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    
    @Override
    public String toString() {
        return "Reserva: " + habitacion + " - " + cliente + " - Fecha: " + fecha;
    }
}