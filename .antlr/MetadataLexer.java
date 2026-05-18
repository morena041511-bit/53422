// Generated from c:/Users/moren/OneDrive/Desktop/ejemplo/Metadata.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class MetadataLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		NOMBRE=1, TIPO=2, TAMANIO=3, CREADO=4, MODIFICADO=5, AUTOR=6, DESCRIPCION=7, 
		ETIQUETAS=8, COLON=9, SEMICOLON=10, LBRACK=11, RBRACK=12, COMMA=13, FECHA=14, 
		NUMERO=15, TEXTO_GENERICO=16, WS=17;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"NOMBRE", "TIPO", "TAMANIO", "CREADO", "MODIFICADO", "AUTOR", "DESCRIPCION", 
			"ETIQUETAS", "COLON", "SEMICOLON", "LBRACK", "RBRACK", "COMMA", "FECHA", 
			"NUMERO", "TEXTO_GENERICO", "CARACTER", "LETRA", "DIGITO", "WS"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'nombre'", "'tipo'", "'tama\\u00F1o'", "'creado'", "'modificado'", 
			"'autor'", "'descripcion'", "'etiquetas'", "':'", "';'", "'['", "']'", 
			"','"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "NOMBRE", "TIPO", "TAMANIO", "CREADO", "MODIFICADO", "AUTOR", "DESCRIPCION", 
			"ETIQUETAS", "COLON", "SEMICOLON", "LBRACK", "RBRACK", "COMMA", "FECHA", 
			"NUMERO", "TEXTO_GENERICO", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}


	public MetadataLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "Metadata.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\u0011\u00a6\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002"+
		"\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002"+
		"\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002"+
		"\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002"+
		"\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e"+
		"\u0002\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011"+
		"\u0002\u0012\u0007\u0012\u0002\u0013\u0007\u0013\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\t\u0001\t\u0001"+
		"\n\u0001\n\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0003"+
		"\r\u0089\b\r\u0003\r\u008b\b\r\u0001\u000e\u0004\u000e\u008e\b\u000e\u000b"+
		"\u000e\f\u000e\u008f\u0001\u000f\u0004\u000f\u0093\b\u000f\u000b\u000f"+
		"\f\u000f\u0094\u0001\u0010\u0001\u0010\u0001\u0010\u0003\u0010\u009a\b"+
		"\u0010\u0001\u0011\u0001\u0011\u0001\u0012\u0001\u0012\u0001\u0013\u0004"+
		"\u0013\u00a1\b\u0013\u000b\u0013\f\u0013\u00a2\u0001\u0013\u0001\u0013"+
		"\u0000\u0000\u0014\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0004\t\u0005"+
		"\u000b\u0006\r\u0007\u000f\b\u0011\t\u0013\n\u0015\u000b\u0017\f\u0019"+
		"\r\u001b\u000e\u001d\u000f\u001f\u0010!\u0000#\u0000%\u0000\'\u0011\u0001"+
		"\u0000\u0004\u0003\u0000  -.__\u000e\u0000AZaz\u00c1\u00c1\u00c9\u00c9"+
		"\u00cd\u00cd\u00d1\u00d1\u00d3\u00d3\u00da\u00da\u00e1\u00e1\u00e9\u00e9"+
		"\u00ed\u00ed\u00f1\u00f1\u00f3\u00f3\u00fa\u00fa\u0001\u000009\u0003\u0000"+
		"\t\n\r\r  \u00a9\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0003\u0001"+
		"\u0000\u0000\u0000\u0000\u0005\u0001\u0000\u0000\u0000\u0000\u0007\u0001"+
		"\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000\u000b\u0001\u0000"+
		"\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000\u000f\u0001\u0000\u0000"+
		"\u0000\u0000\u0011\u0001\u0000\u0000\u0000\u0000\u0013\u0001\u0000\u0000"+
		"\u0000\u0000\u0015\u0001\u0000\u0000\u0000\u0000\u0017\u0001\u0000\u0000"+
		"\u0000\u0000\u0019\u0001\u0000\u0000\u0000\u0000\u001b\u0001\u0000\u0000"+
		"\u0000\u0000\u001d\u0001\u0000\u0000\u0000\u0000\u001f\u0001\u0000\u0000"+
		"\u0000\u0000\'\u0001\u0000\u0000\u0000\u0001)\u0001\u0000\u0000\u0000"+
		"\u00030\u0001\u0000\u0000\u0000\u00055\u0001\u0000\u0000\u0000\u0007<"+
		"\u0001\u0000\u0000\u0000\tC\u0001\u0000\u0000\u0000\u000bN\u0001\u0000"+
		"\u0000\u0000\rT\u0001\u0000\u0000\u0000\u000f`\u0001\u0000\u0000\u0000"+
		"\u0011j\u0001\u0000\u0000\u0000\u0013l\u0001\u0000\u0000\u0000\u0015n"+
		"\u0001\u0000\u0000\u0000\u0017p\u0001\u0000\u0000\u0000\u0019r\u0001\u0000"+
		"\u0000\u0000\u001bt\u0001\u0000\u0000\u0000\u001d\u008d\u0001\u0000\u0000"+
		"\u0000\u001f\u0092\u0001\u0000\u0000\u0000!\u0099\u0001\u0000\u0000\u0000"+
		"#\u009b\u0001\u0000\u0000\u0000%\u009d\u0001\u0000\u0000\u0000\'\u00a0"+
		"\u0001\u0000\u0000\u0000)*\u0005n\u0000\u0000*+\u0005o\u0000\u0000+,\u0005"+
		"m\u0000\u0000,-\u0005b\u0000\u0000-.\u0005r\u0000\u0000./\u0005e\u0000"+
		"\u0000/\u0002\u0001\u0000\u0000\u000001\u0005t\u0000\u000012\u0005i\u0000"+
		"\u000023\u0005p\u0000\u000034\u0005o\u0000\u00004\u0004\u0001\u0000\u0000"+
		"\u000056\u0005t\u0000\u000067\u0005a\u0000\u000078\u0005m\u0000\u0000"+
		"89\u0005a\u0000\u00009:\u0005\u00f1\u0000\u0000:;\u0005o\u0000\u0000;"+
		"\u0006\u0001\u0000\u0000\u0000<=\u0005c\u0000\u0000=>\u0005r\u0000\u0000"+
		">?\u0005e\u0000\u0000?@\u0005a\u0000\u0000@A\u0005d\u0000\u0000AB\u0005"+
		"o\u0000\u0000B\b\u0001\u0000\u0000\u0000CD\u0005m\u0000\u0000DE\u0005"+
		"o\u0000\u0000EF\u0005d\u0000\u0000FG\u0005i\u0000\u0000GH\u0005f\u0000"+
		"\u0000HI\u0005i\u0000\u0000IJ\u0005c\u0000\u0000JK\u0005a\u0000\u0000"+
		"KL\u0005d\u0000\u0000LM\u0005o\u0000\u0000M\n\u0001\u0000\u0000\u0000"+
		"NO\u0005a\u0000\u0000OP\u0005u\u0000\u0000PQ\u0005t\u0000\u0000QR\u0005"+
		"o\u0000\u0000RS\u0005r\u0000\u0000S\f\u0001\u0000\u0000\u0000TU\u0005"+
		"d\u0000\u0000UV\u0005e\u0000\u0000VW\u0005s\u0000\u0000WX\u0005c\u0000"+
		"\u0000XY\u0005r\u0000\u0000YZ\u0005i\u0000\u0000Z[\u0005p\u0000\u0000"+
		"[\\\u0005c\u0000\u0000\\]\u0005i\u0000\u0000]^\u0005o\u0000\u0000^_\u0005"+
		"n\u0000\u0000_\u000e\u0001\u0000\u0000\u0000`a\u0005e\u0000\u0000ab\u0005"+
		"t\u0000\u0000bc\u0005i\u0000\u0000cd\u0005q\u0000\u0000de\u0005u\u0000"+
		"\u0000ef\u0005e\u0000\u0000fg\u0005t\u0000\u0000gh\u0005a\u0000\u0000"+
		"hi\u0005s\u0000\u0000i\u0010\u0001\u0000\u0000\u0000jk\u0005:\u0000\u0000"+
		"k\u0012\u0001\u0000\u0000\u0000lm\u0005;\u0000\u0000m\u0014\u0001\u0000"+
		"\u0000\u0000no\u0005[\u0000\u0000o\u0016\u0001\u0000\u0000\u0000pq\u0005"+
		"]\u0000\u0000q\u0018\u0001\u0000\u0000\u0000rs\u0005,\u0000\u0000s\u001a"+
		"\u0001\u0000\u0000\u0000tu\u0003%\u0012\u0000uv\u0003%\u0012\u0000vw\u0003"+
		"%\u0012\u0000wx\u0003%\u0012\u0000xy\u0005-\u0000\u0000yz\u0003%\u0012"+
		"\u0000z{\u0003%\u0012\u0000{|\u0005-\u0000\u0000|}\u0003%\u0012\u0000"+
		"}\u008a\u0003%\u0012\u0000~\u007f\u0005 \u0000\u0000\u007f\u0080\u0003"+
		"%\u0012\u0000\u0080\u0081\u0003%\u0012\u0000\u0081\u0082\u0005:\u0000"+
		"\u0000\u0082\u0083\u0003%\u0012\u0000\u0083\u0088\u0003%\u0012\u0000\u0084"+
		"\u0085\u0005:\u0000\u0000\u0085\u0086\u0003%\u0012\u0000\u0086\u0087\u0003"+
		"%\u0012\u0000\u0087\u0089\u0001\u0000\u0000\u0000\u0088\u0084\u0001\u0000"+
		"\u0000\u0000\u0088\u0089\u0001\u0000\u0000\u0000\u0089\u008b\u0001\u0000"+
		"\u0000\u0000\u008a~\u0001\u0000\u0000\u0000\u008a\u008b\u0001\u0000\u0000"+
		"\u0000\u008b\u001c\u0001\u0000\u0000\u0000\u008c\u008e\u0003%\u0012\u0000"+
		"\u008d\u008c\u0001\u0000\u0000\u0000\u008e\u008f\u0001\u0000\u0000\u0000"+
		"\u008f\u008d\u0001\u0000\u0000\u0000\u008f\u0090\u0001\u0000\u0000\u0000"+
		"\u0090\u001e\u0001\u0000\u0000\u0000\u0091\u0093\u0003!\u0010\u0000\u0092"+
		"\u0091\u0001\u0000\u0000\u0000\u0093\u0094\u0001\u0000\u0000\u0000\u0094"+
		"\u0092\u0001\u0000\u0000\u0000\u0094\u0095\u0001\u0000\u0000\u0000\u0095"+
		" \u0001\u0000\u0000\u0000\u0096\u009a\u0003#\u0011\u0000\u0097\u009a\u0003"+
		"%\u0012\u0000\u0098\u009a\u0007\u0000\u0000\u0000\u0099\u0096\u0001\u0000"+
		"\u0000\u0000\u0099\u0097\u0001\u0000\u0000\u0000\u0099\u0098\u0001\u0000"+
		"\u0000\u0000\u009a\"\u0001\u0000\u0000\u0000\u009b\u009c\u0007\u0001\u0000"+
		"\u0000\u009c$\u0001\u0000\u0000\u0000\u009d\u009e\u0007\u0002\u0000\u0000"+
		"\u009e&\u0001\u0000\u0000\u0000\u009f\u00a1\u0007\u0003\u0000\u0000\u00a0"+
		"\u009f\u0001\u0000\u0000\u0000\u00a1\u00a2\u0001\u0000\u0000\u0000\u00a2"+
		"\u00a0\u0001\u0000\u0000\u0000\u00a2\u00a3\u0001\u0000\u0000\u0000\u00a3"+
		"\u00a4\u0001\u0000\u0000\u0000\u00a4\u00a5\u0006\u0013\u0000\u0000\u00a5"+
		"(\u0001\u0000\u0000\u0000\u0007\u0000\u0088\u008a\u008f\u0094\u0099\u00a2"+
		"\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}