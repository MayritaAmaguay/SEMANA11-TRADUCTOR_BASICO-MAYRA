import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TraductorBasico {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, String> diccionario = new HashMap<>();
        
        // Diccionario inicial
        diccionario.put("time", "tiempo");
        diccionario.put("person", "persona");
        diccionario.put("year", "año");
        diccionario.put("way", "camino");
        diccionario.put("day", "día");
        diccionario.put("thing", "cosa");
        diccionario.put("man", "hombre");
        diccionario.put("world", "mundo");
        diccionario.put("life", "vida");
        diccionario.put("hand", "mano");
        diccionario.put("part", "parte");
        diccionario.put("child", "niño");
        diccionario.put("eye", "ojo");
        diccionario.put("woman", "mujer");
        diccionario.put("place", "lugar");
        diccionario.put("work", "trabajo");
        diccionario.put("week", "semana");
        diccionario.put("case", "caso");
        diccionario.put("point", "punto");
        diccionario.put("government", "gobierno");
        diccionario.put("company", "empresa");

        int opcion;
        do {
            System.out.println("\n==================== MENÚ ====================");
            System.out.println("1. Traducir una frase");
            System.out.println("2. Agregar palabras al diccionario");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();  // Limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la frase a traducir: ");
                    String frase = scanner.nextLine();
                    System.out.println("Traducción: " + traducirFrase(frase, diccionario));
                    break;
                case 2:
                    System.out.print("Ingrese la palabra en inglés: ");
                    String palabraIng = scanner.nextLine().toLowerCase();
                    System.out.print("Ingrese la traducción al español: ");
                    String palabraEsp = scanner.nextLine().toLowerCase();
                    diccionario.put(palabraIng, palabraEsp);
                    System.out.println("Palabra agregada correctamente.");
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }

        } while (opcion != 0);

        scanner.close();
    }

    // Método para traducir frase
    public static String traducirFrase(String frase, Map<String, String> diccionario) {
        String[] palabras = frase.split(" ");
        StringBuilder traduccion = new StringBuilder();

        for (String palabra : palabras) {
            // Limpiar signos de puntuación para buscar en diccionario
            String palabraLimpia = palabra.replaceAll("[^a-zA-Z]", "").toLowerCase();
            String traduccionPalabra = diccionario.getOrDefault(palabraLimpia, palabra);
            // Mantener signos de puntuación
            traduccion.append(palabra.replace(palabraLimpia, traduccionPalabra)).append(" ");
        }

        return traduccion.toString().trim();
    }
}
