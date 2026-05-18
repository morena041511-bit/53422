grammar Metadata;

// --- REGLAS DEL PARSER (Sintaxis) ---
metadata     : campo* EOF ;

campo        : nombreCampo ':' valorCampo finCampo ;

nombreCampo  : 'nombre' | 'tipo' | 'tamaño' | 'creado' | 'modificado' | 'autor' | 'descripcion' | 'etiquetas' ;

valorCampo   : FECHA | NUMERO | TEXTO_CON_ESPACIOS | PALABRA | listaTextos ;

listaTextos  : '[' PALABRA (',' PALABRA)* ']' ;

finCampo     : ';' ;


// --- REGLAS DEL LEXER (Tokens) ---

// Fechas: AAAA-MM-DD o AAAA-MM-DD HH:MM o AAAA-MM-DD HH:MM:SS
FECHA        : [0-9][0-9][0-9][0-9] '-' [0-9][0-9] '-' [0-9][0-9] 
               ( ' ' [0-9][0-9] ':' [0-9][0-9] ( ':' [0-9][0-9] )? )? ;

NUMERO       : [0-9]+ ;

// Para textos largos que van en descripciones (acepta letras, números, espacios, guiones, etc.)
// El guion (-) se mueve al final del conjunto para evitar advertencias de rango
TEXTO_CON_ESPACIOS : '"' [a-zA-Z0-9_áéíóúÁÉÍÓÚñÑ \t.-]+ '"' ;

// Identificadores simples (sin espacios) para nombres, autores, tipos, elementos de listas...
PALABRA      : [a-zA-Z0-9_áéíóúÁÉÍÓÚñÑ-]+ ;

// Ignorar espacios en blanco y saltos de línea entre tokens estructurados
WS           : [ \t\r\n]+ -> skip ;