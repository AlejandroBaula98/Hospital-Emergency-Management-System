package est_datos_proyectoav1_emergencias;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class PersistenciaDatos {

    private static String archivo = "sistema.txt";

    public static void guardarSistema(GestorPaciente gestor, HistorialPaciente historial, Farmacia farmacia) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {

            guardarPacientes(writer, "COLA_ALTA", gestor.getColaAlta().getInicio());
            guardarPacientes(writer, "COLA_MEDIA", gestor.getColaMedia().getInicio());
            guardarPacientes(writer, "COLA_BAJA", gestor.getColaBaja().getInicio());
            guardarPacientes(writer, "ATENCION", gestor.getListaAtencion().getInicio());
            guardarPacientes(writer, "HISTORIAL", historial.getInicio());

            guardarRecetas(writer, farmacia.getPila().getTop());
            guardarMedicamentosEntregados(writer, farmacia);

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al guardar archivo: " + e.getMessage());
        }
    }

    public static void cargarSistema(GestorPaciente gestor, HistorialPaciente historial,
            Farmacia farmacia, ArbolHistorialClinico arbolHistorial) {

        ArrayList<Receta> recetasTemp = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {

            String linea;

            while ((linea = reader.readLine()) != null) {

                String[] datos = linea.split("\\|");

                if (datos.length < 2) {
                    continue;
                }

                String tipo = datos[0];

                if (tipo.equals("COLA_ALTA")
                        || tipo.equals("COLA_MEDIA")
                        || tipo.equals("COLA_BAJA")
                        || tipo.equals("ATENCION")
                        || tipo.equals("HISTORIAL")) {

                    if (datos.length < 7) {
                        continue;
                    }

                    Paciente p = crearPaciente(datos);

                    if (tipo.equals("COLA_ALTA")) {

                        gestor.getColaAlta().encolarPaciente(p);

                    } else if (tipo.equals("COLA_MEDIA")) {

                        gestor.getColaMedia().encolarPaciente(p);

                    } else if (tipo.equals("COLA_BAJA")) {

                        gestor.getColaBaja().encolarPaciente(p);

                    } else if (tipo.equals("ATENCION")) {

                        gestor.getListaAtencion().agregarPaciente(p);

                    } else if (tipo.equals("HISTORIAL")) {

                        historial.agregar(p);
                        arbolHistorial.insertar(p);
                    }

                } else if (tipo.equals("RECETA")) {

                    if (datos.length < 5) {
                        continue;
                    }

                    try {
                        Receta r = new Receta(
                                datos[1],
                                datos[2],
                                datos[3],
                                Integer.parseInt(datos[4])
                        );
                        recetasTemp.add(r);
                    } catch (NumberFormatException e) {
                    }

                } else if (tipo.equals("MEDICAMENTO")) {

                    if (datos.length < 3) {
                        continue;
                    }

                    try {
                        String nombreMedicamento = datos[1];
                        int cantidad = Integer.parseInt(datos[2]);
                        farmacia.cargarMedicamentoEntregado(nombreMedicamento, cantidad);
                    } catch (NumberFormatException e) {
                
                    }
                }
            }

            for (int i = recetasTemp.size() - 1; i >= 0; i--) {
                farmacia.getPila().apilar(recetasTemp.get(i));
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "No se pudo cargar el archivo");
        }
    }

    private static void guardarPacientes(BufferedWriter writer, String tipo, Npaciente nodo) throws IOException {

        Npaciente aux = nodo;

        while (aux != null) {
            Paciente p = aux.getElemento();

            writer.write(tipo + "|"
                    + p.getId() + "|"
                    + p.getNombre() + "|"
                    + p.getEdad() + "|"
                    + p.getMotivo() + "|"
                    + p.getUrgencia() + "|"
                    + p.getHoraLlegada());
            writer.newLine();

            aux = aux.getSiguiente();
        }
    }

    private static void guardarRecetas(BufferedWriter writer, Nreceta nodo) throws IOException {

        Nreceta aux = nodo;

        while (aux != null) {
            Receta r = aux.getElemento();

            writer.write("RECETA|"
                    + r.getIdPaciente() + "|"
                    + r.getNombrePaciente() + "|"
                    + r.getDescripcion() + "|"
                    + r.getCantidad());
            writer.newLine();

            aux = aux.getSiguiente();
        }
    }

    private static void guardarMedicamentosEntregados(BufferedWriter writer, Farmacia farmacia) throws IOException {

        String[] medicamentos = farmacia.getMedicamentosEntregados();
        int[] cantidades = farmacia.getCantidadesEntregadas();
        int total = farmacia.getTotalMedicamentos();

        for (int i = 0; i < total; i++) {
            writer.write("MEDICAMENTO|"
                    + medicamentos[i] + "|"
                    + cantidades[i]);
            writer.newLine();
        }
    }

    private static Paciente crearPaciente(String[] datos) {
        return new Paciente(
                datos[2],
                datos[1],
                Integer.parseInt(datos[3]),
                datos[4],
                datos[5],
                datos[6]
        );
    }
}