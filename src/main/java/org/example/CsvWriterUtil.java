package org.example;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/**
 * Clase de utilidad para escribir datos de objetos (Producto) a un archivo CSV
 * utilizando la librería Apache Commons CSV.
 */
public class CsvWriterUtil {

    /**
     * Escribe una lista de productos en un archivo CSV.
     * Configura el formato CSV (usando la coma como delimitador) y los encabezados.
     * @param productos La lista de objetos Producto a escribir.
     * @param filePath La ruta completa del archivo CSV de salida.
     * @throws IOException Si ocurre un error de escritura o acceso al archivo.
     */
    public void writeProductsToCsv(List<Producto> productos, String filePath) throws IOException {

        // 1. Definir los encabezados (headers) del CSV
        String[] headers = {"ID", "NOMBRE", "PRECIO"};

        // 2. Usar try-with-resources para asegurar que el escritor se cierre automáticamente
        try (
                // A. Abrir el archivo de destino con FileWriter
                FileWriter fileWriter = new FileWriter(filePath);

                // B. Crear el CSVPrinter para darle formato. Usamos DEFAULT y añadimos encabezados.
                CSVPrinter csvPrinter = new CSVPrinter(fileWriter,
                        CSVFormat.DEFAULT.withHeader(headers))
        ) {
            // 3. Recorrer la lista de productos
            for (Producto p : productos) {

                // 4. Escribir un registro (una fila) usando los getters del Producto
                csvPrinter.printRecord(
                        p.getId(),
                        p.getNombre(),
                        p.getPrecio()
                );
            }

            // Asegura que los datos se escriban al archivo inmediatamente
            csvPrinter.flush();

        } catch (IOException e) {
            // Manejo de excepción de escritura/acceso.
            System.err.println("ERROR al escribir el archivo CSV: " + e.getMessage());
            throw e;
        }
    }
}