package microondas1; // Cambia el nombre del paquete si es necesario

/**
 *
 * @author cazil
 */
public enum Tokens {
    // -------------------------------------------------------------------
    // 1. Comandos de Microondas (Basados en la imagen y la funcionalidad)
    // -------------------------------------------------------------------
    
    // Comandos de Estado y Operación
    ENCENDER,        // 'Encender'
    APAGAR,          // 'Apagar'
    ABRIR,           // 'Abrir'
    CERRAR,          // 'Cerrar'
    
    // Comandos de Configuración
    TIEMPO,          // 'Tiempo' (Para establecer la duración)
    POTENCIA,        // 'Potencia' (Para establecer el nivel)
    MODO,            // 'Modo' (Para usar programas preestablecidos como 'Descongelar')
    COCINAR,         // 'Cocinar' (Para iniciar un ciclo con parámetros, e.g., Cocinar(10, 50))
    
    // -------------------------------------------------------------------
    // 2. Valores y Literales
    // -------------------------------------------------------------------
    
    NUMERO,          // '#' (Cualquier cantidad numérica para tiempo o potencia)
    CADENA,          // (Podría ser el nombre de un modo, ej: "Descongelar")
    
    // -------------------------------------------------------------------
    // 3. Delimitadores y Puntuación (Generalmente se mantienen)
    // -------------------------------------------------------------------
    
    PARENTESIS_A,    // '('
    PARENTESIS_C,    // ')'
    P_COMA,          // ';'
    COMA,
    COMILLAS,        // ','
    
    // Nota: 'Comillas' no es estrictamente necesario si solo manejas números y palabras clave,
    // pero es útil si usas la CADENA.
    
    // -------------------------------------------------------------------
    // 4. Elementos de Control del Parser
    // -------------------------------------------------------------------
    
    Start,           // (Se usa a veces para indicar el inicio del archivo o programa)
    Finish,          // (Se usa a veces para indicar el fin del archivo o programa)
    ERROR            // Token para manejar cualquier secuencia de caracteres no reconocida
}