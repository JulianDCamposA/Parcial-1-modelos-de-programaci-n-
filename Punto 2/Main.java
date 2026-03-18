import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        User usuario1 = new User("Juan", null);
        User usuario2 = new User("Ana", null);

        
        for (int i = 1; i <= 3; i++) {

            System.out.println("\n Cambio de recomendacion " + i + " ");

            
            System.out.println("\nConfiguracion para " + usuario1.getNombre());
            usuario1.setEstrategia(seleccionarEstrategia(sc));

            
            System.out.println("\nConfiguracion para " + usuario2.getNombre());
            usuario2.setEstrategia(seleccionarEstrategia(sc));

            
            System.out.println("\n RECOMENDACIONES ");
            usuario1.generarRecomendacion();
            usuario2.generarRecomendacion();
        }

        sc.close();
    }

    
    public static EstrategiaRecomendacion seleccionarEstrategia(Scanner sc) {

        System.out.println("Seleccione tipo de recomendacion:");
        System.out.println("1. Historial");
        System.out.println("2. Popularidad");
        System.out.println("3. Estado de animo");
        System.out.println("4. Tiempo disponible");

        int opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                return new RecomendacionHistorial();
            case 2:
                return new RecomendacionPopularidad();
            case 3:
                return new RecomendacionEstadoAnimo();
            case 4:
                return new RecomendacionTiempo();
            default:
                System.out.println("Opción invalida, se asigna historial por defecto.");
                return new RecomendacionHistorial();
        }
    }
}