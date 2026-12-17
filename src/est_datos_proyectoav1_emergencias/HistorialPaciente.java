/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package est_datos_proyectoav1_emergencias;
import javax.swing.JOptionPane;

/**
 *
 * @author Alejandro
 */
public class HistorialPaciente {

    private Npaciente inicio;

    public HistorialPaciente() {
        this.inicio = null;
    }

    public boolean esVacia() {
        return inicio == null;
    }

    public void agregar(Paciente p) {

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

    public void mostrarHistorial() {

        if (!esVacia()) {

            String s = "";
            Npaciente aux = inicio;

            while (aux != null) {
                s += aux.getElemento().toString() + "\n";
                aux = aux.getSiguiente();
            }

            JOptionPane.showMessageDialog(null,
                    "Historial de pacientes:\n" + s);

        } else {

            JOptionPane.showMessageDialog(null,
                    "No hay pacientes en el historial");
        }
    }

    public Npaciente getInicio() {
        return inicio;
    }
}