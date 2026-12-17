/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package est_datos_proyectoav1_emergencias;

public class Pilareceta {

    private Nreceta top;

    public Pilareceta() {
        this.top = null;
    }

    public boolean esVacia() {
        return top == null;
    }

    public void apilar(Receta r) {
        Nreceta nuevo = new Nreceta(r);

        if (esVacia()) {
            top = nuevo;
        } else {
            nuevo.setSiguiente(top);
            top = nuevo;
        }
    }

    public Receta desapilar() {
        if (esVacia()) {
            return null;
        }
        Receta r = top.getElemento();
        top = top.getSiguiente();
        return r;
    }

    public Receta verTop() {
        if (esVacia()) {
            return null;
        }
        return top.getElemento();
    }

    public Nreceta getTop() {
        return top;
    }

    @Override
    public String toString() {

        if (esVacia()) {
            return "No hay recetas pendientes.";
        }

        String res = "";
        Nreceta aux = top;

        while (aux != null) {
            res += aux.getElemento().toString() + "\n";
            aux = aux.getSiguiente();
        }

        return res;
    }
}