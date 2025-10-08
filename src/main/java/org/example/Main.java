package org.example;

import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Rutas de archivo
        // Nota: Asume que productos.json y productos_salida.csv están en la raíz del proyecto
        final String JSON_INPUT_PATH = "productos.json";
        final String CSV_OUTPUT_PATH = "productos_salida.csv";

        // Inicializar las utilidades
        JsonReaderUtil jsonReader = new JsonReaderUtil();
        CsvWriterUtil csvWriter = new CsvWriterUtil();

        System.out.println("--- INICIO DEL PROCESO DE CONVERSIÓN ---");

        try {
            // 1. LECTURA
            List<Producto> productos = jsonReader.readJsonFile(JSON_INPUT_PATH);

            // 2. VERIFICACIÓN
            if (!productos.isEmpty()) {
                System.out.println("✅ JSON leído con éxito. Se encontraron " + productos.size() + " productos.");

                // 3. ESCRITURA
                csvWriter.writeProductsToCsv(productos, CSV_OUTPUT_PATH);
                System.out.println("✅ CSV escrito con éxito. Archivo creado: " + CSV_OUTPUT_PATH);

            } else {
                System.out.println("⚠️ No se pudieron leer los datos del JSON. Verifique la consola de errores.");
            }

        } catch (IOException e) {
            System.err.println("❌ Fallo crítico en el flujo de trabajo: " + e.getMessage());
        }

        System.out.println("--- PROCESO FINALIZADO ---");
    }
}