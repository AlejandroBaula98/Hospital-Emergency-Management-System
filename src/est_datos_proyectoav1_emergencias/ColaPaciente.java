package est_datos_proyectoav1_emergencias;

import javax.swing.JOptionPane;
import java.time.LocalTime;

public class ColaPaciente {

    private Npaciente inicio;
    private Npaciente fin;

    public ColaPaciente() {
        this.inicio = null;
        this.fin = null;
    }

    public boolean esVacia() {
        return inicio == null;
    }

    public Paciente encolar() {

        Paciente p = new Paciente();

        String nombre = JOptionPane.showInputDialog(null,
                "Digite el nombre del paciente:");

        if (nombre == null || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nombre inválido");
            return null;
        }

        String id = JOptionPane.showInputDialog(null,
                "Digite el ID del paciente:");

        if (id == null || id.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "ID inválido");
            return null;
        }

        String edadTexto = JOptionPane.showInputDialog(null,
                "Digite la edad del paciente:");

        if (edadTexto == null || edadTexto.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Edad inválida");
            return null;
        }

        int edad;

        try {
            edad = Integer.parseInt(edadTexto.trim());

            if (edad < 0) {
                JOptionPane.showMessageDialog(null, "La edad no puede ser negativa");
                return null;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "La edad debe ser un número");
            return null;
        }

        String motivo = JOptionPane.showInputDialog(null,
                "Digite el motivo de la consulta:");

        if (motivo == null || motivo.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Motivo inválido");
            return null;
        }

        p.setNombre(nombre.trim());
        p.setId(id.trim());
        p.setEdad(edad);
        p.setMotivo(motivo.trim());
        p.setHoraLlegada(LocalTime.now().withNano(0).toString());

        return p;
    }

    public void encolarPaciente(Paciente p) {

        Npaciente nuevo = new Npaciente();
        nuevo.setElemento(p);

        if (esVacia()) {
            inicio = nuevo;
            fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            fin = nuevo;
        }
    }

    public Paciente desencolar() {

        if (!esVacia()) {

            Paciente p = inicio.getElemento();
            inicio = inicio.getSiguiente();

            if (inicio == null) {
                fin = null;
            }

            JOptionPane.showMessageDialog(null, "Paciente atendido");
            return p;

        } else {

            JOptionPane.showMessageDialog(null,
                    "No se puede desencolar, cola vacía");
            return null;
        }
    }

    public void mostrarElementos() {

        if (!esVacia()) {

            String s = "";
            Npaciente aux = inicio;

            while (aux != null) {
                s += aux.getElemento().toString() + "\n";
                aux = aux.getSiguiente();
            }

            JOptionPane.showMessageDialog(null,
                    "Pacientes en cola:\n" + s);

        } else {

            JOptionPane.showMessageDialog(null,
                    "No hay pacientes en la cola");
        }
    }

    public Npaciente getInicio() {
        return inicio;
    }
}