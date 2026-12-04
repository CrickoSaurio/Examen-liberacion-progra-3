/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio;

/**
 *
 * @author Cristhian
 */
public class LS_NormalP {
    private NodoP p;
    
    public boolean esVacia(){
        return p == null;
    }
    
    public int nroElem(){
        if(esVacia()){
            return 0;
        }
        
        NodoP r = p;
        int c = 0;
        while(r!= null){
            c++;
            r = r.getSig();
        }
        return  c;
    }
    
    public void adiFinal(String fechaPartido, int idEquipoLocal, int idEquipoVisitante){
        if(esVacia()){
            p = new NodoP(fechaPartido, idEquipoLocal, idEquipoVisitante);
        }else{
            NodoP nuevo = new NodoP(fechaPartido, idEquipoLocal, idEquipoVisitante);
            NodoP r = p;
            while(r.getSig() != null){
                r = r.getSig();
            }
            r.setSig(nuevo);
        }
    }
    
    public void adiFinal(NodoP nuevo){
        if(esVacia()){
            p = nuevo;
        }else{
            NodoP r = p;
            while(r.getSig() != null){
                r = r.getSig();
            }
            r.setSig(nuevo);
        }
    }
    
    public void adiPrincipio(String fechaPartido, int idEquipoLocal, int idEquipoVisitante){
        NodoP nuevo = new NodoP(fechaPartido, idEquipoLocal, idEquipoVisitante);
        nuevo.setSig(p);
        p = nuevo;
    }
    
    public void mostrar(){
        NodoP r = p;
        
        while(r != null){
            
            r = r.getSig();
        }
    }
}
