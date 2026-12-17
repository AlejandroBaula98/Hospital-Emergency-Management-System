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

public class GestorPaciente {

    private ColaPaciente colaAlta;
    private ColaPaciente colaMedia;
    private ColaPaciente colaBaja;

    private ListaAtencion listaAtencion;
    private HistorialPaciente historial;
    private ArbolHistorialClinico arbolHistorial;

    public GestorPaciente(HistorialPaciente historial, ArbolHistorialClinico arbolHistorial) {
        colaAlta = new ColaPaciente();
        colaMedia = new ColaPaciente();
        colaBaja = new ColaPaciente();
        listaAtencion = new ListaAtencion();
        this.historial = historial;
        this.arbolHistorial = arbolHistorial;
    }

    public void registrarPaciente() {

        String urg = JOptionPane.showInputDialog(null,
                "Digite el nivel de urgencia (Alta / Media / Baja):");

        if (urg == null || urg.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nivel de urgencia inválido");
            return;
        }

        urg = urg.toLowerCase().trim();

        if (urg.equals("alta")) {

            Paciente p = colaAlta.encolar();

            if (p == null) {
                return;
            }

            if (existeIdPaciente(p.getId())) {
                JOptionPane.showMessageDialog(null, "Ya existe un paciente registrado con ese ID");
                return;
            }

            p.setUrgencia("Alta");
            colaAlta.encolarPaciente(p);

            JOptionPane.showMessageDialog(null, "Paciente agregado a cola Alta");

        } else if (urg.equals("media")) {

            Paciente p = colaMedia.encolar();

            if (p == null) {
                return;
            }

            if (existeIdPaciente(p.getId())) {
                JOptionPane.showMessageDialog(null, "Ya existe un paciente registrado con ese ID");
                return;
            }

            p.setUrgencia("Media");
            colaMedia.encolarPaciente(p);

            JOptionPane.showMessageDialog(null, "Paciente agregado a cola Media");

        } else if (urg.equals("baja")) {

            Paciente p = colaBaja.encolar();

            if (p == null) {
                return;
            }

            if (existeIdPaciente(p.getId())) {
                JOptionPane.showMessageDialog(null, "Ya existe un paciente registrado con ese ID");
                return;
            }

            p.setUrgencia("Baja");
            colaBaja.encolarPaciente(p);

            JOptionPane.showMessageDialog(null, "Paciente agregado a cola Baja");

        } else {

            JOptionPane.showMessageDialog(null, "Nivel de urgencia inválido");
        }
    }

    public void mostrarColas() {

        JOptionPane.showMessageDialog(null, "Cola Alta");
        colaAlta.mostrarElementos();

        JOptionPane.showMessageDialog(null, "Cola Media");
        colaMedia.mostrarElementos();

        JOptionPane.showMessageDialog(null, "Cola Baja");
        colaBaja.mostrarElementos();
    }

    public void atenderSiguiente() {

        Paciente atendido = null;

        if (!colaAlta.esVacia()) {

            JOptionPane.showMessageDialog(null, "Pasando paciente de cola alta a atención médica");
            atendido = colaAlta.desencolar();

        } else if (!colaMedia.esVacia()) {

            JOptionPane.showMessageDialog(null, "Pasando paciente de cola media a atención médica");
            atendido = colaMedia.desencolar();

        } else if (!colaBaja.esVacia()) {

            JOptionPane.showMessageDialog(null, "Pasando paciente de cola baja a atención médica");
            atendido = colaBaja.desencolar();

        } else {

            JOptionPane.showMessageDialog(null, "No hay pacientes en las colas");
        }

        if (atendido != null) {
            listaAtencion.agregarPaciente(atendido);
            JOptionPane.showMessageDialog(null, "Paciente en atención médica");
        }
    }

    public void finalizarAtencion() {
        Paciente pacienteFinalizado = listaAtencion.finalizarAtencion();

        if (pacienteFinalizado != null) {
            historial.agregar(pacienteFinalizado);
            arbolHistorial.insertar(pacienteFinalizado);
            JOptionPane.showMessageDialog(null, "Paciente enviado al historial y al árbol clínico");
        }
    }

    public void mostrarListaAtencion() {
        listaAtencion.mostrarPacientesEnAtencion();
    }

    private boolean existeIdPaciente(String id) {
        return existeIdEnLista(id, colaAlta.getInicio())
                || existeIdEnLista(id, colaMedia.getInicio())
                || existeIdEnLista(id, colaBaja.getInicio())
                || existeIdEnLista(id, listaAtencion.getInicio())
                || existeIdEnLista(id, historial.getInicio());
    }

    private boolean existeIdEnLista(String id, Npaciente nodo) {

        while (nodo != null) {
            Paciente p = nodo.getElemento();

            if (p.getId() != null && p.getId().equalsIgnoreCase(id)) {
                return true;
            }

            nodo = nodo.getSiguiente();
        }

        return false;
    }

    public ColaPaciente getColaAlta() {
        return colaAlta;
    }

    public ColaPaciente getColaMedia() {
        return colaMedia;
    }

    public ColaPaciente getColaBaja() {
        return colaBaja;
    }

    public ListaAtencion getListaAtencion() {
        return listaAtencion;
    }
}