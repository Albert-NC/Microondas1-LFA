package microondas1; // <--- PAQUETE CORREGIDO

import java.awt.Color;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.nio.file.Files;
import java.util.logging.Level;
import java.util.logging.Logger;
import java_cup.runtime.Symbol; // Importado porque Syntactic lo necesita
import javax.swing.JFileChooser;
import javax.swing.JOptionPane; 

/**
 * Interfaz de Analizador Léxico y Sintáctico para el Microondas.
 *
 * @author cazil
 */
public class frmMicroondas extends javax.swing.JFrame {

    /**
     * Crea un nuevo formulario frmMicroondas
     */
    public frmMicroondas() {
        initComponents();
        this.setTitle("Analizador Microondas");
    }

    // --- CÓDIGO GENERADO POR NETBEANS (NO MODIFICAR) ---
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea(); // Area de Codigo Fuente
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea2 = new javax.swing.JTextArea(); // Area de Resultado Léxico
        jScrollPane3 = new javax.swing.JScrollPane();
        jTextArea3 = new javax.swing.JTextArea(); // Area de Resultado Sintáctico
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        // --- Layout y Componentes ---
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(17, 141, 278, 382));

        jTextArea2.setColumns(20);
        jTextArea2.setRows(5);
        jScrollPane2.setViewportView(jTextArea2);

        jPanel1.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(355, 141, 261, 382));

        jTextArea3.setColumns(20);
        jTextArea3.setRows(5);
        jScrollPane3.setViewportView(jTextArea3);

        jPanel1.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(685, 141, 252, 382));

        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Seleccionar:");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(17, 49, 112, 26));

        // Botón SUBIR .txt
        jButton1.setText("SUBIR .txt");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(17, 93, -1, -1));

        // Botón Analizar Léxico
        jButton2.setText("Analizar Léxico:");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(355, 106, -1, -1));

        // Botón Analizar Sintáctico
        jButton3.setText("Analizar Sintáctico:");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(685, 106, -1, -1));

        jLabel2.setFont(new java.awt.Font("Noto Sans CJK JP", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("PROYECTO: ANALIZADOR LÉXICO Y SINTÁCTICO DE MICROONDAS");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, 30));

        // La imagen de fondo es específica de tu ruta, se mantiene tal cual
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondo1.jpg"))); 
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1050, 600));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1050, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 592, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>                          

    // ----------------------------------------------------------------------------------
    // LÓGICA DE ANALISIS SINTÁCTICO (jButton3ActionPerformed)
    // ----------------------------------------------------------------------------------
    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {                                        
        String cadena = jTextArea1.getText();
        
        jTextArea3.setText(""); // Limpiar área de resultados
        
        try {
            // CAMBIO CRÍTICO: Usamos LexerCup.java generado para inicializar Syntactic.
            LexerCup lexerSintactico = new LexerCup(new StringReader(cadena));
            
            // Usamos la clase Syntactic (tu Parser)
            Syntactic sintactico = new Syntactic(lexerSintactico); 
            
            sintactico.parse();
            jTextArea3.setText("✅ Análisis Sintáctico Exitoso: Código de microondas Válido.");
            jTextArea3.setForeground(Color.BLUE);
            
        } catch (Exception ex) {
            Symbol simbolo = null;
            
            // Intentamos obtener el símbolo de error para dar detalles
            try {
                // Hay que recrear el LexerCup y Syntactic en el try-catch para acceder a getS()
                LexerCup tempLexer = new LexerCup(new StringReader(cadena));
                Syntactic tempParser = new Syntactic(tempLexer);
                simbolo = tempParser.getS(); // Asumiendo que getS() existe en Syntactic.java
            } catch (Exception e) {
                 // Si falla la inicialización del parser, usamos la excepción original.
            }
            
            String errorMsg = "❌ ERROR SINTÁCTICO:\n";
            if (simbolo != null) {
                // Obtenemos la información de la ubicación y el valor del Symbol
                errorMsg += "Línea: " + (simbolo.left + 1) +
                            ", Columna: " + (simbolo.right + 1) +
                            "\nValor no esperado: '" + simbolo.value + "'";
            } else {
                errorMsg += "Error irrecuperable. Revise la consola del sistema (log).";
            }

            jTextArea3.setText(errorMsg);
            jTextArea3.setForeground(Color.RED);
            Logger.getLogger(frmMicroondas.class.getName()).log(Level.SEVERE, "Error Sintáctico", ex);
        }
    }                                       

    // ----------------------------------------------------------------------------------
    // LÓGICA DE ANALISIS LÉXICO (jButton2ActionPerformed)
    // ----------------------------------------------------------------------------------
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {                                        
        Reader reader;
        // NOTA: Si tu Lexer del carrito (entrada.jflex) se llamaba Lexer, úsalo. 
        // Si entradaCup.jflex genera LexerCup, usa LexerCup aquí. Mantenemos 'Lexer' por ahora.
        Lexer lexer; 
        
        String inputText = jTextArea1.getText();
        StringBuilder resultados = new StringBuilder();
        
        jTextArea2.setText(""); 

        try {
            reader = new StringReader(inputText);
            
            // ¡IMPORTANTE! Asumimos que el Lexer SIMPLE (no compatible con CUP) se llama Lexer
            lexer = new Lexer(reader); 
            
            while (true) {
                // El método yylex() devuelve el enum Tokens
                Tokens tokens = lexer.yylex(); 
                
                if (tokens == null) {
                    resultados.append("FIN DE ANÁLISIS");
                    jTextArea2.setText(resultados.toString());
                    return;
                }
                
                // --- Switch adaptado a los TOKENS del Microondas ---
                switch (tokens) {
                    // Mapeo de tokens a nombres de Lexema (asumiendo que Lexer.lexeme existe si es Lexer simple)
                    case ENCENDER: case APAGAR: case ABRIR: case CERRAR: 
                    case TIEMPO: case POTENCIA: case MODO: case COCINAR: 
                    case Start: case Finish: case PARENTESIS_A: case PARENTESIS_C: 
                    case P_COMA: case COMA: 
                        resultados.append("[").append(lexer.lexeme).append(":").append(tokens).append("]\n");
                        break;
                    case NUMERO:
                        resultados.append("[Número: ").append(lexer.lexeme).append("]\n");
                        break;
                    case CADENA:
                        resultados.append("[Cadena: ").append(lexer.lexeme).append("]\n");
                        break;
                    case ERROR:
                        resultados.append("<< ERROR LÉXICO: ").append(lexer.lexeme).append(" >>\n");
                        break;
                    default:
                        resultados.append("[Token: ").append(tokens).append("]\n");
                        break;
                }
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Ocurrió un error de I/O: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }                                       

    // ----------------------------------------------------------------------------------
    // LÓGICA DE CARGA DE ARCHIVO (jButton1ActionPerformed)
    // ----------------------------------------------------------------------------------
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {                                        
        File archivo;
        String texto;
        JFileChooser files = new JFileChooser();
        files.showOpenDialog(jPanel1);
        
        try {
            archivo = files.getSelectedFile();
            if (archivo == null) return; 
            
            texto = new String(Files.readAllBytes(archivo.toPath()));
            jTextArea1.setText(texto);
            jTextArea3.setText(""); 
            jTextArea2.setText("");

        } catch (FileNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "Archivo no encontrado.", "Error de archivo", JOptionPane.ERROR_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error al leer el archivo.", "Error de archivo", JOptionPane.ERROR_MESSAGE);
        } catch (NullPointerException ex) {
            System.out.println("No se seleccionó archivo.");
        }
    }                                       

    // ----------------------------------------------------------------------------------
    // MAIN y Variables de Componentes (Generado)
    // ----------------------------------------------------------------------------------
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmMicroondas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmMicroondas().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify                       
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextArea jTextArea2;
    private javax.swing.JTextArea jTextArea3;
    // End of variables declaration                     
}