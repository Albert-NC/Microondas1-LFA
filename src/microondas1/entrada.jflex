// SECCIÓN 1: Código de Usuario (Java code at the top of the file)
package microondas1;
import static microondas1.Tokens.*; 

%%
// SECCIÓN 2: Opciones y Definiciones
%class Lexer
%type Tokens
%public
%unicode
%line
%column

%{
    // Declaración de variables dentro de la clase Lexer
    public String lexeme; 
%}

L=[a-zA-Z_]
D=[0-9]
espacio=[ \t\r\n]+

%% 
// SECCIÓN 3: Reglas Léxicas

{espacio}           {/* ignore */}
"//".* {/* ignore comentarios */}

// --- Palabras Clave ---
"Start"             {lexeme = yytext(); return Start;}
"Finish"            {lexeme = yytext(); return Finish;}
"Encender"          {lexeme = yytext(); return ENCENDER;}
"Apagar"            {lexeme = yytext(); return APAGAR;}
"Abrir"             {lexeme = yytext(); return ABRIR;}
"Cerrar"            {lexeme = yytext(); return CERRAR;}
"Tiempo"            {lexeme = yytext(); return TIEMPO;}
"Potencia"          {lexeme = yytext(); return POTENCIA;}
"Modo"              {lexeme = yytext(); return MODO;}
"Cocinar"           {lexeme = yytext(); return COCINAR;}


// --- Delimitadores ---
"("                 {lexeme=yytext(); return PARENTESIS_A;}
")"                 {lexeme=yytext(); return PARENTESIS_C;}
";"                 {lexeme=yytext(); return P_COMA;}
","                 {lexeme=yytext(); return COMA;}
"\""                {lexeme=yytext(); return CADENA;} 


// --- Literales ---
{L}({L}|{D})* {lexeme=yytext(); return CADENA;} 
{D}+                {lexeme=yytext(); return NUMERO;}
("-" {D}+)          {lexeme=yytext(); return NUMERO;}

// --- Manejo de Errores ---
.                   {return ERROR;}