/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package est_datos_proyectoav1_emergencias;

/**
 *
 * @author Alejandro
 */
import javax.swing.JOptionPane;

public class ListaAtencion {

    private Npaciente inicio;

    public ListaAtencion() {
        this.inicio = null;
    }

    public boolean esVacia() {
        return inicio == null;
    }

    public void agregarPaciente(Paciente p) {
        Npaciente nuevo = new Npaciente();
        nuevo.setElemento(p);

        if (esVacia()) {
            inicio = nuevo;
        } else {
            Npaciente aux = inicio;

            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }

            aux.setSiguiente(nuevo);
        }
    }

    public Paciente finalizarAtencion() {
        if (!esVacia()) {
            Paciente p = inicio.getElemento();
            inicio = inicio.getSiguiente();
            return p;
        } else {
            JOptionPane.showMessageDialog(null, "No hay pacientes en atención");
            return null;
        }
    }

    public void mostrarPacientesEnAtencion() {
        if (!esVacia()) {
            String s = "";
            Npaciente aux = inicio;

            while (aux != null) {
                s += aux.getElemento().toString() + "\n";
                aux = aux.getSiguiente();
            }

            JOptionPane.showMessageDialog(null, "Pacientes en atención:\n" + s);
        } else {
            JOptionPane.showMessageDialog(null, "No hay pacientes en atención");
        }
    }

    public Npaciente getInicio() {
        return inicio;
    }
}