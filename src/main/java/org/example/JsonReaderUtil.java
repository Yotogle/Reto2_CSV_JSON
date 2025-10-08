package org.example;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase de utilidad para manejar la lectura y el parsing de archivos JSON
 * utilizando la librería Gson.
 */
public class JsonReaderUtil {

    /**
     * Lee el contenido de un archivo JSON y lo parsea a una lista de objetos Producto.
     * Esta función maneja excepciones de archivo no encontrado y errores de formato JSON.
     *
     * @param filePath La ruta completa del archivo JSON a leer.
     * @return Una lista de objetos Producto si la lectura es exitosa; una lista vacía en caso de error.
     */
    public List<Producto> readJsonFile(String filePath) {
        // Inicializa Gson
        Gson gson = new Gson();
        // Define el tipo de dato de destino (una lista de objetos Producto)
        Type productListType = new TypeToken<ArrayList<Producto>>(){}.getType();

        try {
            // 1. Abrir el archivo
            FileReader reader = new FileReader(filePath);

            // 2. Parsear el contenido
            List<Producto> productos = gson.fromJson(reader, productListType);

            // Devuelve la lista si no es nula
            return productos != null ? productos : new ArrayList<>();

        } catch (FileNotFoundException e) {
            // Manejo de excepción: Si el archivo no existe
            System.err.println("ERROR: Archivo JSON no encontrado en la ruta: " + filePath);
            return new ArrayList<>();

        } catch (JsonSyntaxException e) {
            // Manejo de excepción: Si el formato JSON es incorrecto
            System.err.println("ERROR: El archivo JSON tiene un formato inválido: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}