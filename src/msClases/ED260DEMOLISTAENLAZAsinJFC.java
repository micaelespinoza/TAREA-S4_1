package msClases;
import java.time.LocalDate;

public class ED260DEMOLISTAENLAZAsinJFC {
    public static void main(String[] args) {
        LESCircular lista = new LESCircular();
        
        lista.insertaFinal(new Persona("Javier", LocalDate.of(1969, 5, 24)));
        lista.insertaFinal(new Persona("Hugo", LocalDate.of(1969, 1, 1)));
        lista.insertaFinal(new Persona("Paco", LocalDate.of(1969, 2, 2)));
        lista.insertaFinal(new Persona("Luis", LocalDate.of(1969, 3, 3)));
        
        System.out.println("--- Lista Original ---");
        System.out.println(lista);

        System.out.println("\n--- Eliminando al Inicio (Javier) ---");
        lista.eliminaInicio();
        System.out.println(lista);

        System.out.println("\n--- Eliminando al Final (Luis) ---");
        lista.eliminaFinal();
        System.out.println(lista);

        System.out.println("\n--- Insertando a Maria en pos 1 ---");
        lista.insertaXposicion(new Persona("Maria", LocalDate.of(1222, 2, 22)), 1);
        System.out.println(lista);

        System.out.println("\n--- Eliminando por posición 1 (Maria) ---");
        lista.eliminaXposicion(1);
        System.out.println(lista);
    }
}