# 🎰 CasinoPokemon - Explicación de la Solución

Guía detallada del código resuelto.

---

## 🏗️ Arquitectura

```
Main (menú interactivo)
  ↓
Casino (orquesta todo)
  ├─ jugadores: ArrayList<Jugador>
  ├─ jugadorActual: Jugador
  ├─ historialGeneral: ArrayList<String>
  └─ random: Random
      ↓
      Jugador (representa cada jugador)
        ├─ nombre, coins, historial
        └─ métodos: apostar, ganar, perder
```

---

## 📦 Clases

### Jugador
**Responsabilidad:** Representa un jugador individual

```java
private String nombre;
private double coins;           // 100.0 inicialmente
private ArrayList<String> historial;
```

**Métodos clave:**
- `apostar(double cantidad)` - Intenta restar coins, retorna true/false
- `ganar(double cantidad)` - Suma coins
- `perder(double cantidad)` - Resta coins
- `agregarAlHistorial(String)` - Registra una jugada
- `verHistorial()` - Imprime todas las jugadas personales

**Por qué apostar() retorna boolean:**
```java
public boolean apostar(double cantidad) {
    if (this.coins >= cantidad) {
        this.coins -= cantidad;
        return true;
    }
    return false;
}
```
Esto permite validar si tiene coins **antes** de procesar el juego.

---

### Casino
**Responsabilidad:** Gestiona jugadores y juegos

#### ArrayList de Jugadores
```java
private ArrayList<Jugador> jugadores;  // crece dinámicamente
```

Usado porque:
- No sabemos cuántos jugadores habrá
- Necesitamos agregar/buscar por índice
- verTop5() itera y ordena

#### Los 3 Juegos

**Dados (50% ganar):**
```
Casino: 1-6 (random)
Jugador: 1-6 (random)

Si Jugador > Casino: gana apuesta × 2
Si Jugador < Casino: pierde apuesta
Si iguales: devuelve apuesta (empate)
```

**Cartas (50% ganar):**
```
Número aleatorio: 0-100
Paridad: 0=par, 1=impar

Si acierta: gana apuesta × 2.5
Si falla: pierde apuesta
```

**Ruleta (pequeña probabilidad):**
```
Número aleatorio: 0-36
Adivinanza: 0-36

Si acierta: gana apuesta × 35 (clásico ruleta)
Si falla: pierde apuesta

Probabilidad: 1/37 ≈ 2.7%
```

#### Validación en los Juegos
Cada juego sigue este patrón:

```java
public void jugarDados(double apuesta) {
    // 1. ¿Hay jugador seleccionado?
    if (jugadorActual == null) {
        System.out.println("❌ Selecciona un jugador primero");
        return;
    }

    // 2. ¿Tiene coins?
    if (!jugadorActual.apostar(apuesta)) {
        System.out.println("❌ No tienes coins suficientes");
        return;
    }

    // 3. Juega (coins ya restados por apostar())
    // 4. Gana dinero si procede
    // 5. Registra en historial
}
```

#### verTop5() - Algoritmo de Burbuja
```java
ArrayList<Jugador> copia = new ArrayList<>(jugadores);

// Ordena de mayor a menor coins
for (int i = 0; i < copia.size() - 1; i++) {
    for (int j = 0; j < copia.size() - 1 - i; j++) {
        if (copia.get(j).getCoins() < copia.get(j+1).getCoins()) {
            // Intercambia
            Jugador temp = copia.get(j);
            copia.set(j, copia.get(j+1));
            copia.set(j+1, temp);
        }
    }
}

// Imprime 5 primeros
for (int i = 0; i < Math.min(5, copia.size()); i++) {
    // ...
}
```

**Por qué copia?** No queremos modificar el ArrayList original

#### guardarTopEnArchivo()
```java
StringBuilder sb = new StringBuilder();
for (int i = 0; i < Math.min(5, copia.size()); i++) {
    Jugador j = copia.get(i);
    sb.append(j.getNombre() + "," + j.getCoins() + "\n");
}

Files.write(Paths.get("top.txt"), sb.toString().getBytes(),
    StandardOpenOption.CREATE,
    StandardOpenOption.WRITE,
    StandardOpenOption.TRUNCATE_EXISTING);
```

