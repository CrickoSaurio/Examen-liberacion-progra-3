/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio;

/**
 *
 * @author Cristhian
 */
public class NodoF {
    private int dorsalJugador, idEquipo, minuto;
    private String colorTarjeta;
    private NodoF sig;
    
    public NodoF(int dorsalJugador, int idEquipo, int minuto, String colorTarjeta) {
        this.dorsalJugador = dorsalJugador;
        this.idEquipo = idEquipo;
        this.minuto = minuto;
        this.colorTarjeta = colorTarjeta;
        sig = null;
    }

    public int getDorsalJugador() {
        return dorsalJugador;
    }

    public void setDorsalJugador(int dorsalJugador) {
        this.dorsalJugador = dorsalJugador;
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    public int getMinuto() {
        return minuto;
    }

    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }

    public String getColorTarjeta() {
        return colorTarjeta;
    }

    public void setColorTarjeta(String colorTarjeta) {
        this.colorTarjeta = colorTarjeta;
    }

    public NodoF getSig() {
        return sig;
    }

    public void setSig(NodoF sig) {
        this.sig = sig;
    }
    
    public void mostrar(){
        System.out.println("\t FALTA: "+dorsalJugador+ " "+ minuto+"'  "+ colorTarjeta);
    }
}
