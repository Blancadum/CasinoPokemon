# 🎰 CasinoPokemon - Guía Paso a Paso

## 📋 Resumen del Proyecto

Crea un **casino interactivo** donde los jugadores pueden:
- Crear su cuenta con coins iniciales
- Jugar a **3 juegos diferentes** (Dados, Cartas, Ruleta)
- Apostar coins y ganar/perder
- Ver su historial personal
- Consultar el **Top 5 de jugadores** por ganancias

---

## 🎯 Objetivo de Aprendizaje

Este proyecto integra:
- **ArrayList**: Gestión de jugadores e historial de jugadas
- **Random**: Generación de números aleatorios para los juegos
- **Validación**: Apuestas válidas, coins suficientes
- **Cálculos**: Ganancias, pérdidas, saldos
- **Archivos**: Guardar top jugadores en archivo
- **Menú interactivo**: Switch case, bucles

---

## 🏗️ Estructura de Clases

```
Jugador
├─ nombre (String)
├─ coins (double)
├─ historial (ArrayList<String>)
└─ métodos: apostar(), ganar(), perder(), verHistorial()

Casino
├─ jugadores (ArrayList<Jugador>)
├─ historialGeneral (ArrayList<String>)
└─ métodos: crearJugador(), jugarDados(), jugarCartas(), jugarRuleta(),
            verTop5(), guardarTopEnArchivo()

Main
└─ menú interactivo con 7 opciones
```

---

## 🔄 Pasos para Resolver

### **Paso 1: Clase Jugador**
Crea la clase que representa a un jugador:
- Atributos: `nombre`, `coins`, `historial` (ArrayList)
- Constructor: inicializa todo
- Getters: `getNombre()`, `getCoins()`, `getHistorial()`
- Métodos:
  - `apostar(double cantidad)` → resta coins, retorna true si puede
  - `ganar(double cantidad)` → suma coins
  - `perder(double cantidad)` → resta coins
  - `agregarAlHistorial(String jugada)` → agrega a ArrayList
  - `verHistorial()` → imprime todas las jugadas

### **Paso 2: Clase Casino**
Crea la clase que gestiona todo:
- Atributos: `jugadores` (ArrayList<Jugador>), `historialGeneral` (ArrayList<String>), `jugadorActual` (Jugador)
- Constructor: inicializa ArrayList
- Métodos esenciales:
  - `crearJugador(String nombre)` → crea uno con 100 coins
  - `seleccionarJugador(int indice)` → busca por índice
  - `jugarDados(double apuesta)` → 1v1 contra casino, 50% ganar
  - `jugarCartas(double apuesta)` → adivina par/impar, 50% ganar
  - `jugarRuleta(double apuesta)` → número 0-36, gana si acierta (gana 35x apuesta)
  - `verJugadores()` → lista todos
  - `verTop5()` → ordena por coins, muestra 5 mejores
  - `guardarTopEnArchivo()` → escribe top 5 a archivo

### **Paso 3: Método jugarDados()**
- Genera número aleatorio 1-6 para casino
- Genera número aleatorio 1-6 para jugador
- Si jugador > casino: gana apuesta
- Si jugador < casino: pierde apuesta
- Si iguales: devuelve apuesta (empate)
- Registra en historial

### **Paso 4: Método jugarCartas()**
- Pregunta: "¿Par o Impar?"
- Genera número 0-100 aleatorio
- Compara: si jugador acierta, gana 1.5x apuesta
- Si falla, pierde apuesta

### **Paso 5: Método jugarRuleta()**
- Pregunta: "¿Número (0-36)?"
- Genera número 0-36 aleatorio
- Si acierta: gana 35x apuesta (premio clásico de ruleta)
- Si falla: pierde apuesta

### **Paso 6: Método verTop5()**
- Recorre ArrayList de jugadores
- Ordena por coins (mayor a menor)
- Imprime los 5 primeros con nombre y coins

### **Paso 7: Clase Main**
Crea menú interactivo con 7 opciones:
1. Crear jugador
2. Seleccionar jugador
3. Jugar Dados
4. Jugar Cartas
5. Jugar Ruleta
6. Ver Top 5
7. Salir

---

## 📌 Notas Importantes

- **Validación**: Antes de apostar, verifica que tenga coins suficientes
- **Límite**: Si jugador llega a 0 coins, debe avisar
- **Conversión de letra a número**: Para cartas y ruleta, usa Scanner + parseInt
- **LocalDateTime**: Opcional - registrar fecha/hora de cada jugada
- **Archivo top.txt**: Formato "Nombre,Coins" (una línea por jugador)

---

## 🎮 Ejemplo de Flujo

```
1. Usuario elige "Crear jugador" → "Juan"
   → Juan creado con 100 coins ✅

2. Usuario elige "Seleccionar jugador" → índice 0
   → Juan seleccionado ✅

3. Usuario elige "Jugar Dados"
   → Apuesta: 20
   → Validar: Juan tiene 100, puede apostar 20 ✅
   → Casino: 4, Juan: 6
   → ¡Juan gana! +20 coins → Ahora tiene 120
   → Historial: "Juego Dados: Ganaste 20coins (Casino:4, Tuyo:6)"

4. Usuario elige "Ver Top 5"
   → Juan: 120 coins (1er lugar)
```

---

## ✨ Conceptos Clave

| Concepto | Dónde | Por qué |
|----------|-------|--------|
| **ArrayList** | jugadores, historial | Dinámico, no sabemos cuántos |
| **Random** | Dados, Cartas, Ruleta | Simular aleatoriedad del casino |
| **Validación** | antes de apostar | Coins suficientes = seguridad |
| **Scanner** | Menú, apuestas | Entrada del usuario |
| **Bucles** | verTop5(), menú | Iterar jugadores/historial |
| **Archivos** | guardarTopEnArchivo() | Persistencia |

---

¡Ahora abre los archivos en la carpeta **PLANTILLAS/** y comienza a resolver! 🎰
