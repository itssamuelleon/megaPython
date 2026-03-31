// Parte 1: Package and imports, copiados a Scanner.java

package main;

import java_cup.runtime.*; // Aquí viene el tipo Symbol
import compilerTools.Token;





%% // Parte 2: Options y macros (se definen cosas para usar en la siguiente sección de reglas)

%class Scanner
%type Token
%line
// %cup
%ignorecase // Solo para no distinguir entre mayúsculas y minúsculas
%column
%state STRING

// Código copiado a Scanner.java
%{
  private Token token(String lexema, String componenteLexico, int line, int column)
   {
    return new Token(lexema, componenteLexico, line+1, column+1);
   }
%}

    // Macros (regex)

    //  Un salto de línea es un \r, \n o \r\n dependiendo del SO  
    TerminadorLinea = \r|\n|\r\n
    Espacio     = {TerminadorLinea} | [ \t\f]
    Digitos = [0-9] // Digitos de mi compilador
    Letra   = [a-zA-Z] // Es bueno tener una macro para letra también por claridad


    Caracter = [^\r\n] //Todo lo que no sea \r\n
    Comentario = {ComentarioBloque} | {ComentarioLinea} | {ComentarioDocumentar}
    ContenidoComentario       = ( [^*] | \*+ [^/*] )*   /* lo que puede contener un comentario */

    ComentarioBloque   = "/*" [^*] ~"*/" | "/*" "*"+ "/" 
    ComentarioLinea     = "//" {Caracter}* {TerminadorLinea}?
    ComentarioDocumentar = "/**" {ContenidoComentario} "*"+ "/"

    NumeroEntero = ([+|-][1-9]{Digitos}*) | ({Digitos}+)
    PuntoFlotante = ([+|-]?{Digitos}+"."{Digitos}+) | ([+|-]?"."{Digitos}+)
    Identificador = ({Letra}|"_")({Letra}|{Digitos}|"_")*
    Cadena = "\""{Caracter}*"\""




%% // Parte 3: Reglas/keywords, usando las definiciones anteriores


  // ************************ Palabras reservadas ************************
      
      // Palabras reservadas atómicas
      // "var" {return token (yytext(),"tokenVar",yyline,yycolumn);}
      "nulo" {return token (yytext(),"tokenNulo",yyline,yycolumn);}
      "retornar" {return token (yytext(),"tokenRetornar",yyline,yycolumn);}
      "verdadero" {return token (yytext(),"tokenVerdadero",yyline,yycolumn);}
      "falso" {return token (yytext(),"tokenFalso",yyline,yycolumn);}

      // Tipos de datos
      "num" {return token (yytext(),"tokenNum",yyline,yycolumn);}
      "flot" {return token(yytext(),"tokenFlot",yyline,yycolumn);}
      "texto" {return token (yytext(),"tokenTexto",yyline,yycolumn);}
      // "letra" {return token (yytext(),"tokenLetra",yyline,yycolumn);}
      "logico" {return token (yytext(),"tokenLogico",yyline,yycolumn);}
      // "dato" {return token (yytext(),"tokenDato",yyline,yycolumn);}

      // Instrucciones de Entrada / Salida
      "escribir" {return token (yytext(),"tokenEscribir",yyline,yycolumn);}
      "escribirLinea" {return token (yytext(),"tokenEscribirLinea",yyline,yycolumn);}
      "leer" {return token (yytext(),"tokenLeer",yyline,yycolumn);}

      // Sentencias condicionales, selectivas e iterativas
      "si" {return token(yytext(),"tokenIf",yyline,yycolumn);}
      "si_no" {return token(yytext(),"tokenElseIf",yyline,yycolumn);}
      "final" {return token(yytext(),"tokenElse",yyline,yycolumn);}
      "elegir" {return token(yytext(),"tokenElegir",yyline,yycolumn);}
      "caso" {return token(yytext(),"tokenCaso",yyline,yycolumn);}
      "defecto" {return token(yytext(),"tokenDefecto",yyline,yycolumn);}
      "salir" {return token(yytext(),"tokenSalir",yyline,yycolumn);}
      "mientras" {return token(yytext(),"tokenMientras",yyline,yycolumn);}
      "para" {return token(yytext(),"tokenPara",yyline,yycolumn);}

// ************************ Fin palabras reservadas ************************



  // Signos de puntuación
  "," {return token(yytext(),"tokenComa",yyline,yycolumn);}
  ":" {return token(yytext(),"tokenDosPuntos",yyline,yycolumn);}
  ";" {return token(yytext(),"tokenPuntocoma",yyline,yycolumn);}

  // Signos de agrupación
  "(" {return token(yytext(),"tokenParentesisInicio",yyline,yycolumn);}
  ")" {return token(yytext(),"tokenParentesisFin",yyline,yycolumn);}
  "[" {return token(yytext(),"tokenCorcheteInicio",yyline,yycolumn);}
  "]" {return token(yytext(),"tokenCorcheteFin",yyline,yycolumn);}
  "{" {return token(yytext(),"tokenLlaveInicio",yyline,yycolumn);}
  "}" {return token(yytext(),"tokenLlaveFin",yyline,yycolumn);}

  // Operadores relacionales
  "<" {return token(yytext(),"tokenMenorQue",yyline,yycolumn);}
  "<=" {return token(yytext(),"tokenMenorIgualQue",yyline,yycolumn);}
  "==" {return token(yytext(),"tokenIgualQue",yyline,yycolumn);}
  ">=" {return token(yytext(),"tokenMayorIgualQue",yyline,yycolumn);}
  ">" {return token(yytext(),"tokenMayorQue",yyline,yycolumn);}
  "!=" {return token(yytext(),"tokenDiferenteDe",yyline,yycolumn);}

  // Operadores lógicos
  "yy" {return token(yytext(),"tokenAnd",yyline,yycolumn);}
  "oo" {return token(yytext(),"tokenOr",yyline,yycolumn);}
  "!" {return token(yytext(),"tokenNot",yyline,yycolumn);}

  // Operadores aritméticos
  "+" {return token(yytext(),"tokenMas",yyline,yycolumn);}
  "-" {return token(yytext(),"tokenMenos",yyline,yycolumn);}
  "*" {return token(yytext(),"tokenMultiplicacion",yyline,yycolumn);}
  "/" {return token(yytext(),"tokenDivision",yyline,yycolumn);}
  "%" {return token(yytext(),"tokenModulo",yyline,yycolumn);}
  
  // Operadores de asignación
  "=" {return token(yytext(),"tokenAsignacion",yyline,yycolumn);}
  "+=" {return token(yytext(),"tokenAsignacionSuma",yyline,yycolumn);}
  "-=" {return token(yytext(),"tokenAsignacionResta",yyline,yycolumn);}
  "*=" {return token(yytext(),"tokenAsignacionMultiplicacion",yyline,yycolumn);}
  "/=" {return token(yytext(),"tokenAsignacionDivision",yyline,yycolumn);}

  // Operadores unarios
  "++" {return token(yytext(),"tokenIncremento",yyline,yycolumn);}
  "--" {return token(yytext(),"tokenDecremento",yyline,yycolumn);}

  {PuntoFlotante} {return token(yytext(),"tokenPuntoFlotante",yyline,yycolumn);}
  {NumeroEntero} {return token(yytext(),"tokenNumeroEntero",yyline,yycolumn);}
  {Identificador} {return token(yytext(),"tokenIdentificador",yyline,yycolumn);}
  {Cadena} {return token(yytext(),"tokenCadena",yyline,yycolumn);}

  // Ya estaban en el codigo
  {Comentario}     {/* Ignorar */} //los comentarios solo se ingoraran
  {Espacio}  {/* Ignorar */} //el espacio en blanco solo se ingorara

  // Cualquier otra cosa
       .      {return token(yytext(),"ERROR",yyline,yycolumn);}                              
  


