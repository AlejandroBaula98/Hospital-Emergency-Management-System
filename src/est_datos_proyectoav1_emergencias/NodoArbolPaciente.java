/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package est_datos_proyectoav1_emergencias;

/**
 *
 * @author Alejandro
 */
public class NodoArbolPaciente {

    private Paciente paciente;
    private NodoArbolPaciente izq;
    private NodoArbolPaciente der;

    public NodoArbolPaciente(Paciente paciente) {
        this.paciente = paciente;
        this.izq = null;
        this.der = null;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public NodoArbolPaciente getIzq() {
        return izq;
    }

    public void setIzq(NodoArbolPaciente izq) {
        this.izq = izq;
    }

    public NodoArbolPaciente getDer() {
        return der;
    }

    public void setDer(NodoArbolPaciente der) {
        this.der = der;
    }
}