

import java.util.List;

public class Ferry {

    // ========================================================================
    // ATRIBUTOS DE LA CLASE 
    // ========================================================================
    private int L; //longitud del carril
    private List<Integer> vehiculos; //lista de vehiculos
    private boolean[][] dp; //matriz que se pregunta si pa i vehiculos caben dejando p metros en babor
    private int k; // Número máximo de vehículos que caben

    // =========================================================================
    //  CONSTRUCTOR 
    // =========================================================================
    public Ferry(int length, List<Integer> vehicles) {
        this.L = length;
        this.vehiculos = vehicles;
        this.k = 0;
    }

    // =========================================================================
    //  IMPRIMIR DATOS 
    // =========================================================================
    public void printData() {
        System.out.println("Longitud del carril (L): " + L);
        System.out.println("Vehículos: " + vehiculos);
    }
    
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Error: Falta la ruta del fichero de entrada.");
            System.out.println("Uso: java p5.Ferry <fichero.txt>");
            return; // Corta la ejecución si el profe no le pasa el argumento
        }

        String ruta = args[0]; // Coge el nombre del fichero directamente de la consola

        try {
            java.util.Scanner sc = new java.util.Scanner(new java.io.File(ruta));
            
            if (sc.hasNextInt()) {
                int carrilL = sc.nextInt(); // Lee la longitud L
                java.util.List<Integer> listaCoches = new java.util.ArrayList<>();
                
                while (sc.hasNextInt()) {
                    listaCoches.add(sc.nextInt()); // Lee los vehículos
                }
                sc.close();

                // Arranca tu programa original
                Ferry problema = new Ferry(carrilL, listaCoches);
                problema.run();
                problema.printPossibleAssignation();
            }
        } catch (Exception e) {
            System.out.println("Error leyendo el fichero: " + e.getMessage());
        }
    }

    // =========================================================================
    // FASE 1: LLENAR MATRIZ  SIEMPRE que la regla cambie la FÍSICA del barco o las
    //  NORMAS de quién puede entrar. Si afecta a si el coche cabe o no cabe, se toca la Fase 1.
    // =========================================================================
    public void run() {
        int n = vehiculos.size();
        if (n == 0) return;

        dp = new boolean[n + 1][L + 1]; 
        dp[0][0] = true; // Caso base
        int sumaTotal = 0;

        for (int i = 1; i <= n; i++) { //la i es el numero actual, el numero de coche que intenatmos meter del 1 a n
            int v = vehiculos.get(i - 1); //la longitud del coche i
            sumaTotal += v; //la suma de metros de todos los coches que han entrado hasta ahora.
            boolean algunCocheCabe = false;

            for (int p = 0; p <= L; p++) { //la p son los metros en babor, los metros totales que ya estan ocupados en carril izquierdo
                if (dp[i - 1][p]) { 
                    // OPCION 1: BABOR
                    if (p + v <= L) { //si los metros de babor y la longitud del coche entran en el carril
                        dp[i][p + v] = true;
                        algunCocheCabe = true;
                    }

                    // OPCION 2: ESTRIBOR
                    if (sumaTotal - p <= L) { //sumatotal - p son los metros en estribor, los que no estan en babor estan si o si en estribor
                        dp[i][p] = true;
                        algunCocheCabe = true;
                    }
                }
            }

            if (!algunCocheCabe) break; 
            k = i;  //recordar que la k es el ultimo vehiculo que entro.
        }
    }

    
    public int getMaximumNumberOfVehicles() {
        return k;
    }

    // =========================================================================
    //  VISUALIZAR
    // =========================================================================
    public void printSolutionTable() {
        if (k == 0) return;
        System.out.println("\nTabla con los cálculos realizados:");
        System.out.print("V/L\t");
        for (int p = 0; p <= L; p++) System.out.print(p + "\t");
        System.out.println();
        for (int i = 0; i <= k; i++) {
            System.out.print(i + "\t");
            for (int p = 0; p <= L; p++) {
                System.out.print((dp[i][p] ? "T" : "F") + "\t");
            }
            System.out.println();
        }
    }

    // =========================================================================
    //  FASE 2: RECONSTRUCCIÓN volver hacia atras: SIEMPRE que las reglas de entrada sean normales, 
    // pero se nos pida CONTAR COSAS o CALCULAR DINERO basándose en cómo han quedado aparcados.
    // =========================================================================
    public void printPossibleAssignation() {
        if (k == 0) {
            System.out.println("No cabe ningún vehículo.");
            return;
        }

        String[] asignacion = new String[k]; //Un array de palabras donde vamos apuntando: "el coche 1 a babor", "el 2 a estribor"
        int pBaborActual = -1;

        // 1. Buscar inicio en la última fila válida
        for (int p = 0; p <= L; p++) {
            if (dp[k][p]) {             // la k Es la fila por la que empezamos a buscar. Si entraron 4 coches, empezamos en la fila 4.
                pBaborActual = p;       // pBaborActual Son los metros exactos que hay ocupados en babor en este momento. 
                                        // Lo usamos para saber en qué columna de la matriz estamos
                break;
            }
        }

        // 2. Rastrear hacia atrás
        for (int i = k; i > 0; i--) { // i es el coche que investigamos, Empezamos por el último coche y acabamos en el primero.
            int v = vehiculos.get(i - 1); //vuelve a ser la longitud del coche, Cuánto mide el coche i que estamos investigando.

            if (pBaborActual >= v && dp[i - 1][pBaborActual - v]) { //Si le quitamos a babor el peso de este coche.
                                                                        // ¿la matriz dice que ese estado anterior era posible (true)?
                asignacion[i - 1] = "babor";
                pBaborActual -= v;
            } else {
                asignacion[i - 1] = "estribor";
            }
        }

        // 3. Imprimir el desglose
        int checkBabor = 0;
        int checkEstribor = 0;
        System.out.println("\nPosible asignación:");
        for (int i = 0; i < k; i++) {
            int v = vehiculos.get(i);
            System.out.println("Vehículo " + (i + 1) + " (longitud " + v + ") a " + asignacion[i] + ".");
            if (asignacion[i].equals("babor")) checkBabor += v;
            else checkEstribor += v;
        }
        System.out.println("Ocupación final: Babor " + checkBabor + "m / Estribor " + checkEstribor + "m (válido <=" + L + ").");
    }
}