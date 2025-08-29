/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author gast-n
 */
public class Gallina {
    private int idGallina;
    private int edad;
    private int huevosPuestos;

    public int getIdGallina() {
        return idGallina;
    }

    public void setIdGallina(int idGallina) {
        this.idGallina = idGallina;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getHuevosPuestos() {
        return huevosPuestos;
    }

    public void setHuevosPuestos(int huevosPuestos) {
        this.huevosPuestos = huevosPuestos;
    }
    
    public void ponerHuevos(int huevos){
        this.huevosPuestos += huevos;
    }
    
    public void envejecer(int anios){
        this.edad += anios;
    }
    public void mostrarEstado(){
        System.out.println("El id de la gallina es : " + idGallina + "\n La edad es de : "+ edad + " años\n Puso en total : "+ huevosPuestos+ " huevos");
    }
    
}
