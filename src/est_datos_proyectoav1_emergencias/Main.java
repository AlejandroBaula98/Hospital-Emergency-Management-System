/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package est_datos_proyectoav1_emergencias;

/**
 *
 * @author Alejandro
 */
public class Main {

    public static void main(String[] args) {

        HistorialPaciente historial = new HistorialPaciente();
        ArbolHistorialClinico arbolHistorial = new ArbolHistorialClinico();
        GestorPaciente gestor = new GestorPaciente(historial, arbolHistorial);
        Farmacia farmacia = new Farmacia();
        ReportesGenerales reportes = new ReportesGenerales(gestor, historial, farmacia);
        PersistenciaDatos.cargarSistema(gestor, historial, farmacia, arbolHistorial);
        Menu menu = new Menu(gestor, historial, farmacia, reportes, arbolHistorial);
        menu.iniciarMenu();
        PersistenciaDatos.guardarSistema(gestor, historial, farmacia);
    }
}