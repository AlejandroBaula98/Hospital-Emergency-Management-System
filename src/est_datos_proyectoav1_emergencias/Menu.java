package est_datos_proyectoav1_emergencias;

import javax.swing.JOptionPane;

public class Menu {

    private GestorPaciente gestor;
    private HistorialPaciente historial;
    private Farmacia farmacia;
    private ReportesGenerales reportes;
    private ArbolHistorialClinico arbolHistorial;

    public Menu(GestorPaciente gestor, HistorialPaciente historial, Farmacia farmacia,
            ReportesGenerales reportes, ArbolHistorialClinico arbolHistorial) {
        this.gestor = gestor;
        this.historial = historial;
        this.farmacia = farmacia;
        this.reportes = reportes;
        this.arbolHistorial = arbolHistorial;
    }

    public void iniciarMenu() {

        int opcion = 0;

        while (opcion != 12) {

            String input = JOptionPane.showInputDialog(
                    "Sistema de Emergencias Médicas\n\n"
                    + "1. Registrar paciente\n"
                    + "2. Consultar pacientes en espera\n"
                    + "3. Atender paciente\n"
                    + "4. Finalizar atención\n"
                    + "5. Ver pacientes en atención\n"
                    + "6. Ver historial\n"
                    + "7. Registrar receta (Farmacia)\n"
                    + "8. Entregar receta (Farmacia)\n"
                    + "9. Ver recetas pendientes\n"
                    + "10. Historial clínico (ABB)\n"
                    + "11. Reportes generales\n"
                    + "12. Salir\n\n"
                    + "Opción:"
            );

            if (input == null || input.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Opción inválida");
                continue;
            }

            try {
                opcion = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Opción inválida");
                continue;
            }

            if (opcion == 1) {

                gestor.registrarPaciente();

            } else if (opcion == 2) {

                gestor.mostrarColas();

            } else if (opcion == 3) {

                gestor.atenderSiguiente();

            } else if (opcion == 4) {

                gestor.finalizarAtencion();

            } else if (opcion == 5) {

                gestor.mostrarListaAtencion();

            } else if (opcion == 6) {

                historial.mostrarHistorial();

            } else if (opcion == 7) {

                farmacia.registrarReceta(gestor, historial);

            } else if (opcion == 8) {

                farmacia.entregarReceta();

            } else if (opcion == 9) {

                farmacia.verRecetasPendientes();

            } else if (opcion == 10) {

                menuArbol();

            } else if (opcion == 11) {

                reportes.mostrarReportes();

            } else if (opcion == 12) {

                JOptionPane.showMessageDialog(null, "Saliendo del sistema");

            } else {

                JOptionPane.showMessageDialog(null, "Opción inválida");
            }
        }
    }

    private void menuArbol() {

        String opcion = JOptionPane.showInputDialog(
                "Historial Clínico (ABB)\n\n"
                + "1. Mostrar pacientes en orden por ID\n"
                + "2. Buscar paciente por ID\n\n"
                + "Opción:"
        );

        if (opcion == null || opcion.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Opción inválida");
            return;
        }

        if (opcion.equals("1")) {
            arbolHistorial.mostrarEnOrden();

        } else if (opcion.equals("2")) {
            arbolHistorial.buscarYMostrarPaciente();

        } else {
            JOptionPane.showMessageDialog(null, "Opción inválida");
        }
    }
}