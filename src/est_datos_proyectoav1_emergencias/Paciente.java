/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package est_datos_proyectoav1_emergencias;

/**
 *
 * @author Alejandro
 */
public class Paciente {
    

    private String nombre;
    private String id;
    private int edad;
    private String motivo;
    private String urgencia;
    private String horaLlegada;

    public Paciente() {
    }

    public Paciente(String nombre, String id, int edad, String motivo, String urgencia, String horaLlegada) {
        this.nombre = nombre;
        this.id = id;
        this.edad = edad;
        this.motivo = motivo;
        this.urgencia = urgencia;
        this.horaLlegada = horaLlegada;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getUrgencia() {
        return urgencia;
    }

    public void setUrgencia(String urgencia) {
        this.urgencia = urgencia;
    }

    public String getHoraLlegada() {
        return horaLlegada;
    }

    public void setHoraLlegada(String horaLlegada) {
        this.horaLlegada = horaLlegada;
    }
@Override
public String toString() {
    return "Paciente: " + nombre
            + " | ID: " + id
            + " | Edad: " + edad
            + " | Motivo: " + motivo
            + " | Urgencia: " + urgencia
            + " | Hora llegada: " + horaLlegada;
}
}
