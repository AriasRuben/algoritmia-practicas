package p6;

public class AlmacenajeContenedoresTiempos {

    public static void main(String[] args) {
        String[] ficheros = {
            "test00.txt", "test01.txt", "test02.txt", "test03.txt",
            "test04.txt", "test05.txt", "test06.txt", "test07.txt",
            "test08.txt", "test09.txt"
        };

        System.out.println("Medición de tiempos del Algoritmo de Vuelta Atrás:");
        System.out.println("--------------------------------------------------------------");

        for (String fichero : ficheros) {
            System.out.println("\nProcesando " + fichero + "...");
            long t1 = System.currentTimeMillis();
            
            try {
                String[] parametro = { fichero };
                AlmacenajeContenedores.main(parametro);
            } catch (Exception e) {
                System.out.println("Error o Fuera de Tiempo al procesar " + fichero);
            }
            
            long t2 = System.currentTimeMillis();
            System.out.println("-> Tiempo de ejecución para " + fichero + ": " + (t2 - t1) + " ms");
            System.out.println("--------------------------------------------------------------");
        }
        
        System.out.println("\nNota: Para tamaños grandes (ej. test04, test05, test08, test09), ");
    }
}