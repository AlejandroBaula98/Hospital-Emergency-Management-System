package est_datos_proyectoav1_emergencias;

import javax.swing.JOptionPane;

public class Farmacia {

    private Pilareceta pila;

    private String[] medicamentosEntregados;
    private int[] cantidadesEntregadas;
    private int totalMedicamentos;

    public Farmacia() {
        pila = new Pilareceta();
        medicamentosEntregados = new String[100];
        cantidadesEntregadas = new int[100];
        totalMedicamentos = 0;
    }

    public Pilareceta getPila() {
        return pila;
    }

    public String[] getMedicamentosEntregados() {
        return medicamentosEntregados;
    }

    public int[] getCantidadesEntregadas() {
        return cantidadesEntregadas;
    }

    public int getTotalMedicamentos() {
        return totalMedicamentos;
    }

    public void cargarMedicamentoEntregado(String medicamento, int cantidad) {
        if (totalMedicamentos < medicamentosEntregados.length) {
            medicamentosEntregados[totalMedicamentos] = medicamento;
            cantidadesEntregadas[totalMedicamentos] = cantidad;
            totalMedicamentos++;
        }
    }

    public void registrarReceta(GestorPaciente gestor, HistorialPaciente historial) {

        String lista = obtenerPacientesRegistrados(gestor, historial);
        JOptionPane.showMessageDialog(null, lista);

        String id = JOptionPane.showInputDialog("Digite el ID del paciente:");
        String nombre = JOptionPane.showInputDialog("Digite el nombre del paciente:");

        if (id == null || nombre == null) {
            return;
        }

        if (id.trim().isEmpty() || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "ID o nombre inválido");
            return;
        }

        if (!existePaciente(id.trim(), nombre.trim(), gestor, historial)) {
            JOptionPane.showMessageDialog(null, "Paciente no encontrado");
            return;
        }

        String desc = JOptionPane.showInputDialog("Digite el medicamento:");

        if (desc == null || desc.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Medicamento inválido");
            return;
        }

        String cantidadTexto = JOptionPane.showInputDialog("Digite la cantidad de la receta:");

        if (cantidadTexto == null || cantidadTexto.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Cantidad inválida");
            return;
        }

        int cantidad;

        try {
            cantidad = Integer.parseInt(cantidadTexto.trim());

            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(null, "La cantidad debe ser mayor que 0");
                return;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "La cantidad debe ser numérica");
            return;
        }

        Receta r = new Receta(id.trim(), nombre.trim(), desc.trim(), cantidad);
        pila.apilar(r);

        JOptionPane.showMessageDialog(null, "Receta registrada correctamente");
    }

    public void entregarReceta() {

        Receta r = pila.desapilar();

        if (r != null) {
            registrarMedicamentoEntregado(r.getDescripcion(), r.getCantidad());
            JOptionPane.showMessageDialog(null, "Receta entregada:\n" + r);
        } else {
            JOptionPane.showMessageDialog(null, "No hay recetas pendientes");
        }
    }

    public void verRecetasPendientes() {
        JOptionPane.showMessageDialog(null, pila.toString());
    }

    public String obtenerPacientesRegistrados(GestorPaciente gestor, HistorialPaciente historial) {

        String res = "AVISO - Pacientes registrados:\n\n";

        res += listarDesdeNodo(gestor.getColaAlta().getInicio());
        res += listarDesdeNodo(gestor.getColaMedia().getInicio());
        res += listarDesdeNodo(gestor.getColaBaja().getInicio());
        res += listarDesdeNodo(gestor.getListaAtencion().getInicio());
        res += listarDesdeNodo(historial.getInicio());

        return res;
    }

    private String listarDesdeNodo(Npaciente nodo) {

        String s = "";

        while (nodo != null) {
            Paciente p = nodo.getElemento();
            s += "Nombre: " + p.getNombre() + " | ID: " + p.getId() + "\n";
            nodo = nodo.getSiguiente();
        }

        return s;
    }

    public boolean existePaciente(String id, String nombre, GestorPaciente gestor, HistorialPaciente historial) {

        return buscarEnLista(id, nombre, gestor.getColaAlta().getInicio())
                || buscarEnLista(id, nombre, gestor.getColaMedia().getInicio())
                || buscarEnLista(id, nombre, gestor.getColaBaja().getInicio())
                || buscarEnLista(id, nombre, gestor.getListaAtencion().getInicio())
                || buscarEnLista(id, nombre, historial.getInicio());
    }

    private boolean buscarEnLista(String id, String nombre, Npaciente nodo) {

        while (nodo != null) {
            Paciente p = nodo.getElemento();

            if (p.getId().equalsIgnoreCase(id) && p.getNombre().equalsIgnoreCase(nombre)) {
                return true;
            }

            nodo = nodo.getSiguiente();
        }

        return false;
    }

    private void registrarMedicamentoEntregado(String medicamento, int cantidad) {

        medicamento = medicamento.trim();

        for (int i = 0; i < totalMedicamentos; i++) {
            if (medicamentosEntregados[i].equalsIgnoreCase(medicamento)) {
                cantidadesEntregadas[i] += cantidad;
                return;
            }
        }

        if (totalMedicamentos < medicamentosEntregados.length) {
            medicamentosEntregados[totalMedicamentos] = medicamento;
            cantidadesEntregadas[totalMedicamentos] = cantidad;
            totalMedicamentos++;
        } else {
            JOptionPane.showMessageDialog(null, "No se pueden registrar más medicamentos entregados");
        }
    }

    public String obtenerMedicamentoMasEntregado() {

        if (totalMedicamentos == 0) {
            return "No hay medicamentos entregados";
        }

        int posMayor = 0;

        for (int i = 1; i < totalMedicamentos; i++) {
            if (cantidadesEntregadas[i] > cantidadesEntregadas[posMayor]) {
                posMayor = i;
            }
        }

        return medicamentosEntregados[posMayor] + " | Cantidad: " + cantidadesEntregadas[posMayor];
    }
}