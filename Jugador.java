import java.util.ArrayList;

/**
 * Clase Jugador - Representa un jugador del casino
 *
 * TODO 1: Declara los atributos necesarios
 *         - nombre (String)
 *         - coins (double)
 *         - historial (ArrayList<String>)
 */
public class Jugador {

    // TODO 1: Aquí van los atributos

    /**
     * TODO 2: Crea el constructor
     *         Parámetros: String nombre
     *         Inicializa:
     *         - this.nombre = nombre
     *         - this.coins = 100.0 (coins iniciales)
     *         - this.historial = new ArrayList<>()
     */

    /**
     * TODO 3: Crea getters
     *         - getNombre() retorna nombre
     *         - getCoins() retorna coins
     */

    /**
     * TODO 4: Crea método apostar(double cantidad)
     *         - Valida: si coins >= cantidad
     *         - Si es válido: resta coins y retorna true
     *         - Si no: retorna false (no tiene coins suficientes)
     *
     *         Pseudocódigo:
     *         if (this.coins >= cantidad) {
     *             this.coins -= cantidad
     *             return true
     *         } else {
     *             return false
     *         }
     */

    /**
     * TODO 5: Crea método ganar(double cantidad)
     *         - Suma cantidad a coins
     *         - Eso es todo
     */

    /**
     * TODO 6: Crea método perder(double cantidad)
     *         - Resta cantidad a coins
     *         - Nota: no valida, simplemente resta
     */

    /**
     * TODO 7: Crea método agregarAlHistorial(String jugada)
     *         - Usa historial.add(jugada)
     */

    /**
     * TODO 8: Crea método verHistorial()
     *         - Imprime "=== HISTORIAL DE {nombre} ==="
     *         - Recorre historial con for-each o bucle for
     *         - Imprime cada jugada numerada (1, 2, 3...)
     *
     *         Pseudocódigo:
     *         System.out.println("=== HISTORIAL DE " + nombre + " ===");
     *         for (int i = 0; i < historial.size(); i++) {
     *             System.out.println((i + 1) + ". " + historial.get(i));
     *         }
     */
}
