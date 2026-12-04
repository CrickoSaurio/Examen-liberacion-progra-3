/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio;

/**
 *
 * @author Cristhian
 */
public class LD_CircularE {

    private NodoE P;

    public LD_CircularE() {
        P = null;
    }

    public boolean esVacia() {
        return P == null;
    }

    public int nroNodos() {
        int c = 0;
        if (!esVacia()) {
            NodoE R = P;
            c = 1; // Se cuenta el primer nodo (P)
            while (R.getSig() != P) {
                c++;
                R = R.getSig();
            }
        }
        return c;
    }

    public void adiPrimero(Equipo e) {
        NodoE nuevo = new NodoE();
        nuevo.setEquipo(e);
        if (esVacia()) {
            P = nuevo;
            P.setSig(P);
            P.setAnt(P);
        } else {
            NodoE R = P.getAnt();
            nuevo.setSig(P);
            P.setAnt(nuevo);
            P = nuevo;
            P.setAnt(R);
            R.setSig(P);
        }
    }

    public void adiFinal(Equipo e) {
        NodoE nuevo = new NodoE();
        nuevo.setEquipo(e);
        if (esVacia()) {
            P = nuevo;
            P.setSig(P);
            P.setAnt(P);
        } else {
            NodoE R = P.getAnt();
            R.setSig(nuevo);
            nuevo.setAnt(R);
            nuevo.setSig(P);
            P.setAnt(nuevo);
        }
    }

    public void mostrar() {
        if (!esVacia()) {
            NodoE R = P;
            while (R.getSig() != P) {
                R.getEquipo().mostrar();
                R = R.getSig();
            }
            R.getEquipo().mostrar();
        }
    }
}
