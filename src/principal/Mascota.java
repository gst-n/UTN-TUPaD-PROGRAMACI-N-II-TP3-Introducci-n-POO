/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author gast-n
 */
public class Mascota {
    private String nombre;
    private int edad;
    private String especie;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }
    
    public void cumplirAnios(int anios){
        this.edad += anios;
    }
    
    public void mostrarInfo() {
        System.out.println("La ficha de la mascota es : " + nombre + " " + "\n Especie: " + especie + " Y su edad es: "+edad);
    }
}
