/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio;

/**
 *
 * @author Cristhian
 */
public class NodoP {

    private String fechaPartido;
    private int idEquipoLocal, idEquipoVisitante;
    private NodoP sig;
    private NodoG goles;
    private NodoF faltas;

    public NodoP() {
        this.fechaPartido = null;
        this.idEquipoLocal = -1;
        this.idEquipoVisitante = -1;
        this.sig = null;
        goles = null;
        faltas = null;
    }

    public NodoP(String fechaPartido, int idEquipoLocal, int idEquipoVisitante) {
        this.fechaPartido = fechaPartido;
        this.idEquipoLocal = idEquipoLocal;
        this.idEquipoVisitante = idEquipoVisitante;
        this.sig = null;
        goles = null;
        faltas = null;
    }

    public String getFechaPartido() {
        return fechaPartido;
    }

    public void setFechaPartido(String fechaPartido) {
        this.fechaPartido = fechaPartido;
    }

    public int getIdEquipoLocal() {
        return idEquipoLocal;
    }

    public void setIdEquipoLocal(int idEquipoLocal) {
        this.idEquipoLocal = idEquipoLocal;
    }

    public int getIdEquipoVisitante() {
        return idEquipoVisitante;
    }

    public void setIdEquipoVisitante(int idEquipoVisitante) {
        this.idEquipoVisitante = idEquipoVisitante;
    }

    public NodoP getSig() {
        return sig;
    }

    public void setSig(NodoP sig) {
        this.sig = sig;
    }

    public NodoG getGoles() {
        return goles;
    }

    public void setGoles(NodoG goles) {
        this.goles = goles;
    }

    public NodoF getFaltas() {
        return faltas;
    }

    public void setFaltas(NodoF faltas) {
        this.faltas = faltas;
    }
    
    public void agregarFalta(int dorsal, int id, int minuto, String tarjeta){
        if(faltas == null){
            faltas = new NodoF(dorsal, idEquipoLocal, minuto, tarjeta);
        }else{
            NodoF nuevo = new NodoF(dorsal, idEquipoLocal, minuto, tarjeta);
            NodoF r = faltas;
            while(r.getSig()!= null){
                r = r.getSig();
            }
            r.setSig(nuevo);
        }
    }
    
    public void agregarGoles(int dorsal, int dorsalAsistencia, int id, int minuto){
        if(goles == null){
            goles = new NodoG(dorsal, dorsalAsistencia, id, minuto);
        }else{
            NodoG nuevo = new NodoG(dorsal, dorsalAsistencia, id, minuto);
            NodoG r = goles;
            while(r.getSig()!= null){
                r = r.getSig();
            }
            r.setSig(nuevo);
        }
    }
}
