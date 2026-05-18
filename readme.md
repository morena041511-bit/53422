# Analizador Sintáctico e Intérprete de Metadatos (ANTLR4 + Node.js)

Este proyecto consiste en un analizador léxico, sintáctico e intérprete automático desarrollado en JavaScript sobre la plataforma Node.js utilizando ANTLR4, diseñado bajo las especificaciones gramaticales requeridas por la cátedra.

## Requisitos Previos
* Tener instalado Node.js en el sistema (versión v18 o superior recomendada).
* Tener instalado Java Runtime Environment (JRE) para la compilación de la gramática.

## Instalación de Dependencias
1. Descargue o clone este repositorio en su máquina local (cuyo nombre de repositorio público se corresponde con el legajo del alumno): `git clone https://github.com/morena041511-bit/53422
2. Abra una terminal (consola) ubicada exactamente en la carpeta raíz de este proyecto.
3. Ejecute el siguiente comando para instalar las librerías necesarias de ANTLR4: `npm install`

## Archivos de prueba
Para facilitar la corrección, se incluyen los cuatro archivos de texto solicitados (dos para cada caso):
* **correcto1.txt** e **correcto2.txt**: Contienen metadatos válidos (reconocimiento correcto).
* **incorrecto1.txt** e **incorrecto2.txt**: Contienen metadatos con errores forzados (reconocimiento incorrecto).

Para probar distintos archivos: Por defecto, el analizador busca un archivo si no se le pasan parámetros. Si desea probar los ejemplos provistos, ponga en la terminal el nombre del archivo correspondiente al ejecutar el comando (ej: `node index.js correcto1.txt` o `node index.js incorrecto1.txt`) y se ejecutará ese input automáticamente.

## Ejecución
Para ejecutar el programa se debe escribir en la terminal lo siguiente: `node index.js correcto2.txt`

Al ejecutarse, el programa realiza automáticamente las siguientes tareas en la terminal:
* **Validación Léxica/Sintáctica:** Informa explícitamente si la entrada es correcta o si contiene errores (indicando línea, columna y causa mediante el receptor de errores personalizado).
* **Tabla de Lexemas y Tokens:** Muestra la lista de cada token del lexer reconocido con su correspondiente lexema/texto literal.
* **Árbol Sintáctico (Texto):** Representa el árbol de análisis concreto en formato de texto plano estructurado (notación LISP de paréntesis nativa de ANTLR).
* **Objeto JSON e Interpretación:** Muestra el procesamiento final estructurado y formateado limpiamente en formato JSON a través de la ejecución dinámica del patrón *Visitor*.