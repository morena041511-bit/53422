import fs from 'fs';
import antlr4 from 'antlr4';
import MetadataLexer from './generated/MetadataLexer.js';
import MetadataParser from './generated/MetadataParser.js';
import MetadataVisitor from './generated/MetadataVisitor.js';

// ============================================================================
// 1. RECEPTOR DE ERRORES PERSONALIZADO (Punto 1)
// ============================================================================
class CustomErrorListener extends antlr4.error.ErrorListener {
    constructor() {
        super();
        this.errors = [];
    }

    syntaxError(recognizer, offendingSymbol, line, column, msg, e) {
        this.errors.push(`Línea ${line}:${column} - Error: ${msg}`);
    }
}

// ============================================================================
// 4. INTÉRPRETE PERSONALIZADO (Punto 4) - CORREGIDO
// ============================================================================
class CustomMetadataVisitor extends MetadataVisitor {
    constructor() {
        super();
        this.metadataResult = {}; 
    } 
    
    visitMetadata(ctx) {
        this.visitChildren(ctx);
        return this.metadataResult;
    }

    visitCampo(ctx) {
        const key = ctx.nombreCampo().getText();
        const value = this.visit(ctx.valorCampo());
        this.metadataResult[key] = value;
        return null;
    }

    visitValorCampo(ctx) {
        // Evaluamos los nuevos tokens y reglas de la gramática optimizada
        if (ctx.PALABRA()) {
            return ctx.PALABRA().getText();
        }
        if (ctx.NUMERO()) {
            return parseInt(ctx.NUMERO().getText(), 10);
        }
        if (ctx.FECHA()) {
            return ctx.FECHA().getText();
        }
        if (ctx.TEXTO_CON_ESPACIOS()) {
            // Le quitamos las comillas dobles externas ("") para que quede el texto limpio
            const textoConComillas = ctx.TEXTO_CON_ESPACIOS().getText();
            return textoConComillas.substring(1, textoConComillas.length - 1);
        }
        if (ctx.listaTextos()) {
            return this.visit(ctx.listaTextos());
        }
        return null;
    }

    visitListaTextos(ctx) {
        // En la lista ahora usamos el token PALABRA en vez de TEXTO
        const palabrasTokens = ctx.PALABRA();
        
        if (Array.isArray(palabrasTokens)) {
            return palabrasTokens.map(token => token.getText());
        } else if (palabrasTokens) {
            return [palabrasTokens.getText()];
        }
        
        return [];
    }
}

// ============================================================================
// FUNCIÓN PRINCIPAL
// ============================================================================
async function main() {
    let input;
    
    // Toma el archivo que le pases por consola (ej: node index.js correcto1.txt)
    // Si no ponés nada, busca 'input.txt' por defecto
    const archivoEntrada = process.argv[2] || 'input.txt';

    try {
        input = fs.readFileSync(archivoEntrada, 'utf8');
        console.log(`\n==========================================`);
        console.log(` Leyendo archivo: ${archivoEntrada}`);
        console.log(`==========================================`);
    } catch (err) {
        console.error(`\nError: No se pudo abrir el archivo "${archivoEntrada}". Asegurate de que exista en esta carpeta.`);
        process.exit(1);
    }

    // Procesamiento con ANTLR4
    let inputStream = new antlr4.CharStream(input);
    let lexer = new MetadataLexer(inputStream);
    let tokenStream = new antlr4.CommonTokenStream(lexer);
    let parser = new MetadataParser(tokenStream);
    
    // Conectamos tu detector de errores personalizado
    const errorListener = new CustomErrorListener();
    parser.removeErrorListeners(); 
    parser.addErrorListener(errorListener);

    // Ejecutamos la regla inicial de tu gramática Metadata.g4
    let tree = parser.metadata();
    
    // Verificación de errores sintácticos acumulados
    if (errorListener.errors.length > 0) {
        console.error("\n❌ Se encontraron errores de sintaxis en la entrada:");
        errorListener.errors.forEach(err => console.error(`  > ${err}`));
    } 
    else {
        console.log("\n✅ Entrada válida sintácticamente.");
        
       // ====================================================================
        // 1. MOSTRAR LISTA DE TOKENS PROCESADOS (CORREGIDO)
        // ====================================================================
        console.log("\n🎟️  [Tokens del Lexer]:");
        tokenStream.fill();
        tokenStream.tokens.forEach(token => {
            // Usamos directamente el mapa simbólico del parser o lexer que es más seguro
            const nombreToken = parser.literalNames[token.type] || parser.symbolicNames[token.type];
            
            if (nombreToken !== 'EOF' && token.type !== -1) {
                console.log(`  Token: ${String(nombreToken).padEnd(20)} -> Texto: "${token.text}"`);
            }
        });

        // ====================================================================
        // 2. MOSTRAR ÁRBOL SINTÁCTICO (Formato Texto ANTLR)
        // ====================================================================
        console.log("\n🌳 [Árbol Sintáctico (String)]: ");
        console.log(`  ${tree.toStringTree(parser.ruleNames, parser)}`);

        // ====================================================================
        // 3. RESULTADO DEL INTÉRPRETE (Visitor)
        // ====================================================================
        const visitor = new CustomMetadataVisitor();
        const resultadoEstructurado = visitor.visit(tree);   

        console.log("\n📁 [Resultado del Intérprete - JSON Generado]:");
        console.log(JSON.stringify(resultadoEstructurado, null, 2));
    }
}

// Ejecuta la aplicación
main();