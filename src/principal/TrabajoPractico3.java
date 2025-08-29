package principal;

public class TrabajoPractico3 {

    public static void main(String[] args) {
        
//--------------------------------------------------        
//        Estudiante alumno = new Estudiante();     
//        alumno.setNombre("Pedrito");
//        alumno.setApellido("Suarez");
//        alumno.setCurso("Programacion II");
//        alumno.setCalificacion(8);
//        int calificacion = alumno.getCalificacion();       
//        alumno.mostrarInfo();
//--------------------------------------------------
//        Mascota tadeo = new Mascota();
//        tadeo.setNombre("Tadeo");
//        tadeo.setEdad(9);
//        tadeo.setEspecie("Bichon");
//        tadeo.mostrarInfo();
//--------------------------------------------------
//        Libro aleph = new Libro();
//        aleph.setAutor("Jorge L. Borges");
//        aleph.setTitulo("El Aleph");
//        aleph.setAnioPublicacion(2027); //año incorrecto > que año actual
//        aleph.mostrarInfo();
//        aleph.setAnioPublicacion(1949); //correcto año
//        aleph.mostrarInfo();
//--------------------------------------------------
//        Gallina gall1 = new Gallina();
//        Gallina gall2 = new Gallina();
//        System.out.println("Gallina 1");
//        gall1.setIdGallina(01);
//        gall1.setEdad(14);
//        gall1.setHuevosPuestos(12);
//        gall1.mostrarEstado();
//        System.out.println("******************");
//        System.out.println("Envejecemos a la gallina 1");
//        gall1.envejecer(2);
//        gall1.mostrarEstado();
//        //Gallina 2
//        System.out.println("******************");
//        System.out.println("Gallina 2");
//        gall2.setIdGallina(02);
//        gall2.setEdad(10);
//        gall2.setHuevosPuestos(9);
//        gall2.mostrarEstado();
//        System.out.println("******************");
//        System.out.println("Gallina 2 pone mas huevos ahora: ");
//        gall2.ponerHuevos(5);
//        gall2.mostrarEstado();

          NaveEspacial nave = new NaveEspacial();
          nave.setNombre("Nabucodonosor");
          nave.setCombustible(50);
          nave.despegar();
          nave.avanzar(90);
          nave.recargarCombustible(20);
          nave.mostrarEstado();
    }
    
}
