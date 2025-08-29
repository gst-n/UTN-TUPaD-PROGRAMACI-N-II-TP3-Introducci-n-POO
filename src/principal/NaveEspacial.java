/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author gast-n
 */
public class NaveEspacial {
    private String nombre;
    private int combustible;
    private int distancia = 0;
    
    public void despegar(){
        if (combustible>0){
            System.out.println("*** La nave despegó ***");
        }
        else{
            System.out.println("Necesitas recargar combustible.");
        }
    }
    public void avanzar(int distancia){
        if (combustible > 0) {
            this.distancia += distancia;
            this.combustible -= distancia/2;
        } else {
            System.out.println("no hay suficiente combustible, necesitas recargar");
        }
        
    }
    public void recargarCombustible(int cantLitros){
        final int limiteTanqueCombustible = 100;
        if (cantLitros <= limiteTanqueCombustible){
            System.out.println("La nave regarga: "+ cantLitros+ " litros de combustible");
            this.combustible += cantLitros;
        }
        else{
            System.out.println("La carga supera el limite del tanque.");
        }
    }
    public void mostrarEstado(){
        System.out.println("*** ESTADO DE LA NAVE ***");
        System.out.println("La nave espacial: "+nombre+"\nlleva avanzados ya "+distancia + " kilometros\nQuedan restantes: "+combustible+" Litros de combustible");
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setCombustible(int combustible){
        this.combustible = combustible;
    }
    
}

