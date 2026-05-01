import java.util.ArrayList;
import java.util.Random;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

/**
 * Clase Casino - Gestiona jugadores, juegos y estadísticas
 *
 * TODO 1: Declara los atributos
 *         - jugadores (ArrayList<Jugador>)
 *         - jugadorActual (Jugador)
 *         - historialGeneral (ArrayList<String>)
 *         - random (Random)
 */
public class Casino {

    // TODO 1: Aquí van los atributos

    /**
     * TODO 2: Constructor
     *         Inicializa:
     *         - jugadores = new ArrayList<>()
     *         - historialGeneral = new ArrayList<>()
     *         - random = new Random()
     *         - jugadorActual = null (se asigna después)
     */

    /**
     * TODO 3: Método crearJugador(String nombre)
     *         - Crea un Jugador con ese nombre
     *         - Agrega a ArrayList jugadores
     *         - Imprime "✅ Jugador {nombre} creado con 100 coins"
     *
     *         Pseudocódigo:
     *         Jugador j = new Jugador(nombre);
     *         jugadores.add(j);
     *         System.out.println("✅ Jugador " + nombre + " creado con 100 coins");
     */

    /**
     * TODO 4: Método seleccionarJugador(int indice)
     *         - Valida que indice sea válido (0 <= indice < jugadores.size())
     *         - Si válido: jugadorActual = jugadores.get(indice) + imprime éxito
     *         - Si no: imprime error
     *
     *         Pseudocódigo:
     *         if (indice >= 0 && indice < jugadores.size()) {
     *             this.jugadorActual = jugadores.get(indice);
     *             System.out.println("✅ Jugador seleccionado: " + jugadorActual.getNombre());
     *         } else {
     *             System.out.println("❌ Índice inválido");
     *         }
     */

    /**
     * TODO 5: Método verJugadores()
     *         - Imprime "=== JUGADORES REGISTRADOS ==="
     *         - Recorre ArrayList con for o for-each
     *         - Imprime índice, nombre y coins de cada uno
     *
     *         Ejemplo salida:
     *         0. Juan - 100 coins
     *         1. María - 95 coins
     *         2. Pedro - 120 coins
     */

    /**
     * TODO 6: Método jugarDados(double apuesta)
     *         Validaciones:
     *         1. Verifica que jugadorActual != null
     *         2. Verifica que jugadorActual.apostar(apuesta) retorne true
     *            (apostar() devuelve false si no tiene coins suficientes)
     *
     *         Lógica del juego:
     *         1. Genera número aleatorio 1-6 para casino: random.nextInt(6) + 1
     *         2. Genera número aleatorio 1-6 para jugador: random.nextInt(6) + 1
     *         3. Compara:
     *            - Si jugador > casino: gana apuesta
     *              Llama jugadorActual.ganar(apuesta * 2) // gana el doble
     *              Imprime "🎲 ¡GANASTE! Casino:{casino}, Tuyo:{jugador} → +{apuesta*2} coins"
     *            - Si jugador < casino: pierde (ya restada por apostar())
     *              Imprime "🎲 Perdiste. Casino:{casino}, Tuyo:{jugador} → -{apuesta} coins"
     *            - Si iguales: devuelve apuesta (empate)
     *              Llama jugadorActual.ganar(apuesta) // devuelve lo apostado
     *              Imprime "🎲 EMPATE. Devolvemos tu apuesta"
     *
     *         4. Registra en historial:
     *            String resultado = "Dados: Casino=" + casino + ", Tuyo=" + jugador + ...
     *            jugadorActual.agregarAlHistorial(resultado)
     *            historialGeneral.add(resultado)
     *
     *         Si no hay jugador o no tiene coins:
     *         Imprime error apropiado
     */

    /**
     * TODO 7: Método jugarCartas(double apuesta)
     *         Validaciones: igual que TODO 6
     *
     *         Lógica:
     *         1. Solicita al usuario: "¿Par (0) o Impar (1)? "
     *            Recibe opción del Scanner (0 o 1)
     *         2. Genera número aleatorio 0-100
     *         3. Calcula si es par o impar: numero % 2 == 0
     *         4. Compara con opción del usuario:
     *            - Si acierta: gana apuesta * 1.5
     *              Imprime "🎴 ¡GANASTE! Número:{numero} ({parOImpar}), +{apuesta*1.5} coins"
     *            - Si falla: pierde apuesta
     *              Imprime "🎴 Perdiste. Número:{numero} ({parOImpar}), -{apuesta} coins"
     *
     *         Registra en historial como TODO 6
     */

    /**
     * TODO 8: Método jugarRuleta(double apuesta)
     *         Validaciones: igual que TODO 6
     *
     *         Lógica:
     *         1. Solicita: "¿Número de la ruleta (0-36)? "
     *         2. Genera número aleatorio 0-36
     *         3. Compara:
     *            - Si acierta: gana apuesta * 35 (premio clásico de ruleta)
     *              Imprime "🎡 ¡¡JACKPOT!! Número:{numero}, +{apuesta*35} coins!!!"
     *            - Si falla: pierde apuesta
     *              Imprime "🎡 Perdiste. Salió:{numero}, -{apuesta} coins"
     *
     *         Registra en historial
     */

    /**
     * TODO 9: Método verTop5()
     *         1. Si jugadores está vacío, imprime "📭 No hay jugadores"
     *         2. Crea copia del ArrayList (new ArrayList<>(jugadores))
     *         3. Ordena por coins (mayor a menor) usando algoritmo de burbujas o similar:
     *
     *            Pseudocódigo (Burbuja):
     *            for (int i = 0; i < copia.size() - 1; i++) {
     *                for (int j = 0; j < copia.size() - 1 - i; j++) {
     *                    if (copia.get(j).getCoins() < copia.get(j+1).getCoins()) {
     *                        // intercambia
     *                        Jugador temp = copia.get(j);
     *                        copia.set(j, copia.get(j+1));
     *                        copia.set(j+1, temp);
     *                    }
     *                }
     *            }
     *
     *         4. Imprime "🏆 === TOP 5 JUGADORES ==="
     *         5. Recorre los primeros 5 (o menos si hay pocos):
     *            1. Juan - 250 coins
     *            2. María - 180 coins
     *            ...
     */

    /**
     * TODO 10: Método guardarTopEnArchivo()
     *          1. Genera top 5 (ordena igual que TODO 9)
     *          2. Abre archivo "top.txt" con Files.write() o Files.append()
     *          3. Escribe formato: "Nombre,Coins" (una línea por jugador)
     *
     *          Pseudocódigo:
     *          StringBuilder sb = new StringBuilder();
     *          for (int i = 0; i < Math.min(5, copia.size()); i++) {
     *              Jugador j = copia.get(i);
     *              sb.append(j.getNombre() + "," + j.getCoins() + "\n");
     *          }
     *          Files.write(Paths.get("top.txt"), sb.toString().getBytes(),
     *                      StandardOpenOption.CREATE, StandardOpenOption.WRITE);
     *
     *          Imprime "✅ Top 5 guardado en top.txt"
     */

    /**
     * TODO 11: Getter para obtener ArrayList de jugadores
     *          getJugadores() retorna jugadores
     */

    /**
     * TODO 12: Getter para jugador actual
     *          getJugadorActual() retorna jugadorActual
     */
}
