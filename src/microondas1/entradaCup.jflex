package microondas1;
import java_cup.runtime.Symbol;

%%
%class LexerCup
%type java_cup.runtime.Symbol
%cup 
%full
%line
%char
%public

%{
    private Symbol symbol(int type, Object value){
        return new Symbol(type, yyline, yycolumn, value);
    }
    private Symbol symbol(int type){
        return new Symbol(type, yyline, yycolumn);
    }
%}

L=[a-zA-Z_]
D=[0-9]
espacio=[ \t\r\n]+

%% 

{espacio} {/*Ignore*/}
( "//"(.)* ) {/*Ignore*/}

( Start ) {return new Symbol(sym.Start, yychar, yyline, yytext());}
( Finish ) {return new Symbol(sym.Finish, yychar, yyline, yytext());}
( Encender ) {return new Symbol(sym.ENCENDER, yychar, yyline, yytext());}
( Apagar ) {return new Symbol(sym.APAGAR, yychar, yyline, yytext());}
( Abrir ) {return new Symbol(sym.ABRIR, yychar, yyline, yytext());}
( Cerrar ) {return new Symbol(sym.CERRAR, yychar, yyline, yytext());}
( Tiempo ) {return new Symbol(sym.TIEMPO, yychar, yyline, yytext());}
( Potencia ) {return new Symbol(sym.POTENCIA, yychar, yyline, yytext());}
( Modo ) {return new Symbol(sym.MODO, yychar, yyline, yytext());}
( Cocinar ) {return new Symbol(sym.COCINAR, yychar, yyline, yytext());}

( "\"" ) {return new Symbol(sym.COMILLAS, yychar, yyline, yytext());} 
( "(" ) {return new Symbol(sym.PARENTESIS_A, yychar, yyline, yytext());}
( ")" ) {return new Symbol(sym.PARENTESIS_C, yychar, yyline, yytext());}
( "," ) {return new Symbol(sym.COMA, yychar, yyline, yytext());}
( ";" ) {return new Symbol(sym.P_COMA, yychar, yyline, yytext());}

{L}({L}|{D})* {return new Symbol(sym.CADENA, yychar, yyline, yytext());}
"-"{D}+|{D}+ {return new Symbol(sym.NUMERO, yychar, yyline, yytext());}

. {return new Symbol(sym.ERROR, yychar, yyline, yytext());}