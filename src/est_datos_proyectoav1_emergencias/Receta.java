/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package est_datos_proyectoav1_emergencias;

/**
 *
 * @author Alejandro
 */
public class Receta {

    private String idPaciente;
    private String nombrePaciente;
    private String descripcion;
    private int cantidad;

    public Receta() {
    }

    public Receta(String idPaciente, String nombrePaciente, String descripcion, int cantidad) {
        this.idPaciente = idPaciente;
        this.nombrePaciente = nombrePaciente;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
    }

    public String getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(String idPaciente) {
        this.idPaciente = idPaciente;
    }

    public String getNombrePaciente() {
        return nombrePaciente;
    }

    public void setNombrePaciente(String nombrePaciente) {
        this.nombrePaciente = nombrePaciente;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "Paciente: " + nombrePaciente
                + " | ID: " + idPaciente
                + " | Medicamento: " + descripcion
                + " | Cantidad: " + cantidad;
    }
}