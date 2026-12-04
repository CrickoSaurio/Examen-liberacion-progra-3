/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio;

/**
 *
 * @author Cristhian
 */
public class NodoG {
    private int dorsalJugador, dorsalAsistencia, idEquipo, minuto;
    private NodoG sig;

    public NodoG(int dorsalJugador, int dorsalAsistencia, int idEquipo, int minuto) {
        this.dorsalJugador = dorsalJugador;
        this.dorsalAsistencia = dorsalAsistencia;
        this.idEquipo = idEquipo;
        this.minuto = minuto;
        sig = null;
    }

    public int getDorsalJugador() {
        return dorsalJugador;
    }

    public void setDorsalJugador(int dorsalJugador) {
        this.dorsalJugador = dorsalJugador;
    }

    public int getDorsalAsistencia() {
        return dorsalAsistencia;
    }

    public void setDorsalAsistencia(int dorsalAsistencia) {
        this.dorsalAsistencia = dorsalAsistencia;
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

    public NodoG getSig() {
        return sig;
    }

    public void setSig(NodoG sig) {
        this.sig = sig;
    }

    public void mostrar(){
        System.out.println("\tGOL: "+dorsalJugador+" Asistencia: "+dorsalAsistencia+" "+ minuto+"'");
    }
}
