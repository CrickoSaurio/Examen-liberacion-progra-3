/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio;

/**
 *
 * @author Cristhian
 */
public class Departamento {
    private int idDepto;
    private String nombre;
    private LD_CircularE equipos;

    public Departamento(int idDepto, String nombre, LD_CircularE equipos) {
        this.idDepto = idDepto;
        this.nombre = nombre;
        this.equipos = equipos;
    }

    public int getIdDepto() {
        return idDepto;
    }

    public void setIdDepto(int idDepto) {
        this.idDepto = idDepto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LD_CircularE getEquipos() {
        return equipos;
    }

    public void setEquipos(LD_CircularE equipos) {
        this.equipos = equipos;
    }
    
    public void mostrar(){
        System.out.println("DEPTO: "+nombre);
        System.out.println("EQUIPOS: ");
        equipos.mostrar();
    }
    
}
