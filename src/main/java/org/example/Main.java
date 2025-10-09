    package org.example;

import java.io.IOException;
import java.util.List;

public class Main {
    /**
     * Punto de entrada principal para el programa de conversión JSON a CSV.
     * Recibe los archivos de entrada/salida como argumentos de línea de comandos.
     *
     * @param args Array de Strings que debe contener [ruta_json_entrada] [ruta_csv_salida].
     */

    public static void main(String[] args) {
        //1. verificar si hay exactamente dos argumentos
        if (args.length != 2){
            System.out.println("ERROR: Se requieren dos argumentos (ruta JSON de entrada y ruta CSV de salida).");
            System.out.println("Uso: java -jar tuprograma.jar <ruta_json_entrada> <ruta_csv_salida>");
            return; //detiene la ejecución del programa si la entrada es incorrecta
        }
        //Asignacion de variables desde los argumentos
        String jsonInputPath = args[0];
        String csvOutPath = args[1];


        // Inicializar las utilidades
        JsonReaderUtil jsonReader = new JsonReaderUtil();
        CsvWriterUtil csvWriter = new CsvWriterUtil();

        System.out.println("--- INICIO DEL PROCESO DE CONVERSIÓN ---");

        try {
            // 2. LECTURA: Llamar la función de lectura JSON
            List<Producto> productos = jsonReader.readJsonFile(jsonInputPath);

            // 3. VERIFICACIÓN: Comprobar si se obtuvieron datos
            if (!productos.isEmpty()) {
                System.out.println("✅ JSON leído con éxito. Se encontraron " + productos.size() + " productos.");

                // 4. ESCRITURA: Llamar la función de escritura CSV
                csvWriter.writeProductsToCsv(productos, csvOutPath);
                System.out.println("✅ CSV escrito con éxito. Archivo creado: " + csvOutPath);

            } else {
                System.out.println("⚠️ No se pudieron leer los datos del JSON. Verifique la consola de errores.");
            }

        } catch (IOException e) {
            System.err.println("❌ Fallo crítico en el flujo de trabajo: " + e.getMessage());
        }

        System.out.println("--- PROCESO FINALIZADO ---");
    }
}