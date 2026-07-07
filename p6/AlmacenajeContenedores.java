package p6;

import java.util.List;

public class AlmacenajeContenedores {

    // =========================================================================
    // ATRIBUTOS DE LA CLASE
    // =========================================================================
    private int capacidadMaxima; //limite de la bascula
    private int n; // Número total de objetos
    private int[] objetos; // Array con los pesos de los objetos

    private int[] asignacionActual; // La "libreta" temporal
    private int[] espacioOcupadoContenedor; // La "báscula" de cada contenedor temporal

    private int[] mejorAsignacion; // La mejor "libreta" encontrada
    private int minContenedoresUsados; // El récord actual (k)

    // =========================================================================
    // CONSTRUCTOR
    // =========================================================================
    public AlmacenajeContenedores(int capacity, List<Integer> sizes) {
        this.capacidadMaxima = capacity;
        this.n = sizes.size();
        
        // Pasamos la lista a un array normal de enteros para mayor comodidad
        this.objetos = new int[n];
        for (int i = 0; i < n; i++) {
            this.objetos[i] = sizes.get(i);
        }

        // Inicializamos las estructuras de Backtracking
        this.asignacionActual = new int[n];
        this.mejorAsignacion = new int[n];
        this.espacioOcupadoContenedor = new int[n]; // Como máximo abriremos 'n' contenedores
        
        // Ponemos el récord en el peor caso posible (abrir un contenedor para cada objeto)
        this.minContenedoresUsados = n + 1; 
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Uso: java p6.AlmacenajeContenedores <fichero.txt>");
            return;
        }

        try {
            Scanner sc = new Scanner(new File(args[0]));
            int cap = 0;
            if (sc.hasNextInt()) {
                cap = sc.nextInt(); // Lee la capacidad (primera línea) [cite: 29]
            }

            List<Integer> listaObjetos = new ArrayList<>();
            while (sc.hasNextInt()) {
                listaObjetos.add(sc.nextInt()); // Lee los objetos (segunda línea) [cite: 30]
            }
            sc.close();

            // Instanciar y resolver
            AlmacenajeContenedores problema = new AlmacenajeContenedores(cap, listaObjetos);
            problema.backtracking();
            problema.printSolution();

        } catch (FileNotFoundException e) {
            System.out.println("Error: Fichero no encontrado en la ruta -> " + args[0]);
            System.exit(1);
        }
    }

    // =========================================================================
    // IMPRIMIR DATOS INICIALES
    // =========================================================================
    public void printData() {
        System.out.println("Capacidad máxima del contenedor: " + capacidadMaxima);
        System.out.print("Pesos de los objetos: ");
        for (int peso : objetos) {
            System.out.print(peso + " ");
        }
        System.out.println();
    }

    // =========================================================================
    // DISPARADOR DEL ALGORITMO
    // =========================================================================
    public void backtracking() {
        // Empezamos con el objeto 0, y con 0 contenedores abiertos
        backtrack(0, 0);
    }

    // =========================================================================
    // EL CORAZÓN DEL BACKTRACKING
    // =========================================================================
    private void backtrack(int indiceObjeto, int contenedoresAbiertos) {
        
        // 1. PODA: Si ya hemos abierto los mismos o más contenedores que nuestro récord
        // ¡No seguimos por aquí! Este camino no puede mejorar lo que ya tenemos.
        if (contenedoresAbiertos >= minContenedoresUsados) {
            return;
        }

        // 2. CASO BASE: Si hemos conseguido asignar el último objeto
        if (indiceObjeto == n) {
            // Actualizamos el récord
            minContenedoresUsados = contenedoresAbiertos;
            // Guardamos esta asignación como la nueva mejor
            for (int i = 0; i < n; i++) {
                mejorAsignacion[i] = asignacionActual[i];
            }
            return;
        }

        // 3. RAMIFICACIÓN: Probamos a meter el objeto en los contenedores abiertos, 
        // más UN contenedor nuevo vacío (por si no cabe en los anteriores)

        for (int j = 0; j <= contenedoresAbiertos; j++) { // la j ES EL CONTENEDOR
            
            //espacioOcupadoContenedor[j] sabe cuanto pesa tiene dentro el contenedor j
            //objetos[indiceObjeto] sabe cuanto pesa el objeto evaluado
            //entonces si la suma de los pesos, no supera la capacidad maxima de la bascula entramos

            if (espacioOcupadoContenedor[j] + objetos[indiceObjeto] <= capacidadMaxima) {
                
                // --- HACER ---
                asignacionActual[indiceObjeto] = j;     //asignacionActual[indiceObjeto] esto devuelve un contendor, por eso igualamos a j
                                                        //basicamente, el objeto indiceObjeto lo etemos en el contendor j
                espacioOcupadoContenedor[j] += objetos[indiceObjeto];
                
                // Si 'j' es igual al número de contenedores abiertos, significa que
                // acabamos de usar un contenedor totalmente nuevo, así que sumamos 1.
                int nuevosAbiertos = contenedoresAbiertos;
                if (j == contenedoresAbiertos) {
                    nuevosAbiertos++;
                }

                // --- RECURSIÓN ---
                backtrack(indiceObjeto + 1, nuevosAbiertos);

                // --- DESHACER ---
                espacioOcupadoContenedor[j] -= objetos[indiceObjeto];
            }
        }
    }

    // =========================================================================
    // RESULTADO PARA EL TEST
    // =========================================================================
    public int getBinsNeededSolution() {
        return minContenedoresUsados;
    }

    // =========================================================================
    // VISUALIZAR SOLUCIÓN
    // =========================================================================
    public void printSolution() {
        System.out.println("\nMejor asignación encontrada usando " + minContenedoresUsados + " contenedores:");
        for (int i = 0; i < n; i++) {
            System.out.println("Objeto " + i + " (peso " + objetos[i] + ") -> Metido en el contenedor " + mejorAsignacion[i]);
        }
        System.out.println("--------------------------------------------------");
    }
}