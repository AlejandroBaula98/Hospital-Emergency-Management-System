/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package est_datos_proyectoav1_emergencias;

public class Nreceta {

    private Receta elemento;
    private Nreceta siguiente;

    public Nreceta(Receta elemento) {
        this.elemento = elemento;
        this.siguiente = null;
    }

    public Receta getElemento() {
        return elemento;
    }

    public void setElemento(Receta elemento) {
        this.elemento = elemento;
    }

    public Nreceta getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nreceta siguiente) {
        this.siguiente = siguiente;
    }
}