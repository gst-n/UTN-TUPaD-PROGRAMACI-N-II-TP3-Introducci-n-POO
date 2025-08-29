/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author gast-n
 */
public class Estudiante {
    private String nombre;
    private String apellido;
    private String curso;
    private int calificacion;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null){
            this.nombre = nombre;
        }
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        if(apellido != null){    
            this.apellido = apellido;
        }
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(int calificacion) {
        this.calificacion = calificacion;
    }
    public void mostrarInfo(){
        System.out.println("La ficha del alumno: "+nombre + " "+apellido +" es:\n Curso: "+curso+"\n Calificación: "+calificacion);
    }
    public void subirCalificaciones(int puntos){
        calificacion+=puntos;
    }
    public void bajarCalificaciones(int puntos){
        calificacion-=puntos;
    }
    
}
