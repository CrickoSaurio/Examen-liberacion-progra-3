/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio;

/**
 *
 * @author Cristhian
 */
public class CCircularD extends VectorD {

    private int ini, fin;

    public CCircularD() {
        ini = fin = 0;
        v = new Departamento[MAX];
    }

    public int nroElem() {
        return (fin - ini + MAX) % MAX;
    }

    public boolean esVacia() {
        return nroElem() == 0;
    }

    public boolean esLlena() {
        return nroElem() == MAX - 1;
    }

    public void adi(Departamento r) {
        if (esLlena()) {
            System.out.println("La cola está llena");
        } else {
            fin = (fin + 1) % MAX;
            v[fin] = r;
        }
    }

    public Departamento eli() {
        Departamento elem = null;
        if (esVacia()) {
            System.out.println("La cola está vacía");
        } else {
            ini = (ini + 1) % MAX;
            elem = v[ini];
        }
        return elem;
    }

    public void vaciar(CCircularD otro) {
        while (!otro.esVacia()) {
            adi(otro.eli());
        }
    }

    public void mostrar() {
        CCircularD aux = new CCircularD();
        while (!esVacia()) {
            Departamento elem = eli();
            elem.mostrar();
            aux.adi(elem);
        }
        vaciar(aux);
    }
}
