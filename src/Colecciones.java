import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.HashSet;
import java.util.Map;
import java.util.HashMap;

public class Colecciones {

    public static void guildArray() {

        String[] aventureros = new String[3];
        aventureros[0] = "Gandalf";
        aventureros[1] = "Frodo";
        aventureros[2] = "Aragorn";
        aventureros[3] = "Legolas"; // Esto causará un error de índice fuera de rango

        String[] aventureros2 = { "Gandalf", "Frodo", "Aragorn" };

        for (String string : aventureros2) {
            System.out.println(string);
        }

    }

    /**
     * Las colecciones List son una lista de datos. Se ordena segun la entrada de
     * datos.
     * 
     * - Mantiene order de insercion
     * - Permite elementos duplicados
     * - Permite elementos nulos
     * - Puede acceder al elemento por su indice
     */

    public static void guildList() {
        List<String> aventureros = new ArrayList<>();
        aventureros.add("Gandalf");
        aventureros.add(null);
        aventureros.addAll(List.of("Frodo", "Aragorn", "Legolas")); // List of no permite elementos nulos
        System.out.println(aventureros);
        aventureros.add("Frodo");

        System.out.println("\nIterar con foreach:");
        // Forma de iterare con for each
        for (String string : aventureros) {
            System.out.println(string);
        }

        System.out.println("\nIterar con stream:");
        // Iterar con stream
        aventureros.stream().filter(n -> n != null).forEach(System.out::println);

        // Acceder a un elemento por su indice
        System.out.println("\nAcceder a un elemento por su indice:");
        System.out.println(aventureros.get(0)); // Gandalf

        // Eliminar un elemento por su indice
        System.out.println("\nEliminar un elemento por su indice:");
        aventureros.remove(1); // Elimina el elemento null
        System.out.println(aventureros);

        // Determinar el tamaño de la lista
        System.out.println("\nTamaño de la lista:" + aventureros.size());
    }

    /**
     * Las colecciones Set son una colección de datos que no permite elementos
     * duplicados.
     * 
     * - No garantiza el orden de los elementos segun su inserción.
     * - No permite elementos duplicados
     */
    public static void guildSet() {

        Set<String> aventureros = new HashSet<>();
        aventureros.add("Gandalf");
        aventureros.add("Frodo");
        aventureros.add(null);

        System.out.println(aventureros);

        aventureros.add("Frodo"); // No se agregará porque ya existe
        System.out.println(aventureros);
    }

    /**
     * Las colecciones Map son una colección de datos que almacena pares
     * clave-valor.
     * 
     * - Cada clave es única.
     * - Cada clave está asociada a un valor.
     * - El orden depende de la clave.
     * - En HashMap se permite una clave null y múltiples valores null.
     */
    public static void guildMap() {

        Map<Integer, String> aventureros = new HashMap<>();
        aventureros.put(1, "Gandalf el Gris");
        aventureros.put(3, "Frodo");
        aventureros.put(2, "Aragorn");
        aventureros.put(10, "Legolas");
        aventureros.put(4, null);

        aventureros.put(null, "Gimli"); // No se agregará porque la clave es nula

        System.out.println(aventureros);

        // Acceder a un valor por su clave
        System.out.println(aventureros.get(1));

        // Eliminar un par clave-valor por su clave
        aventureros.remove(2);
        aventureros.put(1, "Gandalf el Blanco");
        System.out.println(aventureros);

        // Determinar el tamaño del mapa
        System.out.println("Tamaño del mapa: " + aventureros.size());

    }

    /**
     * - No permite elementos duplicados.
     * - Mantiene el orden natural de los elementos (según su comparación).
     */
    public static void treeSetGuild() {
        Set<String> aventureros = new TreeSet<>();
        aventureros.add("Gandalf");
        aventureros.add("Frodo");
        aventureros.add("Frodo");
        aventureros.add("Aragorn");
        aventureros.add("Legolas");

        System.out.println(aventureros);
    }

    /**
     * - No permite claves duplicadas.
     * - No permite claves nulas.
     * - Mantiene el orden natural de las claves (según su comparación).
     */

    public static void treeMapGuild() {
        Map<String, Integer> aventureros = new TreeMap<>();
        // aventureros.put(null, "Gandalf el Gris"); No se agregará porque la clave es
        // nula

        aventureros.put("Gandalf el Gris", 100000);
        aventureros.put("Frodo", 100);
        aventureros.put("Aragorn", 50000);
        aventureros.put("Legolas", 75000);
        aventureros.put("Gimli", 50500);

        System.out.println(aventureros);

        System.out.println("Aventureros segun su nivel de poder:");
        for (Map.Entry<String, Integer> entry : aventureros.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " puntos de poder");
        }
    }
}
