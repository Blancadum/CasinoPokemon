import java.util.Scanner;

/**
 * Clase Main - Menú interactivo del casino
 *
 * TODO: Implementa el menú con las siguientes opciones:
 *       1. Crear jugador
 *       2. Seleccionar jugador
 *       3. Jugar Dados
 *       4. Jugar Cartas
 *       5. Jugar Ruleta
 *       6. Ver Top 5
 *       7. Salir
 */
public class Main {

    public static void main(String[] args) {
        // TODO 1: Crea instancia de Casino
        Casino casino = null;  // TODO: reemplaza null por new Casino()

        // TODO 2: Crea Scanner para entrada del usuario
        Scanner scanner = null;  // TODO: reemplaza null por new Scanner(System.in)

        // TODO 3: Variable booleana para controlar el menú
        boolean salir = false;

        // TODO 4: Bucle while (!salir)
        // Dentro del bucle:
        // - Imprime el menú (ver opciones abajo)
        // - Lee la opción del usuario
        // - Usa switch case para cada opción

        // OPCIONES DEL MENÚ (imprime esto):
        // 🎰 === CASINO POKÉMON ===
        // 1. Crear jugador
        // 2. Seleccionar jugador
        // 3. Jugar Dados
        // 4. Jugar Cartas
        // 5. Jugar Ruleta
        // 6. Ver Top 5
        // 7. Salir
        // Elige:

        // TODO 5: Caso 1 - Crear jugador
        //         - Pide nombre
        //         - Llama casino.crearJugador(nombre)

        // TODO 6: Caso 2 - Seleccionar jugador
        //         - Llama casino.verJugadores()
        //         - Pide índice
        //         - Llama casino.seleccionarJugador(indice)

        // TODO 7: Caso 3 - Jugar Dados
        //         - Verifica que hay jugador seleccionado (casino.getJugadorActual() != null)
        //         - Pide apuesta
        //         - Llama casino.jugarDados(apuesta)
        //         - Maneja NumberFormatException si la entrada no es número

        // TODO 8: Caso 4 - Jugar Cartas
        //         - Igual que Caso 3, pero llama casino.jugarCartas(apuesta)
        //         - En el método jugarCartas(), se pedirá Par/Impar dentro

        // TODO 9: Caso 5 - Jugar Ruleta
        //         - Igual que Caso 3, pero llama casino.jugarRuleta(apuesta)
        //         - En el método jugarRuleta(), se pedirá número dentro

        // TODO 10: Caso 6 - Ver Top 5
        //          - Llama casino.verTop5()
        //          - Llama casino.guardarTopEnArchivo()

        // TODO 11: Caso 7 - Salir
        //          - salir = true
        //          - Imprime despedida: "👋 ¡Que disfrutes el casino!"

        // TODO 12: Default
        //          - Imprime "❌ Opción no válida"

        // TODO 13: Try-catch para NumberFormatException
        //          - Si no es número, imprime "❌ Debes ingresar un número"

        // TODO 14: Al final del programa
        //          - Cierra el Scanner

        System.out.println("Implementa el menú aquí siguiendo los TODOs");
    }
}
