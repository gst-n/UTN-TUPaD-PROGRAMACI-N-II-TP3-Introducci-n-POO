/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author gast-n
 */
public class Libro {
    private String titulo;
    private String autor;
    private int anioPublicacion;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        if(anioPublicacion <= 0 | anioPublicacion>2025){
            System.out.println("El año ingresado es incorrecto");
        }
        else{
            this.anioPublicacion = anioPublicacion;
        }
    }
        public void mostrarInfo() {
        System.out.println("El nombre del libro es : " + titulo + " y pertenece a su Autor: "+ autor + " y su año de publicación es : "+anioPublicacion);
    }
    
}
