
package est_datos_proyectoav1_emergencias;

import javax.swing.JOptionPane;

public class ArbolHistorialClinico {

    private NodoArbolPaciente raiz;

    public ArbolHistorialClinico() {
        raiz = null;
    }

    public void insertar(Paciente paciente) {
        raiz = insertar(paciente, raiz);
    }

    private NodoArbolPaciente insertar(Paciente paciente, NodoArbolPaciente r) {

        if (r == null) {
            return new NodoArbolPaciente(paciente);
        }

        if (paciente.getId().compareToIgnoreCase(r.getPaciente().getId()) <= 0) {
            r.setIzq(insertar(paciente, r.getIzq()));
        } else {
            r.setDer(insertar(paciente, r.getDer()));
        }

        return r;
    }

    public Paciente buscarPorId(String id) {
        return buscarPorId(id, raiz);
    }

    private Paciente buscarPorId(String id, NodoArbolPaciente r) {

        if (r == null) {
            return null;
        }

        if (id.equalsIgnoreCase(r.getPaciente().getId())) {
            return r.getPaciente();
        }

        if (id.compareToIgnoreCase(r.getPaciente().getId()) < 0) {
            return buscarPorId(id, r.getIzq());
        } else {
            return buscarPorId(id, r.getDer());
        }
    }

    public void mostrarEnOrden() {

        if (raiz == null) {
            JOptionPane.showMessageDialog(null, "No hay pacientes en el árbol clínico");
            return;
        }

        String resultado = inOrden(raiz);

        JOptionPane.showMessageDialog(null,
                "Historial clínico en orden por ID:\n\n" + resultado);
    }

    private String inOrden(NodoArbolPaciente r) {

        if (r == null) {
            return "";
        }

        String texto = "";
        texto += inOrden(r.getIzq());
        texto += r.getPaciente().toString() + "\n";
        texto += inOrden(r.getDer());

        return texto;
    }

    public void buscarYMostrarPaciente() {

        if (raiz == null) {
            JOptionPane.showMessageDialog(null, "No hay pacientes en el árbol clínico");
            return;
        }

        String listaPacientes = obtenerPacientesIdNombre(raiz);

        JOptionPane.showMessageDialog(null,
                "Pacientes registrados en el árbol clínico:\n\n" + listaPacientes);

        String id = JOptionPane.showInputDialog("Digite el ID del paciente a buscar:");

        if (id == null || id.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "ID inválido");
            return;
        }

        Paciente encontrado = buscarPorId(id.trim());

        if (encontrado != null) {
            JOptionPane.showMessageDialog(null,
                    "Paciente encontrado en el árbol clínico:\n\n" + encontrado);
        } else {
            JOptionPane.showMessageDialog(null,
                    "Paciente no encontrado en el árbol clínico");
        }
    }

    private String obtenerPacientesIdNombre(NodoArbolPaciente r) {

        if (r == null) {
            return "";
        }

        String texto = "";
        texto += obtenerPacientesIdNombre(r.getIzq());
        texto += "ID: " + r.getPaciente().getId()
                + " | Nombre: " + r.getPaciente().getNombre() + "\n";
        texto += obtenerPacientesIdNombre(r.getDer());

        return texto;
    }

    public NodoArbolPaciente getRaiz() {
        return raiz;
    }
}