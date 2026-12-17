/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package est_datos_proyectoav1_emergencias;

public class Npaciente {

    private Paciente elemento;
    private Npaciente siguiente;

    public Npaciente() {
        this.siguiente = null;
    }

    public Paciente getElemento() {
        return elemento;
    }

    public void setElemento(Paciente elemento) {
        this.elemento = elemento;
    }

    public Npaciente getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Npaciente siguiente) {
        this.siguiente = siguiente;
    }

}