Formato `top.txt`:
```
Juan,250.5
María,180.0
Pedro,125.75
```

---

## 🎮 Flujo de Compra (Ejemplo: Dados)

```
Usuario: Opción 3 (Jugar Dados)
    ↓
1. Main.jugarDados(casino, scanner)
    ├─ Verifica jugadorActual != null
    ├─ Pide apuesta al usuario
    ↓
2. casino.jugarDados(20) [apuesta = 20]
    ├─ jugadorActual.apostar(20)
    │  ├─ Valida coins >= 20
    │  └─ Resta 20 coins, retorna true
    ├─ Genera dadoCasino: 4
    ├─ Genera dadoJugador: 6
    ├─ Compara: 6 > 4 ✅
    ├─ jugadorActual.ganar(40) [20 × 2]
    ├─ Imprime: "🎲 ¡GANASTE! Casino:4, Tuyo:6 → +40 coins"
    ├─ Imprime: "Saldo actual: 120 coins"
    └─ jugadorActual.agregarAlHistorial("Dados: GANASTE ...")
```

**Saldos:**
- Antes: 100 coins
- Después de apostar(): 80 coins
- Después de ganar(40): 120 coins

---

## 📊 Ejemplo Completo

```
🎰 === CASINO POKÉMON ===
1. Crear jugador
...
Elige: 1

Nombre del jugador: Juan
✅ Jugador Juan creado con 100 coins

🎰 === CASINO POKÉMON ===
...
Elige: 2

=== JUGADORES REGISTRADOS ===
0. Juan - 100 coins

Índice del jugador: 0
✅ Jugador seleccionado: Juan

🎰 === CASINO POKÉMON ===
...
Elige: 3

¿Cuánto quieres apostar? 20
🎲 ¡GANASTE! Casino:4, Tuyo:6 → +40 coins
Saldo actual: 120 coins

Elige: 6

🏆 === TOP 5 JUGADORES ===
1. Juan - 120 coins

✅ Top 5 guardado en top.txt
```

---

## 🎓 Conceptos Clave

| Concepto | Dónde | Qué aprendes |
|----------|-------|-----------|
| **ArrayList** | jugadores, historial | Colecciones dinámicas |
| **Random** | nextInt() | Simulación de azar |
| **Boolean retorno** | apostar() | Validación en métodos |
| **Try-catch** | Main: Integer/Double.parseDouble | Manejo de errores |
| **Algoritmo Burbuja** | verTop5() | Ordenación de datos |
| **Encapsulación** | private/public | Responsabilidades claras |
| **Files API** | guardarTopEnArchivo() | Persistencia en disco |
| **StringBuilder** | Construcción de strings | Eficiencia |
| **Scanner** | Entrada interactiva | User input |

---

## 🔧 Mejoras Futuras

1. **Límite de pérdidas** - Si jugador llega a 0, lo expulsa
2. **Multiplicadores** - Juegos con riesgos diferentes
3. **Persónaje Pokémon** - Asociar Pokémon a jugador
4. **Rondas de apuestas** - Apuestas encadenadas
5. **Rankings persistentes** - Guardar en archivo al inicio
6. **Gráficos ASCII** - Mejora visual de dados/ruleta
7. **Leveling** - Jugadores ganan "nivel" con victorias
8. **Items/Bonificadores** - Objetos que modifican probabilidades
9. **Base de datos** - SQL en lugar de archivos
10. **API REST** - Multiplayer online

---

## 💡 Puntos Clave

**¿Por qué apostar() retorna boolean?**
- Permite saber si la apuesta fue válida antes de hacer el juego
- Separación de responsabilidades: Jugador valida su dinero, Casino juega

**¿Por qué ArrayList de historial?**
- El número de jugadas es variable
- Necesitamos iterar para verHistorial()
- Podría ser muy grande (millones de jugadas)

**¿Por qué guardar precio en Entrada (como en SistemaTicketConcierto)?**
- El precio de los asientos puede cambiar
- El historial debe reflejar lo que se pagó realmente
- En Casino, los coins no cambian de precio, pero sí los multiplicadores

**¿Por qué copia en verTop5()?**
- No queremos reordenar el ArrayList original
- La copia es temporal, usada solo para ordenar
- El original permanece en orden de creación

---

**¡Sistema de casino profesional como un videojuego real!** 🎮

