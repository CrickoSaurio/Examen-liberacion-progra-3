/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio;

/**
 *
 * @author Cristhian
 */
public class Equipo {
    private int idEquipo;
    private String nombre, directorTecnico;
    private PilaJ jugadores;

    public Equipo(int idEquipo, String nombre, String directorTecnico, PilaJ jugadores) {
        this.idEquipo = idEquipo;
        this.nombre = nombre;
        this.directorTecnico = directorTecnico;
        this.jugadores = jugadores;
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDirectorTecnico() {
        return directorTecnico;
    }

    public void setDirectorTecnico(String directorTecnico) {
        this.directorTecnico = directorTecnico;
    }

    public PilaJ getJugadores() {
        return jugadores;
    }

    public void setJugadores(PilaJ jugadores) {
        this.jugadores = jugadores;
    }
    
    public void mostrar(){
        System.out.println("\tEQUIPO: "+nombre+ " DT: "+directorTecnico);
        System.out.println("\tJUGADORES: ");
        jugadores.mostrar();
    }
}
