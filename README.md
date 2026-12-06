# Programación Avanzada

Ejercicios y trabajos prácticos de **Programación Avanzada** en **Java**. El repositorio cubre los temas centrales de la materia: análisis de complejidad, algoritmos de ordenamiento y búsqueda, división y conquista, tipos de datos abstractos (montículos / colas de prioridad), algoritmos ávidos (greedy) y grafos.

Cada carpeta es un proyecto de Eclipse independiente con su propio `Main` de ejemplo.

---

## Índice

1. [Estructura del repositorio](#estructura-del-repositorio)
2. [Diagnóstico](#1-diagnóstico)
3. [Complejidad computacional](#2-complejidad-computacional)
4. [División y conquista](#3-división-y-conquista)
5. [Tipos de Datos Abstractos: Montículos](#4-tipos-de-datos-abstractos-montículos)
6. [Algoritmos ávidos (Greedy)](#5-algoritmos-ávidos-greedy)
7. [Grafos](#6-grafos)
8. [Resumen de complejidades](#resumen-de-complejidades)
9. [Cómo ejecutar](#cómo-ejecutar)

---

## Estructura del repositorio

```
Programacion-Avanzada/
├── diagnostico/                 # Ejercicio inicial: "Two Sum"
├── complejidad_computacional/   # Órdenes de complejidad, ordenamiento, búsqueda binaria
│   ├── src/
│   └── test/                    # Tests JUnit 5 de los algoritmos de ordenamiento
├── division_y_conquista/        # Recursión y divide & vencerás (incluye "Neo y la Matrix")
├── TDA/                         # Montículo mínimo/máximo genérico y problemas que lo usan
├── algoritmos_avidos/           # Cambio de monedas, combustible, cobertura de intervalos
└── grafos/                      # Matriz y lista de adyacencia + Dijkstra
```

---

## 1. Diagnóstico

📁 [`diagnostico/`](diagnostico/src/diagnostico)

| Clase | Concepto |
|-------|----------|
| `EjercicioDosQueSumen` | Problema **Two Sum**: determinar si existen dos elementos de un array cuya suma sea un valor objetivo. |

Primero carga los elementos en un `TreeSet` (árbol balanceado) y después, por cada elemento `x`, busca si existe su complemento `target - x`. Cambia la fuerza bruta **O(n²)** por **O(n log n)**: con una estructura de búsqueda eficiente se evita el doble bucle.

---

## 2. Complejidad computacional

📁 [`complejidad_computacional/`](complejidad_computacional/src/complejidad_computacional)

### Un mismo problema en O(1), O(n) y O(n²) — `StreetNumbers`

Problema: en una calle con casas numeradas de `1` a `n`, buscar la casa `k` tal que la suma de los números a su izquierda sea igual a la suma de los de su derecha:

```
1 + 2 + ... + (k-1)  =  (k+1) + ... + n
```

| Método | Estrategia | Complejidad |
|--------|-----------|-------------|
| `cuadratica(n)` | Para cada candidato recalcula las dos sumatorias desde cero. | **O(n²)** |
| `lineal(n)` | Calcula la sumatoria una vez y la actualiza en forma incremental al mover el candidato. | **O(n)** |
| `constante(n)` | Despeja algebraicamente: `k = √(n(n+1)/2)`; hay solución si la raíz es entera. | **O(1)** |

Muestra cómo el análisis matemático del problema puede bajar el orden de complejidad.

### Algoritmos de ordenamiento — `Ordenamiento`

Todas las implementaciones son **genéricas** (`<T extends Comparable<T>>`) y ordenan in-place (salvo Patience Sort).

| Algoritmo | Detalle de la implementación | Mejor | Promedio | Peor | Estable |
|-----------|------------------------------|-------|----------|------|---------|
| **Burbujeo** | Corta cuando una pasada no hace intercambios. | O(n) | O(n²) | O(n²) | ✅ |
| **Inserción** | Desplaza los mayores hacia la derecha. | O(n) | O(n²) | O(n²) | ✅ |
| **Inserción con centinela** | Ubica el mínimo en la posición 0 para no controlar el límite del array en el bucle interno. | O(n) | O(n²) | O(n²) | — |
| **Selección** | Busca el mínimo del resto y lo intercambia. | O(n²) | O(n²) | O(n²) | ❌ |
| **Quicksort (mediana de 3)** | El pivote es la mediana entre el primero, el del medio y el último; reduce la probabilidad del peor caso. | O(n log n) | O(n log n) | O(n²) | ❌ |
| **Quicksort (pivote medio)** | Variante con el elemento central como pivote. | O(n log n) | O(n log n) | O(n²) | ❌ |
| **Mergesort** | Usa un único array auxiliar y copia la mitad derecha **invertida**, así la fusión no necesita controlar el fin de cada mitad. Usa `<=` para conservar la estabilidad. | O(n log n) | O(n log n) | O(n log n) | ✅ |
| **Patience Sort** | Arma pilas con búsqueda binaria sobre los topes y después las fusiona con una `PriorityQueue`. | O(n log n) | O(n log n) | O(n log n) | — |

### Búsqueda — `Busqueda` y `ContadorNumerosRango`

- **Búsqueda binaria** genérica sobre arrays ordenados: **O(log n)**. Calcula el medio como `inicio + (fin - inicio) / 2` para evitar el overflow.
- **Contar elementos en un rango `[min, max]`**:
  - Array desordenado: recorrido completo, iterativo y recursivo → **O(n)**.
  - Array ordenado: dos búsquedas binarias modificadas, *lower bound* (primer elemento ≥ min) y *upper bound* (último elemento ≤ max), iterativas y recursivas → **O(log n)**.

### Testing — `OrdenamientoTests` (JUnit 5)

La suite de tests verifica los algoritmos de ordenamiento con:

- Casos borde: array vacío, un elemento, ya ordenado, orden inverso, repetidos, negativos, `String`s.
- **Todas las permutaciones** de arrays de hasta 6 elementos (para detectar errores *off-by-one*).
- Generación exhaustiva sobre un alfabeto chico `{0,1,2}` y pruebas aleatorias con muchos duplicados, para encontrar errores en la partición de Quicksort.
- **Tests de estabilidad**: comprueban que los elementos con igual clave conservan su orden relativo.

---

## 3. División y conquista

📁 [`division_y_conquista/`](division_y_conquista/src)

La técnica tiene tres pasos: **dividir** el problema en subproblemas más chicos, **resolverlos recursivamente** y **combinar** sus soluciones.

| Clase | Problema | Recurrencia | Complejidad |
|-------|----------|-------------|-------------|
| `EjSumarArray` | Suma de un array en versión iterativa, recursiva lineal y por división y conquista. | T(n) = 2T(n/2) + O(1) | O(n) |
| `EjMaxYMin` | Máximo y mínimo partiendo el array en mitades. | T(n) = 2T(n/2) + O(1) | O(n) |
| `EjPotencia` | **Exponenciación rápida**: `bⁿ = (b^(n/2))²`, con un factor `b` extra si `n` es impar. | T(n) = T(n/2) + O(1) | **O(log n)** |
| `pa.matrix.Neo` | **"Neo busca al Agente Smith"**: búsqueda en una matriz con filas y columnas ordenadas. | T(n) = 3T(n/4) + O(1) | O(n^log₄3) ≈ **O(n^0.79)** |

### Neo y la Matrix

La matriz se divide en **4 cuadrantes** usando el elemento central. Como filas y columnas están ordenadas, siempre se puede **descartar un cuadrante entero**:

- Si el buscado es **menor** que el central, no puede estar en el cuadrante inferior derecho.
- Si es **mayor**, no puede estar en el superior izquierdo.

Además, cada submatriz se poda de inmediato si el valor buscado queda fuera del rango `[esquina superior izquierda, esquina inferior derecha]`. Con esto la búsqueda es sub-cuadrática respecto del lado de la matriz.

---

## 4. Tipos de Datos Abstractos: Montículos

📁 [`TDA/`](TDA/src)

### Implementación propia — `MonticuloMinimo<T>` y `MonticuloMaximo<T>`

**Heap binario** genérico implementado sobre un `ArrayList` con **índice base 1**: la posición 0 queda vacía, y para el nodo `i` el padre está en `i/2` y los hijos en `2i` y `2i+1`.

| Operación | Descripción | Complejidad |
|-----------|-------------|-------------|
| `poner(elemento, prioridad)` | Inserta al final y **sube** el nodo (*sift-up*). | O(log n) |
| `sacar()` | Extrae la raíz, pone el último elemento en su lugar y lo **baja** (*sift-down*). | O(log n) |
| `verMinimo()` / `verMaximo()` | Consulta la raíz sin extraerla. | O(1) |

Cada nodo guarda además un **número de orden de inserción**: ante prioridades iguales se respeta el orden de llegada (comportamiento **FIFO**). Así el montículo funciona como una **cola de prioridad estable**.

`TDA.Main` muestra su uso como **Heapsort**: inserta todos los elementos y los extrae en orden.

### Problemas resueltos con montículos (`Tareas`)

#### ⚔️ El Torneo — `Torneo`
En cada ronda combaten los **dos guerreros más fuertes**. El ganador queda con la diferencia de fuerzas y vuelve a la arena; si empatan, mueren los dos.
- **Parte 1:** con un **montículo máximo** se obtienen los dos más fuertes en O(log n). Total: **O(n log n)**.
- **Parte 2, por equipos:** dos guerreros del mismo equipo no pueden pelear entre sí. Se usa un **segundo montículo** para apartar a los compañeros de equipo que esperan rival, hasta que quede un único equipo en pie.

#### 💎 Misión Reliquias — `MisionReliquias`
Formar el "Gran Tesoro" con las `n` gemas más poderosas y de poder distinto entre dos cofres. Si un poder se repite, gana la gema del Cofre de los Conquistadores, y se respeta el orden de aparición. Se resuelve en tres pasos:
1. Eliminar los duplicados con un `HashSet`.
2. Mantener un **min-heap de tamaño `n`** (`PriorityQueue`) para quedarse con las `n` mayores: el patrón clásico de **Top-K** en O(m log n).
3. Reconstruir el resultado en el orden de aparición original.

#### 🔁 Min-Heap → Max-Heap — `MinToMaxHeap`
Convierte un min-heap en un max-heap **in-place** con **heapify bottom-up**: aplica *sift-down* desde el último nodo interno (`n/2`) hasta la raíz. Complejidad **O(n)**, mejor que reinsertar los elementos uno por uno (O(n log n)).

---

## 5. Algoritmos ávidos (Greedy)

📁 [`algoritmos_avidos/`](algoritmos_avidos/src/algoritmos_avidos)

Un algoritmo ávido construye la solución tomando en cada paso la **decisión localmente óptima**, sin volver atrás.

| Clase | Problema | Criterio ávido |
|-------|----------|----------------|
| `CambioMoneda` | Dar un monto con la mínima cantidad de billetes/monedas. | Usar siempre la **mayor denominación posible**. Es óptimo para sistemas monetarios canónicos como `{10000, 2000, 1000, 500, …, 1}`. |
| `Combustible` | Mínima cantidad de paradas para cargar combustible en una ruta (tanque de 400 km). | **Avanzar lo más lejos posible** y cargar solo cuando no se llega a la próxima parada. |
| `MisionEspacial` + `Planeta` | Llegar a destino con el **menor costo** de combustible, con precios distintos en cada planeta y un tanque de capacidad limitada. | Si hay un planeta **más barato** al alcance, cargar solo lo necesario para llegar a él; si no, **llenar el tanque** donde se está. |
| `MuroRose` + `Cañon` | **Cubrir el intervalo** `[l, r]` del muro con la menor cantidad de cañones (cada uno cubre `[pos - alcance, pos + alcance]`). | Ordenar los cañones por extremo izquierdo y, entre los que cubren la posición actual, elegir el que **llega más a la derecha**. Es el problema clásico de *interval covering*. |

---

## 6. Grafos

📁 [`grafos/`](grafos/src/grafos)

Grafo **dirigido y ponderado** con nodos identificados por nombre (`String`), en dos representaciones:

| Representación | Clase | Espacio | ¿Existe la arista (u,v)? | Recorrer adyacentes |
|----------------|-------|---------|--------------------------|---------------------|
| **Matriz de adyacencia** | `GrafoMatAd` | O(V²) | O(1) | O(V) |
| **Lista de adyacencia** | `GrafoListAd` + `Nodo` | O(V + E) | O(grado) | O(grado) |

La ausencia de arista se representa con `Double.MAX_VALUE` (∞). `GrafoMatAd.toString()` imprime la matriz formateada como tabla.

### Algoritmo de Dijkstra

Calcula los **caminos mínimos desde un origen** a todos los nodos (pesos no negativos) y guarda el arreglo de **predecesores**, que permite reconstruir el camino.

| Versión | Selección del próximo nodo | Complejidad |
|---------|---------------------------|-------------|
| `GrafoMatAd.dijkstra` | Búsqueda lineal del no visitado con menor distancia. | **O(V²)**, conveniente en grafos densos. |
| `GrafoListAd.dijkstra` | `PriorityQueue` con *lazy deletion*: las entradas desactualizadas se descartan al extraerlas si el nodo ya fue visitado. | **O((V + E) log V)**, conveniente en grafos dispersos. |

Ejemplo (`grafos.Main`) desde el nodo `A`:
```
Distancias:   [0.0, 2.0, 3.0, 9.0, 6.0]   // A, B, C, D, E
Predecesores: [-1, 0, 1, 1, 2]            // A→B→C→E ; A→B→D
```

---

## Resumen de complejidades

| Tema | Algoritmo | Complejidad |
|------|-----------|-------------|
| Búsqueda | Binaria | O(log n) |
| Ordenamiento | Burbujeo / Inserción / Selección | O(n²) |
| Ordenamiento | Quicksort | O(n log n) promedio, O(n²) peor |
| Ordenamiento | Mergesort / Patience Sort / Heapsort | O(n log n) |
| División y conquista | Exponenciación rápida | O(log n) |
| División y conquista | Búsqueda en matriz ordenada | O(n^0.79) |
| Montículos | Insertar / Extraer | O(log n) |
| Montículos | Heapify (construir heap) | O(n) |
| Grafos | Dijkstra con matriz | O(V²) |
| Grafos | Dijkstra con lista + cola de prioridad | O((V + E) log V) |

---

## Cómo ejecutar

### Requisitos
- **Java 21** o superior: `MuroRose` usa `List.getFirst()` / `removeFirst()` de las *Sequenced Collections*.
- **JUnit 5**, solo para los tests de `complejidad_computacional`.

### Desde Eclipse
1. `File → Import → General → Existing Projects into Workspace`.
2. Elegir la carpeta del repositorio y seleccionar los proyectos.
3. Ejecutar la clase `Main` de cada proyecto (`Run As → Java Application`) o los tests (`Run As → JUnit Test`).

### Desde la terminal
Cada proyecto se compila por separado. Por ejemplo, para `algoritmos_avidos`:

```bash
cd algoritmos_avidos
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out algoritmos_avidos.Main
```

El flag `-encoding UTF-8` hace falta porque hay identificadores con `ñ` (`Cañon`).

Clases `Main` disponibles:

| Proyecto | Clase principal |
|----------|-----------------|
| `diagnostico` | `diagnostico.Main` |
| `complejidad_computacional` | `complejidad_computacional.Main` |
| `division_y_conquista` | `division_y_conquista.Main`, `pa.matrix.Main` |
| `TDA` | `TDA.Main`, `Tareas.Main` |
| `algoritmos_avidos` | `algoritmos_avidos.Main` |
| `grafos` | `grafos.Main` |
