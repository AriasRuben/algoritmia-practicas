# Prácticas de Algoritmia — P5 y P6

Dos ejercicios de diseño de algoritmos de la asignatura de Algoritmia (Ingeniería del
Software). Cada uno resuelve un problema de optimización con una técnica distinta.

## P5 — Ferry (programación dinámica)

**Problema:** dado un ferry con un carril de longitud `L` y una lista de vehículos que deben
cargarse repartidos entre babor y estribor, calcular cuántos vehículos consecutivos (desde
el primero de la lista) caben sin superar `L` metros en ningún lado, y proponer un reparto
válido.

**Enfoque:** programación dinámica con una tabla booleana `dp[i][p]` que indica si, tras
considerar los primeros `i` vehículos, es posible dejar exactamente `p` metros ocupados en
babor. Se rellena la tabla probando en cada paso las dos opciones (vehículo a babor o a
estribor) y, una vez calculado el máximo, se reconstruye una asignación válida recorriendo
la tabla hacia atrás.

`p5/Ferry.java`

## P6 — Almacenaje de contenedores (backtracking con poda)

**Problema:** repartir un conjunto de objetos de distintos pesos en el menor número posible
de contenedores, sin superar la capacidad máxima de cada uno (variante del problema de
*bin packing*).

**Enfoque:** backtracking clásico — se intenta colocar cada objeto en cada contenedor ya
abierto o en uno nuevo, explorando todas las combinaciones válidas por recursión. Incluye
poda: en cuanto una rama ya ha abierto tantos o más contenedores que la mejor solución
encontrada hasta el momento, se descarta sin seguir explorándola.

`p6/AlmacenajeContenedores.java` — algoritmo. `p6/AlmacenajeContenedoresTiempos.java` —
script auxiliar para medir tiempos de ejecución sobre varios ficheros de test.

## Nota

Se publican únicamente las clases con el algoritmo (sin los enunciados, informes en PDF ni
ficheros de test de la asignatura). Ambas leen los datos de entrada desde un fichero de
texto pasado como argumento (`java p5.Ferry fichero.txt`).
