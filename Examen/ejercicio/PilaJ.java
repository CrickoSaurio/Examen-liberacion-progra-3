/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio;

/**
 *
 * @author Cristhian
 */
public class PilaJ extends VectorJ{
    private int top;
    public PilaJ() {
        v = new Jugador[MAX];
        top = -1;
    }

    public boolean esVacia() {
        return top == -1;
    }

    public boolean esLlena() {
        return top == MAX - 1;
    }

    public void adi(Jugador u) {
        if (esLlena()) {
            System.out.println("La pila está llena");
        } else {
            top++;
            v[top] = u;
        }
    }

    public Jugador eli() {
        Jugador u = null;
        if (esVacia()) {
            System.out.println("La pila está vacía");
        } else {
            u = v[top];
            top--;
        }
        return u;
    }

    public void vaciar(PilaJ otra) {
        while (!otra.esVacia()) {
            this.adi(otra.eli());
        }
    }

    public void mostrar() {
        PilaJ aux = new PilaJ();
        while (!this.esVacia()) {
            Jugador u = this.eli();
            u.mostrar();
            aux.adi(u);
        }
        this.vaciar(aux);
    }
}
