/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.io.Serializable;

/**
 *
 * @author leona
 */


public class Habitacion implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int numero;
    private String tipo;
    private boolean ocupada;
    
    public Habitacion(int numero, String tipo, boolean ocupada) {
        this.numero = numero;
        this.tipo = tipo;
        this.ocupada = ocupada;
    }
    
    // Getters y Setters
    public int getNumero() {
        return numero;
    }
    
    public void setNumero(int numero) {
        this.numero = numero;
    }
    
    public String getTipo() {
        return tipo;
    }
    
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    public boolean isOcupada() {
        return ocupada;
    }
    
    public void setOcupada(boolean ocupada) {
        this.ocupada = ocupada;
    }
    
    @Override
    public String toString() {
        return "Habitacion " + numero + " - " + tipo + " - " + (ocupada ? "Ocupada" : "Disponible");
    }
}
