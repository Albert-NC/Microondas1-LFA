package microondas1;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Clase principal para el analizador del Microondas.
 * Mantiene la estructura de las tres funciones de generación/ejecución.
 * @author cazil
 */
public class Microondas1 {
    
    // --- Configuración de Archivos y Rutas ---
    
    // Nombres de Archivo para Microondas
    private static final String JFLEX_FILE_NAME_CUP = "entradaCup.jflex"; // Usamos el nombre 'entradaCup.jflex' para el Lexer con CUP
    private static final String JFLEX_FILE_NAME_SIMPLE = "entrada.jflex"; // Usamos el nombre 'entrada.jflex' para el Lexer simple
    private static final String CUP_FILE_NAME = "grammar.cup";     // Tu archivo de especificación Java Cup
    private static final String PARSER_CLASS_NAME = "Syntactic";   // Clase generada
    private static final String PARSER_FILE_NAME = PARSER_CLASS_NAME + ".java"; 
    
    private static final String PROJECT_ROOT_NAME = "microondas1"; 
    private static final String BASE_PATH = "/home/haunter/NetBeansProjects/" + PROJECT_ROOT_NAME + "/";
    private static final String SRC_PATH = BASE_PATH + "src/" + PROJECT_ROOT_NAME + "/"; 
    // -------------------------------------------------------------------

    public static void main(String[] args) throws Exception {
        // Debes descomentar lo que deseas ejecutar (generar o checkParser)
        checkParser(); 
        //generarLexer();
        //generar();
    }
    
    
    public static void checkParser(){
        // Inicia la ventana de la interfaz (frmMicroondas)
        frmMicroondas ventana = new frmMicroondas(); 
        ventana.setVisible(true);
    }
    
    /**
     * Función principal para generar Lexer, Syntactic y sym (similar a tu original).
     * Nota: Utiliza JFLEX_FILE_NAME_CUP para el Lexer compatible con CUP.
     */
    public static void generar() throws IOException, Exception {
        
        System.out.println("--- INICIANDO GENERACIÓN DE ANALIZADORES ---");
        
        // 1. GENERACIÓN LÉXICA (JFlex)
        // Se usa la ruta de tu archivo original de carrito que genera el Lexer compatible con CUP.
        String rutaJFlex = SRC_PATH + JFLEX_FILE_NAME_CUP; 
        File archivo;
        
        archivo = new File(rutaJFlex);
        JFlex.Main.generate(archivo);
        System.out.println("Fin lexico");
        
        // 2. GENERACIÓN SINTÁCTICA (Java Cup)
        String[] rutaSCup = {"-parser", PARSER_CLASS_NAME, SRC_PATH + CUP_FILE_NAME};
        java_cup.Main.main(rutaSCup);
        System.out.println("ruta---"); 

        // 3. MOVIMIENTO DE ARCHIVOS GENERADOS (sym.java)
        Path rutaSymDestino = Paths.get(SRC_PATH + "sym.java");
        if (Files.exists(rutaSymDestino)){
            Files.delete(rutaSymDestino); 
        }
        Files.move(
            Paths.get(BASE_PATH + "sym.java"),
            rutaSymDestino
        );
            
        // 4. MOVIMIENTO DE ARCHIVOS GENERADOS (Syntactic.java)
        Path rutaSinDestino = Paths.get(SRC_PATH + PARSER_FILE_NAME);
        if (Files.exists(rutaSinDestino)){
            Files.delete(rutaSinDestino); 
        }
        Files.move(
            Paths.get(BASE_PATH + PARSER_FILE_NAME),
            rutaSinDestino
        );
        
        System.out.println("✅ Generación y movimiento finalizados.");
    }
    
    /**
     * Función para generar únicamente el Lexer (usando el archivo Lexer simple, si existe).
     */
    public static void generarLexer(){
        // Esta función asume que tienes un archivo JFlex llamado 'entrada.jflex' para el Lexer simple.
        String ruta = SRC_PATH + JFLEX_FILE_NAME_SIMPLE;
        File archivo = new File(ruta);
        JFlex.Main.generate(archivo);
        System.out.println("Generación Léxica terminada.");
    }
}