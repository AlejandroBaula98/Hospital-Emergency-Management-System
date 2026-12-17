package est_datos_proyectoav1_emergencias;

import java.time.LocalTime;
import javax.swing.JOptionPane;

public class ReportesGenerales {

    private GestorPaciente gestor;
    private HistorialPaciente historial;
    private Farmacia farmacia;

    public ReportesGenerales(GestorPaciente gestor, HistorialPaciente historial, Farmacia farmacia) {
        this.gestor = gestor;
        this.historial = historial;
        this.farmacia = farmacia;
    }

    public void mostrarReportes() {

        int totalAtendidos = contarHistorial();
        int cantidadAlta = contarCola(gestor.getColaAlta().getInicio());
        int cantidadMedia = contarCola(gestor.getColaMedia().getInicio());
        int cantidadBaja = contarCola(gestor.getColaBaja().getInicio());
        int totalPendientes = cantidadAlta + cantidadMedia + cantidadBaja;

        String pacienteMayorEspera = obtenerPacienteMayorEspera();
        String medicamentoMasEntregado = farmacia.obtenerMedicamentoMasEntregado();

        String mensaje = "Reportes Generales\n\n"
                + "Pacientes atendidos: " + totalAtendidos + "\n"
                + "Pacientes pendientes: " + totalPendientes + "\n\n"
                + "Pacientes pendientes por urgencia:\n"
                + "- Alta: " + cantidadAlta + "\n"
                + "- Media: " + cantidadMedia + "\n"
                + "- Baja: " + cantidadBaja + "\n\n"
                + "Pacientes atendidos por urgencia:\n"
                + obtenerAtendidosPorUrgencia() + "\n\n"
                + "Paciente con mayor tiempo de espera:\n"
                + pacienteMayorEspera + "\n\n"
                + "Medicamento más entregado:\n"
                + medicamentoMasEntregado;

        JOptionPane.showMessageDialog(null, mensaje);
    }

    private int contarHistorial() {
        int contador = 0;
        Npaciente aux = historial.getInicio();

        while (aux != null) {
            contador++;
            aux = aux.getSiguiente();
        }

        return contador;
    }

    private int contarCola(Npaciente nodo) {
        int contador = 0;

        while (nodo != null) {
            contador++;
            nodo = nodo.getSiguiente();
        }

        return contador;
    }

    private String obtenerAtendidosPorUrgencia() {

        int alta = 0;
        int media = 0;
        int baja = 0;

        Npaciente aux = historial.getInicio();

        while (aux != null) {
            Paciente p = aux.getElemento();

            if (p.getUrgencia().equalsIgnoreCase("Alta")) {
                alta++;
            } else if (p.getUrgencia().equalsIgnoreCase("Media")) {
                media++;
            } else if (p.getUrgencia().equalsIgnoreCase("Baja")) {
                baja++;
            }

            aux = aux.getSiguiente();
        }

        return "- Alta: " + alta + "\n"
             + "- Media: " + media + "\n"
             + "- Baja: " + baja;
    }

    private String obtenerPacienteMayorEspera() {

        ResultadoEspera r1 = buscarMayorEsperaEnLista(gestor.getColaAlta().getInicio());
        ResultadoEspera r2 = buscarMayorEsperaEnLista(gestor.getColaMedia().getInicio());
        ResultadoEspera r3 = buscarMayorEsperaEnLista(gestor.getColaBaja().getInicio());

        ResultadoEspera mayor = r1;

        if (r2.minutos > mayor.minutos) {
            mayor = r2;
        }

        if (r3.minutos > mayor.minutos) {
            mayor = r3;
        }

        if (mayor.paciente == null) {
            return "No hay pacientes en espera";
        }

        return "Nombre: " + mayor.paciente.getNombre()
                + " | ID: " + mayor.paciente.getId()
                + " | Tiempo de espera: " + mayor.minutos + " minutos";
    }

    private ResultadoEspera buscarMayorEsperaEnLista(Npaciente nodo) {

        Paciente pacienteMayor = null;
        long mayorMinutos = -1;

        while (nodo != null) {
            Paciente p = nodo.getElemento();
            String horaTexto = p.getHoraLlegada();

            if (horaTexto != null && !horaTexto.trim().isEmpty()) {
                try {
                    LocalTime horaLlegada = LocalTime.parse(horaTexto.trim());
                    LocalTime ahora = LocalTime.now().withNano(0);

                    long segundosLlegada = horaLlegada.toSecondOfDay();
                    long segundosAhora = ahora.toSecondOfDay();
                    long diferenciaSegundos;

                    if (segundosAhora >= segundosLlegada) {
                        diferenciaSegundos = segundosAhora - segundosLlegada;
                    } else {
                        diferenciaSegundos = (24 * 60 * 60 - segundosLlegada) + segundosAhora;
                    }

                    long minutos = diferenciaSegundos / 60;

                    if (minutos > mayorMinutos) {
                        mayorMinutos = minutos;
                        pacienteMayor = p;
                    }

                } catch (RuntimeException e) {
                    JOptionPane.showMessageDialog(null,
                            "Se encontró una hora inválida en un paciente y no se tomó en cuenta en el reporte.");
                }
            }

            nodo = nodo.getSiguiente();
        }

        return new ResultadoEspera(pacienteMayor, mayorMinutos);
    }

    private class ResultadoEspera {
        Paciente paciente;
        long minutos;

        public ResultadoEspera(Paciente paciente, long minutos) {
            this.paciente = paciente;
            this.minutos = minutos;
        }
    }
}