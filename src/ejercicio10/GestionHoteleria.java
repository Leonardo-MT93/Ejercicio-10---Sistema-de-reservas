/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio10;

import models.Habitacion;
import models.Cliente;
import models.Reserva;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author leona
 */

public class GestionHoteleria {
    private static final String ARCHIVO_HABITACIONES = "habitaciones.dat";
    private static final String ARCHIVO_RESERVAS = "reservas.dat";
    
    private List<Habitacion> habitaciones;
    private List<Reserva> reservas;
    
    public GestionHoteleria() {
        habitaciones = new ArrayList<>();
        reservas = new ArrayList<>();
        cargarHabitaciones();
        cargarReservas();
    }
    
    public void cargarHabitaciones() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_HABITACIONES))) {
            habitaciones = (List<Habitacion>) ois.readObject();
        } catch (FileNotFoundException e) {
            inicializarHabitaciones();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Error al cargar habitaciones: " + e.getMessage());
        }
    }
    
    private void inicializarHabitaciones() {
        habitaciones.add(new Habitacion(101, "Simple", false));
        habitaciones.add(new Habitacion(102, "Simple", false));
        habitaciones.add(new Habitacion(201, "Doble", false));
        habitaciones.add(new Habitacion(202, "Doble", false));
        guardarHabitaciones();
    }
    
    public void guardarHabitaciones() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_HABITACIONES))) {
            oos.writeObject(habitaciones);
        } catch (IOException e) {
            throw new RuntimeException("Error al guardar habitaciones: " + e.getMessage());
        }
    }
    
    public void cargarReservas() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_RESERVAS))) {
            reservas = (List<Reserva>) ois.readObject();
        } catch (FileNotFoundException e) {
            reservas = new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Error al cargar reservas: " + e.getMessage());
        }
    }
    
    public void guardarReservas() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_RESERVAS))) {
            oos.writeObject(reservas);
        } catch (IOException e) {
            throw new RuntimeException("Error al guardar reservas: " + e.getMessage());
        }
    }
    
    public void reservarHabitacion(int numeroHabitacion, Cliente cliente, LocalDate fecha) {
        Habitacion habitacion = buscarHabitacion(numeroHabitacion);
        
        if (habitacion == null) {
            throw new IllegalArgumentException("Habitación no encontrada");
        }
        
        if (habitacion.isOcupada()) {
            throw new IllegalStateException("La habitación ya está ocupada");
        }
        
        habitacion.setOcupada(true);
        Reserva reserva = new Reserva(habitacion, cliente, fecha);
        reservas.add(reserva);
        
        guardarHabitaciones();
        guardarReservas();
    }
    
    public void liberarHabitacion(int numeroHabitacion) {
        Habitacion habitacion = buscarHabitacion(numeroHabitacion);
        
        if (habitacion == null) {
            throw new IllegalArgumentException("Habitación no encontrada");
        }
        
        if (!habitacion.isOcupada()) {
            throw new IllegalStateException("La habitación ya está libre");
        }
        
        habitacion.setOcupada(false);
        guardarHabitaciones();
    }
    
    private Habitacion buscarHabitacion(int numero) {
        for (Habitacion h : habitaciones) {
            if (h.getNumero() == numero) {
                return h;
            }
        }
        return null;
    }
    
    public List<Habitacion> getHabitaciones() {
        return habitaciones;
    }
    
    public List<Habitacion> getHabitacionesDisponibles() {
        List<Habitacion> disponibles = new ArrayList<>();
        for (Habitacion h : habitaciones) {
            if (!h.isOcupada()) {
                disponibles.add(h);
            }
        }
        return disponibles;
    }
    
    public List<Reserva> getReservas() {
        return reservas;
    }
}
