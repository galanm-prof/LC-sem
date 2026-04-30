// Generated from C:/FJGM/Investigacion/ProyectosGenerativeAI/LP/SemanticAnaliser/Gemini-2.5-pro/Lec/src/Analex.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class Analex extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		CONTEXT=1, DEFAULT=2, EXPRESSIONS=3, VARIABLE=4, NUMBER=5, ASSIGN=6, PLUS=7, 
		MINUS=8, TIMES=9, DIV=10, SEMICOLON=11, OPENPARENTHESIS=12, CLOSEDPARENTHESIS=13, 
		OPENBRACKET=14, CLOSEDBRACKET=15, BT=16, FL=17, COM=18;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"CONTEXT", "DEFAULT", "EXPRESSIONS", "VARIABLE", "NUMBER", "ASSIGN", 
			"PLUS", "MINUS", "TIMES", "DIV", "SEMICOLON", "OPENPARENTHESIS", "CLOSEDPARENTHESIS", 
			"OPENBRACKET", "CLOSEDBRACKET", "BT", "FL", "COM"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'CONTEXT '", "'DEFAULT'", "'EXPRESSIONS'", null, null, "'='", 
			"'+'", "'-'", "'*'", "'/'", "';'", "'('", "')'", "'{'", "'}'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "CONTEXT", "DEFAULT", "EXPRESSIONS", "VARIABLE", "NUMBER", "ASSIGN", 
			"PLUS", "MINUS", "TIMES", "DIV", "SEMICOLON", "OPENPARENTHESIS", "CLOSEDPARENTHESIS", 
			"OPENBRACKET", "CLOSEDBRACKET", "BT", "FL", "COM"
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


	public Analex(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "Analex.g4"; }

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
		"\u0004\u0000\u0012x\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007"+
		"\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b"+
		"\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002"+
		"\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0004"+
		"\u0003D\b\u0003\u000b\u0003\f\u0003E\u0001\u0004\u0004\u0004I\b\u0004"+
		"\u000b\u0004\f\u0004J\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006"+
		"\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\t\u0001\t\u0001\n\u0001"+
		"\n\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001\u000e"+
		"\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u0010"+
		"\u0003\u0010f\b\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0005\u0011p\b\u0011"+
		"\n\u0011\f\u0011s\t\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001q\u0000\u0012\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0004\t"+
		"\u0005\u000b\u0006\r\u0007\u000f\b\u0011\t\u0013\n\u0015\u000b\u0017\f"+
		"\u0019\r\u001b\u000e\u001d\u000f\u001f\u0010!\u0011#\u0012\u0001\u0000"+
		"\u0002\u0002\u0000AZaz\u0002\u0000\t\t  {\u0000\u0001\u0001\u0000\u0000"+
		"\u0000\u0000\u0003\u0001\u0000\u0000\u0000\u0000\u0005\u0001\u0000\u0000"+
		"\u0000\u0000\u0007\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000"+
		"\u0000\u000b\u0001\u0000\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000"+
		"\u000f\u0001\u0000\u0000\u0000\u0000\u0011\u0001\u0000\u0000\u0000\u0000"+
		"\u0013\u0001\u0000\u0000\u0000\u0000\u0015\u0001\u0000\u0000\u0000\u0000"+
		"\u0017\u0001\u0000\u0000\u0000\u0000\u0019\u0001\u0000\u0000\u0000\u0000"+
		"\u001b\u0001\u0000\u0000\u0000\u0000\u001d\u0001\u0000\u0000\u0000\u0000"+
		"\u001f\u0001\u0000\u0000\u0000\u0000!\u0001\u0000\u0000\u0000\u0000#\u0001"+
		"\u0000\u0000\u0000\u0001%\u0001\u0000\u0000\u0000\u0003.\u0001\u0000\u0000"+
		"\u0000\u00056\u0001\u0000\u0000\u0000\u0007C\u0001\u0000\u0000\u0000\t"+
		"H\u0001\u0000\u0000\u0000\u000bL\u0001\u0000\u0000\u0000\rN\u0001\u0000"+
		"\u0000\u0000\u000fP\u0001\u0000\u0000\u0000\u0011R\u0001\u0000\u0000\u0000"+
		"\u0013T\u0001\u0000\u0000\u0000\u0015V\u0001\u0000\u0000\u0000\u0017X"+
		"\u0001\u0000\u0000\u0000\u0019Z\u0001\u0000\u0000\u0000\u001b\\\u0001"+
		"\u0000\u0000\u0000\u001d^\u0001\u0000\u0000\u0000\u001f`\u0001\u0000\u0000"+
		"\u0000!e\u0001\u0000\u0000\u0000#k\u0001\u0000\u0000\u0000%&\u0005C\u0000"+
		"\u0000&\'\u0005O\u0000\u0000\'(\u0005N\u0000\u0000()\u0005T\u0000\u0000"+
		")*\u0005E\u0000\u0000*+\u0005X\u0000\u0000+,\u0005T\u0000\u0000,-\u0005"+
		" \u0000\u0000-\u0002\u0001\u0000\u0000\u0000./\u0005D\u0000\u0000/0\u0005"+
		"E\u0000\u000001\u0005F\u0000\u000012\u0005A\u0000\u000023\u0005U\u0000"+
		"\u000034\u0005L\u0000\u000045\u0005T\u0000\u00005\u0004\u0001\u0000\u0000"+
		"\u000067\u0005E\u0000\u000078\u0005X\u0000\u000089\u0005P\u0000\u0000"+
		"9:\u0005R\u0000\u0000:;\u0005E\u0000\u0000;<\u0005S\u0000\u0000<=\u0005"+
		"S\u0000\u0000=>\u0005I\u0000\u0000>?\u0005O\u0000\u0000?@\u0005N\u0000"+
		"\u0000@A\u0005S\u0000\u0000A\u0006\u0001\u0000\u0000\u0000BD\u0007\u0000"+
		"\u0000\u0000CB\u0001\u0000\u0000\u0000DE\u0001\u0000\u0000\u0000EC\u0001"+
		"\u0000\u0000\u0000EF\u0001\u0000\u0000\u0000F\b\u0001\u0000\u0000\u0000"+
		"GI\u000209\u0000HG\u0001\u0000\u0000\u0000IJ\u0001\u0000\u0000\u0000J"+
		"H\u0001\u0000\u0000\u0000JK\u0001\u0000\u0000\u0000K\n\u0001\u0000\u0000"+
		"\u0000LM\u0005=\u0000\u0000M\f\u0001\u0000\u0000\u0000NO\u0005+\u0000"+
		"\u0000O\u000e\u0001\u0000\u0000\u0000PQ\u0005-\u0000\u0000Q\u0010\u0001"+
		"\u0000\u0000\u0000RS\u0005*\u0000\u0000S\u0012\u0001\u0000\u0000\u0000"+
		"TU\u0005/\u0000\u0000U\u0014\u0001\u0000\u0000\u0000VW\u0005;\u0000\u0000"+
		"W\u0016\u0001\u0000\u0000\u0000XY\u0005(\u0000\u0000Y\u0018\u0001\u0000"+
		"\u0000\u0000Z[\u0005)\u0000\u0000[\u001a\u0001\u0000\u0000\u0000\\]\u0005"+
		"{\u0000\u0000]\u001c\u0001\u0000\u0000\u0000^_\u0005}\u0000\u0000_\u001e"+
		"\u0001\u0000\u0000\u0000`a\u0007\u0001\u0000\u0000ab\u0001\u0000\u0000"+
		"\u0000bc\u0006\u000f\u0000\u0000c \u0001\u0000\u0000\u0000df\u0005\r\u0000"+
		"\u0000ed\u0001\u0000\u0000\u0000ef\u0001\u0000\u0000\u0000fg\u0001\u0000"+
		"\u0000\u0000gh\u0005\n\u0000\u0000hi\u0001\u0000\u0000\u0000ij\u0006\u0010"+
		"\u0000\u0000j\"\u0001\u0000\u0000\u0000kl\u0005/\u0000\u0000lm\u0005/"+
		"\u0000\u0000mq\u0001\u0000\u0000\u0000np\t\u0000\u0000\u0000on\u0001\u0000"+
		"\u0000\u0000ps\u0001\u0000\u0000\u0000qr\u0001\u0000\u0000\u0000qo\u0001"+
		"\u0000\u0000\u0000rt\u0001\u0000\u0000\u0000sq\u0001\u0000\u0000\u0000"+
		"tu\u0003!\u0010\u0000uv\u0001\u0000\u0000\u0000vw\u0006\u0011\u0000\u0000"+
		"w$\u0001\u0000\u0000\u0000\u0005\u0000EJeq\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}