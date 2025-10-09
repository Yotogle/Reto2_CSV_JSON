package org.example;

// Dependencias utilizadas pra hacer las pruebas
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Clase de prueba para JsonReaderUtil.
 * Para ejecutar estas pruebas, se necesita un archivo productos.json
 * en la raiz del proyecto para simular la entrada de datos
 */

public class JsonReaderUtilTest {
  private final JsonReaderUtil reader = new JsonReaderUtil();
  private static  final String VALID_PATH = "productos.json";
  private static final String INVALID_PATH = "archivo_no_existe.json";

  @Test
    void testReadValidFile_ReturnsCorrectSeize(){
      //verifica que el archivo json este en la raiz del proyecto
      List<Producto> productos = reader.readJsonFile(VALID_PATH);

      //1. verifica que la lista no sea nula
      assertNotNull(productos, "La lista de productos no debe ser nula.");

      //2. Verificar que se leyeron los productos (en este caso 5 por el array de productos)
      assertEquals(5, productos.size());
  }

  @Test
    void testReadInvalidPath_ReturnsEmptyList(){
      // Simula el escenario donde el archivo no existe

      List<Producto> productos = reader.readJsonFile(INVALID_PATH);

      //1. Verificar que la list de producto no es nula
      assertNotNull(productos, "La lista de productos no debe ser nula");

      //2. Verificar que la lista esta vacia (escenario en el que se falla)
      assertTrue(productos.isEmpty());
  }
}
