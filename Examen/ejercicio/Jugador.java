/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio;

/**
 *
 * @author Cristhian
 */
public class Jugador {
    private String nombre, fechaNacimeinto;
    private int dorsal;

    public Jugador(String nombre, String fechaNacimeinto, int dorsal) {
        this.nombre = nombre;
        this.fechaNacimeinto = fechaNacimeinto;
        this.dorsal = dorsal;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFechaNacimeinto() {
        return fechaNacimeinto;
    }

    public void setFechaNacimeinto(String fechaNacimeinto) {
        this.fechaNacimeinto = fechaNacimeinto;
    }

    public int getDorsal() {
        return dorsal;
    }

    public void setDorsal(int dorsal) {
        this.dorsal = dorsal;
    }
    
    public void mostrar(){
        System.out.println("\t\t JUGADOR: "+nombre+ " N: "+dorsal);
    }
}
