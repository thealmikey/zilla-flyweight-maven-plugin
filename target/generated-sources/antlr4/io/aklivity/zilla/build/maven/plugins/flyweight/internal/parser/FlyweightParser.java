// Generated from io/aklivity/zilla/build/maven/plugins/flyweight/internal/parser/Flyweight.g4 by ANTLR 4.13.0
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.parser;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class FlyweightParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.0", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, UNSIGNED_INTEGER_LITERAL=2, HEX_LITERAL=3, STRING_LITERAL=4, MINUS=5, 
		SEMICOLON=6, COLON=7, COMMA=8, EQUALS=9, LEFT_BRACE=10, RIGHT_BRACE=11, 
		LEFT_SQUARE_BRACKET=12, RIGHT_SQUARE_BRACKET=13, LEFT_BRACKET=14, RIGHT_BRACKET=15, 
		QUOTE=16, SLASH=17, LEFT_ANG_BRACKET=18, RIGHT_ANG_BRACKET=19, DOUBLE_COLON=20, 
		KW_STRING=21, KW_STRING8=22, KW_STRING16=23, KW_STRING32=24, KW_VARSTRING=25, 
		KW_SWITCH=26, KW_OF=27, KW_CASE=28, KW_DEFAULT=29, KW_LIST=30, KW_USING=31, 
		KW_ARRAY=32, KW_MAP=33, KW_REQUIRED=34, KW_OCTETS=35, KW_ENUM=36, KW_STRUCT=37, 
		KW_EXTENDS=38, KW_READONLY=39, KW_INT8=40, KW_INT16=41, KW_INT24=42, KW_INT32=43, 
		KW_INT64=44, KW_UINT8=45, KW_UINT16=46, KW_UINT24=47, KW_UINT32=48, KW_UINT64=49, 
		KW_VARUINT32=50, KW_VARUINT32N=51, KW_VARINT32=52, KW_VARINT64=53, KW_UNION=54, 
		KW_VARIANT=55, KW_TYPEDEF=56, KW_AS=57, KW_SCOPE=58, KW_OPTION=59, KW_BYTEORDER=60, 
		KW_NATIVE=61, KW_NETWORK=62, ID=63, WS=64, COMMENT=65, LINE_COMMENT=66;
	public static final int
		RULE_specification = 0, RULE_scope = 1, RULE_option = 2, RULE_optionByteOrder = 3, 
		RULE_scoped_name = 4, RULE_definition = 5, RULE_positive_int_const = 6, 
		RULE_type_decl = 7, RULE_type_declarator = 8, RULE_type_spec = 9, RULE_simple_type_spec = 10, 
		RULE_base_type_spec = 11, RULE_constr_type_spec = 12, RULE_declarators = 13, 
		RULE_declarator = 14, RULE_integer_type = 15, RULE_signed_integer_type = 16, 
		RULE_unsigned_integer_type = 17, RULE_int8_type = 18, RULE_int16_type = 19, 
		RULE_int24_type = 20, RULE_int32_type = 21, RULE_int64_type = 22, RULE_uint8_type = 23, 
		RULE_uint16_type = 24, RULE_uint24_type = 25, RULE_uint32_type = 26, RULE_uint64_type = 27, 
		RULE_varuint32_type = 28, RULE_varuint32n_type = 29, RULE_varint32_type = 30, 
		RULE_varint64_type = 31, RULE_octets_type = 32, RULE_unbounded_octets_type = 33, 
		RULE_enum_type = 34, RULE_enum_explicit_type = 35, RULE_enum_values = 36, 
		RULE_enum_value_non_terminal = 37, RULE_enum_value_terminal = 38, RULE_enum_value = 39, 
		RULE_struct_type = 40, RULE_type_id = 41, RULE_member_list = 42, RULE_member = 43, 
		RULE_uint_member_with_default = 44, RULE_int_member_with_default = 45, 
		RULE_string_member_with_default = 46, RULE_string_member_with_null_default = 47, 
		RULE_octets_member_with_default = 48, RULE_enum_member_with_default = 49, 
		RULE_integer_array_member = 50, RULE_varint_array_member = 51, RULE_array_member = 52, 
		RULE_default_null = 53, RULE_list_type = 54, RULE_list_params = 55, RULE_list_using = 56, 
		RULE_list_members = 57, RULE_list_member = 58, RULE_non_primitive_member_with_default = 59, 
		RULE_list_unbounded_member = 60, RULE_unbounded_member = 61, RULE_unbounded_octets_member = 62, 
		RULE_member_with_parametric_type = 63, RULE_map_type = 64, RULE_union_type = 65, 
		RULE_case_list = 66, RULE_case_member = 67, RULE_variant_type = 68, RULE_kind = 69, 
		RULE_variant_of_type = 70, RULE_variant_case_list = 71, RULE_variant_case_list_without_of = 72, 
		RULE_variant_case_member = 73, RULE_variant_case_member_no_type = 74, 
		RULE_variant_case_member_without_of = 75, RULE_variant_case_value = 76, 
		RULE_variant_member = 77, RULE_variant_member_without_of = 78, RULE_defined_variant_member = 79, 
		RULE_defined_variant_member_with_parametric_type = 80, RULE_variant_list_member = 81, 
		RULE_variant_array_member = 82, RULE_variant_map_member = 83, RULE_variant_octets_member = 84, 
		RULE_typedef_type = 85, RULE_array_type = 86, RULE_map_keyword = 87, RULE_string_type = 88, 
		RULE_string8_type = 89, RULE_string16_type = 90, RULE_string32_type = 91, 
		RULE_varstring_type = 92, RULE_list_keyword = 93, RULE_array_keyword = 94, 
		RULE_octets_keyword = 95, RULE_int_literal = 96, RULE_uint_literal = 97, 
		RULE_string_literal = 98, RULE_variant_int_literal = 99;
	private static String[] makeRuleNames() {
		return new String[] {
			"specification", "scope", "option", "optionByteOrder", "scoped_name", 
			"definition", "positive_int_const", "type_decl", "type_declarator", "type_spec", 
			"simple_type_spec", "base_type_spec", "constr_type_spec", "declarators", 
			"declarator", "integer_type", "signed_integer_type", "unsigned_integer_type", 
			"int8_type", "int16_type", "int24_type", "int32_type", "int64_type", 
			"uint8_type", "uint16_type", "uint24_type", "uint32_type", "uint64_type", 
			"varuint32_type", "varuint32n_type", "varint32_type", "varint64_type", 
			"octets_type", "unbounded_octets_type", "enum_type", "enum_explicit_type", 
			"enum_values", "enum_value_non_terminal", "enum_value_terminal", "enum_value", 
			"struct_type", "type_id", "member_list", "member", "uint_member_with_default", 
			"int_member_with_default", "string_member_with_default", "string_member_with_null_default", 
			"octets_member_with_default", "enum_member_with_default", "integer_array_member", 
			"varint_array_member", "array_member", "default_null", "list_type", "list_params", 
			"list_using", "list_members", "list_member", "non_primitive_member_with_default", 
			"list_unbounded_member", "unbounded_member", "unbounded_octets_member", 
			"member_with_parametric_type", "map_type", "union_type", "case_list", 
			"case_member", "variant_type", "kind", "variant_of_type", "variant_case_list", 
			"variant_case_list_without_of", "variant_case_member", "variant_case_member_no_type", 
			"variant_case_member_without_of", "variant_case_value", "variant_member", 
			"variant_member_without_of", "defined_variant_member", "defined_variant_member_with_parametric_type", 
			"variant_list_member", "variant_array_member", "variant_map_member", 
			"variant_octets_member", "typedef_type", "array_type", "map_keyword", 
			"string_type", "string8_type", "string16_type", "string32_type", "varstring_type", 
			"list_keyword", "array_keyword", "octets_keyword", "int_literal", "uint_literal", 
			"string_literal", "variant_int_literal"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'= null'", null, null, null, "'-'", "';'", "':'", "','", "'='", 
			"'{'", "'}'", "'['", "']'", "'('", "')'", "'\"'", "'/'", "'<'", "'>'", 
			"'::'", "'string'", "'string8'", "'string16'", "'string32'", "'varstring'", 
			"'switch'", "'of'", "'case'", "'default'", "'list'", "'using'", "'array'", 
			"'map'", "'required'", "'octets'", "'enum'", "'struct'", "'extends'", 
			"'readonly'", "'int8'", "'int16'", "'int24'", "'int32'", "'int64'", "'uint8'", 
			"'uint16'", "'uint24'", "'uint32'", "'uint64'", "'varuint32'", "'varuint32n'", 
			"'varint32'", "'varint64'", "'union'", "'variant'", "'typedef'", "'as'", 
			"'scope'", "'option'", "'byteorder'", "'native'", "'network'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, "UNSIGNED_INTEGER_LITERAL", "HEX_LITERAL", "STRING_LITERAL", 
			"MINUS", "SEMICOLON", "COLON", "COMMA", "EQUALS", "LEFT_BRACE", "RIGHT_BRACE", 
			"LEFT_SQUARE_BRACKET", "RIGHT_SQUARE_BRACKET", "LEFT_BRACKET", "RIGHT_BRACKET", 
			"QUOTE", "SLASH", "LEFT_ANG_BRACKET", "RIGHT_ANG_BRACKET", "DOUBLE_COLON", 
			"KW_STRING", "KW_STRING8", "KW_STRING16", "KW_STRING32", "KW_VARSTRING", 
			"KW_SWITCH", "KW_OF", "KW_CASE", "KW_DEFAULT", "KW_LIST", "KW_USING", 
			"KW_ARRAY", "KW_MAP", "KW_REQUIRED", "KW_OCTETS", "KW_ENUM", "KW_STRUCT", 
			"KW_EXTENDS", "KW_READONLY", "KW_INT8", "KW_INT16", "KW_INT24", "KW_INT32", 
			"KW_INT64", "KW_UINT8", "KW_UINT16", "KW_UINT24", "KW_UINT32", "KW_UINT64", 
			"KW_VARUINT32", "KW_VARUINT32N", "KW_VARINT32", "KW_VARINT64", "KW_UNION", 
			"KW_VARIANT", "KW_TYPEDEF", "KW_AS", "KW_SCOPE", "KW_OPTION", "KW_BYTEORDER", 
			"KW_NATIVE", "KW_NETWORK", "ID", "WS", "COMMENT", "LINE_COMMENT"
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

	@Override
	public String getGrammarFileName() { return "Flyweight.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public FlyweightParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SpecificationContext extends ParserRuleContext {
		public ScopeContext scope() {
			return getRuleContext(ScopeContext.class,0);
		}
		public SpecificationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_specification; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterSpecification(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitSpecification(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitSpecification(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SpecificationContext specification() throws RecognitionException {
		SpecificationContext _localctx = new SpecificationContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_specification);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(200);
			scope();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ScopeContext extends ParserRuleContext {
		public TerminalNode KW_SCOPE() { return getToken(FlyweightParser.KW_SCOPE, 0); }
		public TerminalNode ID() { return getToken(FlyweightParser.ID, 0); }
		public TerminalNode LEFT_BRACE() { return getToken(FlyweightParser.LEFT_BRACE, 0); }
		public TerminalNode RIGHT_BRACE() { return getToken(FlyweightParser.RIGHT_BRACE, 0); }
		public List<OptionContext> option() {
			return getRuleContexts(OptionContext.class);
		}
		public OptionContext option(int i) {
			return getRuleContext(OptionContext.class,i);
		}
		public List<DefinitionContext> definition() {
			return getRuleContexts(DefinitionContext.class);
		}
		public DefinitionContext definition(int i) {
			return getRuleContext(DefinitionContext.class,i);
		}
		public ScopeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_scope; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterScope(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitScope(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitScope(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ScopeContext scope() throws RecognitionException {
		ScopeContext _localctx = new ScopeContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_scope);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(202);
			match(KW_SCOPE);
			setState(203);
			match(ID);
			setState(204);
			match(LEFT_BRACE);
			setState(208);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==KW_OPTION) {
				{
				{
				setState(205);
				option();
				}
				}
				setState(210);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(214);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 414331381540192256L) != 0)) {
				{
				{
				setState(211);
				definition();
				}
				}
				setState(216);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(217);
			match(RIGHT_BRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OptionContext extends ParserRuleContext {
		public TerminalNode KW_OPTION() { return getToken(FlyweightParser.KW_OPTION, 0); }
		public OptionByteOrderContext optionByteOrder() {
			return getRuleContext(OptionByteOrderContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(FlyweightParser.SEMICOLON, 0); }
		public OptionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_option; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterOption(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitOption(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitOption(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OptionContext option() throws RecognitionException {
		OptionContext _localctx = new OptionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_option);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(219);
			match(KW_OPTION);
			setState(220);
			optionByteOrder();
			setState(221);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OptionByteOrderContext extends ParserRuleContext {
		public TerminalNode KW_BYTEORDER() { return getToken(FlyweightParser.KW_BYTEORDER, 0); }
		public TerminalNode KW_NATIVE() { return getToken(FlyweightParser.KW_NATIVE, 0); }
		public TerminalNode KW_NETWORK() { return getToken(FlyweightParser.KW_NETWORK, 0); }
		public OptionByteOrderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_optionByteOrder; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterOptionByteOrder(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitOptionByteOrder(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitOptionByteOrder(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OptionByteOrderContext optionByteOrder() throws RecognitionException {
		OptionByteOrderContext _localctx = new OptionByteOrderContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_optionByteOrder);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(223);
			match(KW_BYTEORDER);
			setState(224);
			_la = _input.LA(1);
			if ( !(_la==KW_NATIVE || _la==KW_NETWORK) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Scoped_nameContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(FlyweightParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(FlyweightParser.ID, i);
		}
		public List<TerminalNode> DOUBLE_COLON() { return getTokens(FlyweightParser.DOUBLE_COLON); }
		public TerminalNode DOUBLE_COLON(int i) {
			return getToken(FlyweightParser.DOUBLE_COLON, i);
		}
		public Scoped_nameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_scoped_name; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterScoped_name(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitScoped_name(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitScoped_name(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Scoped_nameContext scoped_name() throws RecognitionException {
		Scoped_nameContext _localctx = new Scoped_nameContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_scoped_name);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(227);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DOUBLE_COLON) {
				{
				setState(226);
				match(DOUBLE_COLON);
				}
			}

			setState(229);
			match(ID);
			setState(234);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==DOUBLE_COLON) {
				{
				{
				setState(230);
				match(DOUBLE_COLON);
				setState(231);
				match(ID);
				}
				}
				setState(236);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DefinitionContext extends ParserRuleContext {
		public Type_declContext type_decl() {
			return getRuleContext(Type_declContext.class,0);
		}
		public ScopeContext scope() {
			return getRuleContext(ScopeContext.class,0);
		}
		public DefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_definition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DefinitionContext definition() throws RecognitionException {
		DefinitionContext _localctx = new DefinitionContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_definition);
		try {
			setState(239);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case KW_LIST:
			case KW_MAP:
			case KW_ENUM:
			case KW_STRUCT:
			case KW_UNION:
			case KW_VARIANT:
			case KW_TYPEDEF:
				enterOuterAlt(_localctx, 1);
				{
				setState(237);
				type_decl();
				}
				break;
			case KW_SCOPE:
				enterOuterAlt(_localctx, 2);
				{
				setState(238);
				scope();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Positive_int_constContext extends ParserRuleContext {
		public TerminalNode HEX_LITERAL() { return getToken(FlyweightParser.HEX_LITERAL, 0); }
		public TerminalNode UNSIGNED_INTEGER_LITERAL() { return getToken(FlyweightParser.UNSIGNED_INTEGER_LITERAL, 0); }
		public Positive_int_constContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_positive_int_const; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterPositive_int_const(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitPositive_int_const(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitPositive_int_const(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Positive_int_constContext positive_int_const() throws RecognitionException {
		Positive_int_constContext _localctx = new Positive_int_constContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_positive_int_const);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(241);
			_la = _input.LA(1);
			if ( !(_la==UNSIGNED_INTEGER_LITERAL || _la==HEX_LITERAL) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Type_declContext extends ParserRuleContext {
		public Constr_type_specContext constr_type_spec() {
			return getRuleContext(Constr_type_specContext.class,0);
		}
		public Type_declContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_decl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterType_decl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitType_decl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitType_decl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_declContext type_decl() throws RecognitionException {
		Type_declContext _localctx = new Type_declContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_type_decl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(243);
			constr_type_spec();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Type_declaratorContext extends ParserRuleContext {
		public Type_specContext type_spec() {
			return getRuleContext(Type_specContext.class,0);
		}
		public DeclaratorsContext declarators() {
			return getRuleContext(DeclaratorsContext.class,0);
		}
		public Type_declaratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_declarator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterType_declarator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitType_declarator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitType_declarator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_declaratorContext type_declarator() throws RecognitionException {
		Type_declaratorContext _localctx = new Type_declaratorContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_type_declarator);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(245);
			type_spec();
			setState(246);
			declarators();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Type_specContext extends ParserRuleContext {
		public Simple_type_specContext simple_type_spec() {
			return getRuleContext(Simple_type_specContext.class,0);
		}
		public Constr_type_specContext constr_type_spec() {
			return getRuleContext(Constr_type_specContext.class,0);
		}
		public Type_specContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_spec; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterType_spec(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitType_spec(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitType_spec(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_specContext type_spec() throws RecognitionException {
		Type_specContext _localctx = new Type_specContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_type_spec);
		try {
			setState(250);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DOUBLE_COLON:
			case KW_STRING8:
			case KW_STRING16:
			case KW_STRING32:
			case KW_VARSTRING:
			case KW_OCTETS:
			case KW_INT8:
			case KW_INT16:
			case KW_INT24:
			case KW_INT32:
			case KW_INT64:
			case KW_UINT8:
			case KW_UINT16:
			case KW_UINT24:
			case KW_UINT32:
			case KW_UINT64:
			case KW_VARUINT32:
			case KW_VARUINT32N:
			case KW_VARINT32:
			case KW_VARINT64:
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(248);
				simple_type_spec();
				}
				break;
			case KW_LIST:
			case KW_MAP:
			case KW_ENUM:
			case KW_STRUCT:
			case KW_UNION:
			case KW_VARIANT:
			case KW_TYPEDEF:
				enterOuterAlt(_localctx, 2);
				{
				setState(249);
				constr_type_spec();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Simple_type_specContext extends ParserRuleContext {
		public Base_type_specContext base_type_spec() {
			return getRuleContext(Base_type_specContext.class,0);
		}
		public Scoped_nameContext scoped_name() {
			return getRuleContext(Scoped_nameContext.class,0);
		}
		public Simple_type_specContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_simple_type_spec; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterSimple_type_spec(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitSimple_type_spec(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitSimple_type_spec(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Simple_type_specContext simple_type_spec() throws RecognitionException {
		Simple_type_specContext _localctx = new Simple_type_specContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_simple_type_spec);
		try {
			setState(254);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case KW_STRING8:
			case KW_STRING16:
			case KW_STRING32:
			case KW_VARSTRING:
			case KW_OCTETS:
			case KW_INT8:
			case KW_INT16:
			case KW_INT24:
			case KW_INT32:
			case KW_INT64:
			case KW_UINT8:
			case KW_UINT16:
			case KW_UINT24:
			case KW_UINT32:
			case KW_UINT64:
			case KW_VARUINT32:
			case KW_VARUINT32N:
			case KW_VARINT32:
			case KW_VARINT64:
				enterOuterAlt(_localctx, 1);
				{
				setState(252);
				base_type_spec();
				}
				break;
			case DOUBLE_COLON:
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(253);
				scoped_name();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Base_type_specContext extends ParserRuleContext {
		public Integer_typeContext integer_type() {
			return getRuleContext(Integer_typeContext.class,0);
		}
		public Octets_typeContext octets_type() {
			return getRuleContext(Octets_typeContext.class,0);
		}
		public String8_typeContext string8_type() {
			return getRuleContext(String8_typeContext.class,0);
		}
		public String16_typeContext string16_type() {
			return getRuleContext(String16_typeContext.class,0);
		}
		public String32_typeContext string32_type() {
			return getRuleContext(String32_typeContext.class,0);
		}
		public Varstring_typeContext varstring_type() {
			return getRuleContext(Varstring_typeContext.class,0);
		}
		public Base_type_specContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_base_type_spec; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterBase_type_spec(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitBase_type_spec(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitBase_type_spec(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Base_type_specContext base_type_spec() throws RecognitionException {
		Base_type_specContext _localctx = new Base_type_specContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_base_type_spec);
		try {
			setState(262);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case KW_INT8:
			case KW_INT16:
			case KW_INT24:
			case KW_INT32:
			case KW_INT64:
			case KW_UINT8:
			case KW_UINT16:
			case KW_UINT24:
			case KW_UINT32:
			case KW_UINT64:
			case KW_VARUINT32:
			case KW_VARUINT32N:
			case KW_VARINT32:
			case KW_VARINT64:
				enterOuterAlt(_localctx, 1);
				{
				setState(256);
				integer_type();
				}
				break;
			case KW_OCTETS:
				enterOuterAlt(_localctx, 2);
				{
				setState(257);
				octets_type();
				}
				break;
			case KW_STRING8:
				enterOuterAlt(_localctx, 3);
				{
				setState(258);
				string8_type();
				}
				break;
			case KW_STRING16:
				enterOuterAlt(_localctx, 4);
				{
				setState(259);
				string16_type();
				}
				break;
			case KW_STRING32:
				enterOuterAlt(_localctx, 5);
				{
				setState(260);
				string32_type();
				}
				break;
			case KW_VARSTRING:
				enterOuterAlt(_localctx, 6);
				{
				setState(261);
				varstring_type();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Constr_type_specContext extends ParserRuleContext {
		public Enum_typeContext enum_type() {
			return getRuleContext(Enum_typeContext.class,0);
		}
		public Struct_typeContext struct_type() {
			return getRuleContext(Struct_typeContext.class,0);
		}
		public List_typeContext list_type() {
			return getRuleContext(List_typeContext.class,0);
		}
		public Union_typeContext union_type() {
			return getRuleContext(Union_typeContext.class,0);
		}
		public Variant_typeContext variant_type() {
			return getRuleContext(Variant_typeContext.class,0);
		}
		public Typedef_typeContext typedef_type() {
			return getRuleContext(Typedef_typeContext.class,0);
		}
		public Map_typeContext map_type() {
			return getRuleContext(Map_typeContext.class,0);
		}
		public Constr_type_specContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constr_type_spec; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterConstr_type_spec(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitConstr_type_spec(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitConstr_type_spec(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Constr_type_specContext constr_type_spec() throws RecognitionException {
		Constr_type_specContext _localctx = new Constr_type_specContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_constr_type_spec);
		try {
			setState(271);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case KW_ENUM:
				enterOuterAlt(_localctx, 1);
				{
				setState(264);
				enum_type();
				}
				break;
			case KW_STRUCT:
				enterOuterAlt(_localctx, 2);
				{
				setState(265);
				struct_type();
				}
				break;
			case KW_LIST:
				enterOuterAlt(_localctx, 3);
				{
				setState(266);
				list_type();
				}
				break;
			case KW_UNION:
				enterOuterAlt(_localctx, 4);
				{
				setState(267);
				union_type();
				}
				break;
			case KW_VARIANT:
				enterOuterAlt(_localctx, 5);
				{
				setState(268);
				variant_type();
				}
				break;
			case KW_TYPEDEF:
				enterOuterAlt(_localctx, 6);
				{
				setState(269);
				typedef_type();
				}
				break;
			case KW_MAP:
				enterOuterAlt(_localctx, 7);
				{
				setState(270);
				map_type();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclaratorsContext extends ParserRuleContext {
		public List<DeclaratorContext> declarator() {
			return getRuleContexts(DeclaratorContext.class);
		}
		public DeclaratorContext declarator(int i) {
			return getRuleContext(DeclaratorContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(FlyweightParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(FlyweightParser.COMMA, i);
		}
		public DeclaratorsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declarators; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterDeclarators(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitDeclarators(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitDeclarators(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaratorsContext declarators() throws RecognitionException {
		DeclaratorsContext _localctx = new DeclaratorsContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_declarators);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(273);
			declarator();
			setState(278);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(274);
				match(COMMA);
				setState(275);
				declarator();
				}
				}
				setState(280);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclaratorContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(FlyweightParser.ID, 0); }
		public DeclaratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declarator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterDeclarator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitDeclarator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitDeclarator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaratorContext declarator() throws RecognitionException {
		DeclaratorContext _localctx = new DeclaratorContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_declarator);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(281);
			match(ID);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Integer_typeContext extends ParserRuleContext {
		public Signed_integer_typeContext signed_integer_type() {
			return getRuleContext(Signed_integer_typeContext.class,0);
		}
		public Unsigned_integer_typeContext unsigned_integer_type() {
			return getRuleContext(Unsigned_integer_typeContext.class,0);
		}
		public Integer_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_integer_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterInteger_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitInteger_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitInteger_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Integer_typeContext integer_type() throws RecognitionException {
		Integer_typeContext _localctx = new Integer_typeContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_integer_type);
		try {
			setState(285);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case KW_INT8:
			case KW_INT16:
			case KW_INT24:
			case KW_INT32:
			case KW_INT64:
			case KW_VARUINT32N:
			case KW_VARINT32:
			case KW_VARINT64:
				enterOuterAlt(_localctx, 1);
				{
				setState(283);
				signed_integer_type();
				}
				break;
			case KW_UINT8:
			case KW_UINT16:
			case KW_UINT24:
			case KW_UINT32:
			case KW_UINT64:
			case KW_VARUINT32:
				enterOuterAlt(_localctx, 2);
				{
				setState(284);
				unsigned_integer_type();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Signed_integer_typeContext extends ParserRuleContext {
		public Int8_typeContext int8_type() {
			return getRuleContext(Int8_typeContext.class,0);
		}
		public Int16_typeContext int16_type() {
			return getRuleContext(Int16_typeContext.class,0);
		}
		public Int24_typeContext int24_type() {
			return getRuleContext(Int24_typeContext.class,0);
		}
		public Int32_typeContext int32_type() {
			return getRuleContext(Int32_typeContext.class,0);
		}
		public Int64_typeContext int64_type() {
			return getRuleContext(Int64_typeContext.class,0);
		}
		public Varint32_typeContext varint32_type() {
			return getRuleContext(Varint32_typeContext.class,0);
		}
		public Varint64_typeContext varint64_type() {
			return getRuleContext(Varint64_typeContext.class,0);
		}
		public Varuint32n_typeContext varuint32n_type() {
			return getRuleContext(Varuint32n_typeContext.class,0);
		}
		public Signed_integer_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_signed_integer_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterSigned_integer_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitSigned_integer_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitSigned_integer_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Signed_integer_typeContext signed_integer_type() throws RecognitionException {
		Signed_integer_typeContext _localctx = new Signed_integer_typeContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_signed_integer_type);
		try {
			setState(295);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case KW_INT8:
				enterOuterAlt(_localctx, 1);
				{
				setState(287);
				int8_type();
				}
				break;
			case KW_INT16:
				enterOuterAlt(_localctx, 2);
				{
				setState(288);
				int16_type();
				}
				break;
			case KW_INT24:
				enterOuterAlt(_localctx, 3);
				{
				setState(289);
				int24_type();
				}
				break;
			case KW_INT32:
				enterOuterAlt(_localctx, 4);
				{
				setState(290);
				int32_type();
				}
				break;
			case KW_INT64:
				enterOuterAlt(_localctx, 5);
				{
				setState(291);
				int64_type();
				}
				break;
			case KW_VARINT32:
				enterOuterAlt(_localctx, 6);
				{
				setState(292);
				varint32_type();
				}
				break;
			case KW_VARINT64:
				enterOuterAlt(_localctx, 7);
				{
				setState(293);
				varint64_type();
				}
				break;
			case KW_VARUINT32N:
				enterOuterAlt(_localctx, 8);
				{
				setState(294);
				varuint32n_type();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Unsigned_integer_typeContext extends ParserRuleContext {
		public Uint8_typeContext uint8_type() {
			return getRuleContext(Uint8_typeContext.class,0);
		}
		public Uint16_typeContext uint16_type() {
			return getRuleContext(Uint16_typeContext.class,0);
		}
		public Uint24_typeContext uint24_type() {
			return getRuleContext(Uint24_typeContext.class,0);
		}
		public Uint32_typeContext uint32_type() {
			return getRuleContext(Uint32_typeContext.class,0);
		}
		public Uint64_typeContext uint64_type() {
			return getRuleContext(Uint64_typeContext.class,0);
		}
		public Varuint32_typeContext varuint32_type() {
			return getRuleContext(Varuint32_typeContext.class,0);
		}
		public Unsigned_integer_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unsigned_integer_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterUnsigned_integer_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitUnsigned_integer_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitUnsigned_integer_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Unsigned_integer_typeContext unsigned_integer_type() throws RecognitionException {
		Unsigned_integer_typeContext _localctx = new Unsigned_integer_typeContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_unsigned_integer_type);
		try {
			setState(303);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case KW_UINT8:
				enterOuterAlt(_localctx, 1);
				{
				setState(297);
				uint8_type();
				}
				break;
			case KW_UINT16:
				enterOuterAlt(_localctx, 2);
				{
				setState(298);
				uint16_type();
				}
				break;
			case KW_UINT24:
				enterOuterAlt(_localctx, 3);
				{
				setState(299);
				uint24_type();
				}
				break;
			case KW_UINT32:
				enterOuterAlt(_localctx, 4);
				{
				setState(300);
				uint32_type();
				}
				break;
			case KW_UINT64:
				enterOuterAlt(_localctx, 5);
				{
				setState(301);
				uint64_type();
				}
				break;
			case KW_VARUINT32:
				enterOuterAlt(_localctx, 6);
				{
				setState(302);
				varuint32_type();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Int8_typeContext extends ParserRuleContext {
		public TerminalNode KW_INT8() { return getToken(FlyweightParser.KW_INT8, 0); }
		public Int8_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_int8_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterInt8_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitInt8_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitInt8_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Int8_typeContext int8_type() throws RecognitionException {
		Int8_typeContext _localctx = new Int8_typeContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_int8_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(305);
			match(KW_INT8);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Int16_typeContext extends ParserRuleContext {
		public TerminalNode KW_INT16() { return getToken(FlyweightParser.KW_INT16, 0); }
		public Int16_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_int16_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterInt16_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitInt16_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitInt16_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Int16_typeContext int16_type() throws RecognitionException {
		Int16_typeContext _localctx = new Int16_typeContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_int16_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(307);
			match(KW_INT16);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Int24_typeContext extends ParserRuleContext {
		public TerminalNode KW_INT24() { return getToken(FlyweightParser.KW_INT24, 0); }
		public Int24_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_int24_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterInt24_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitInt24_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitInt24_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Int24_typeContext int24_type() throws RecognitionException {
		Int24_typeContext _localctx = new Int24_typeContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_int24_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(309);
			match(KW_INT24);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Int32_typeContext extends ParserRuleContext {
		public TerminalNode KW_INT32() { return getToken(FlyweightParser.KW_INT32, 0); }
		public Int32_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_int32_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterInt32_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitInt32_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitInt32_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Int32_typeContext int32_type() throws RecognitionException {
		Int32_typeContext _localctx = new Int32_typeContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_int32_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(311);
			match(KW_INT32);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Int64_typeContext extends ParserRuleContext {
		public TerminalNode KW_INT64() { return getToken(FlyweightParser.KW_INT64, 0); }
		public Int64_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_int64_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterInt64_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitInt64_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitInt64_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Int64_typeContext int64_type() throws RecognitionException {
		Int64_typeContext _localctx = new Int64_typeContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_int64_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(313);
			match(KW_INT64);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Uint8_typeContext extends ParserRuleContext {
		public TerminalNode KW_UINT8() { return getToken(FlyweightParser.KW_UINT8, 0); }
		public Uint8_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_uint8_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterUint8_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitUint8_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitUint8_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Uint8_typeContext uint8_type() throws RecognitionException {
		Uint8_typeContext _localctx = new Uint8_typeContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_uint8_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(315);
			match(KW_UINT8);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Uint16_typeContext extends ParserRuleContext {
		public TerminalNode KW_UINT16() { return getToken(FlyweightParser.KW_UINT16, 0); }
		public Uint16_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_uint16_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterUint16_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitUint16_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitUint16_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Uint16_typeContext uint16_type() throws RecognitionException {
		Uint16_typeContext _localctx = new Uint16_typeContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_uint16_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(317);
			match(KW_UINT16);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Uint24_typeContext extends ParserRuleContext {
		public TerminalNode KW_UINT24() { return getToken(FlyweightParser.KW_UINT24, 0); }
		public Uint24_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_uint24_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterUint24_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitUint24_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitUint24_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Uint24_typeContext uint24_type() throws RecognitionException {
		Uint24_typeContext _localctx = new Uint24_typeContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_uint24_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(319);
			match(KW_UINT24);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Uint32_typeContext extends ParserRuleContext {
		public TerminalNode KW_UINT32() { return getToken(FlyweightParser.KW_UINT32, 0); }
		public Uint32_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_uint32_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterUint32_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitUint32_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitUint32_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Uint32_typeContext uint32_type() throws RecognitionException {
		Uint32_typeContext _localctx = new Uint32_typeContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_uint32_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(321);
			match(KW_UINT32);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Uint64_typeContext extends ParserRuleContext {
		public TerminalNode KW_UINT64() { return getToken(FlyweightParser.KW_UINT64, 0); }
		public Uint64_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_uint64_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterUint64_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitUint64_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitUint64_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Uint64_typeContext uint64_type() throws RecognitionException {
		Uint64_typeContext _localctx = new Uint64_typeContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_uint64_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(323);
			match(KW_UINT64);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Varuint32_typeContext extends ParserRuleContext {
		public TerminalNode KW_VARUINT32() { return getToken(FlyweightParser.KW_VARUINT32, 0); }
		public Varuint32_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varuint32_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVaruint32_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVaruint32_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVaruint32_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Varuint32_typeContext varuint32_type() throws RecognitionException {
		Varuint32_typeContext _localctx = new Varuint32_typeContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_varuint32_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(325);
			match(KW_VARUINT32);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Varuint32n_typeContext extends ParserRuleContext {
		public TerminalNode KW_VARUINT32N() { return getToken(FlyweightParser.KW_VARUINT32N, 0); }
		public Varuint32n_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varuint32n_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVaruint32n_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVaruint32n_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVaruint32n_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Varuint32n_typeContext varuint32n_type() throws RecognitionException {
		Varuint32n_typeContext _localctx = new Varuint32n_typeContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_varuint32n_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(327);
			match(KW_VARUINT32N);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Varint32_typeContext extends ParserRuleContext {
		public TerminalNode KW_VARINT32() { return getToken(FlyweightParser.KW_VARINT32, 0); }
		public Varint32_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varint32_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVarint32_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVarint32_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVarint32_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Varint32_typeContext varint32_type() throws RecognitionException {
		Varint32_typeContext _localctx = new Varint32_typeContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_varint32_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(329);
			match(KW_VARINT32);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Varint64_typeContext extends ParserRuleContext {
		public TerminalNode KW_VARINT64() { return getToken(FlyweightParser.KW_VARINT64, 0); }
		public Varint64_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varint64_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVarint64_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVarint64_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVarint64_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Varint64_typeContext varint64_type() throws RecognitionException {
		Varint64_typeContext _localctx = new Varint64_typeContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_varint64_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(331);
			match(KW_VARINT64);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Octets_typeContext extends ParserRuleContext {
		public TerminalNode KW_OCTETS() { return getToken(FlyweightParser.KW_OCTETS, 0); }
		public TerminalNode LEFT_SQUARE_BRACKET() { return getToken(FlyweightParser.LEFT_SQUARE_BRACKET, 0); }
		public TerminalNode RIGHT_SQUARE_BRACKET() { return getToken(FlyweightParser.RIGHT_SQUARE_BRACKET, 0); }
		public Positive_int_constContext positive_int_const() {
			return getRuleContext(Positive_int_constContext.class,0);
		}
		public TerminalNode ID() { return getToken(FlyweightParser.ID, 0); }
		public Octets_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_octets_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterOctets_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitOctets_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitOctets_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Octets_typeContext octets_type() throws RecognitionException {
		Octets_typeContext _localctx = new Octets_typeContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_octets_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(333);
			match(KW_OCTETS);
			setState(334);
			match(LEFT_SQUARE_BRACKET);
			setState(337);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case UNSIGNED_INTEGER_LITERAL:
			case HEX_LITERAL:
				{
				setState(335);
				positive_int_const();
				}
				break;
			case ID:
				{
				setState(336);
				match(ID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(339);
			match(RIGHT_SQUARE_BRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Unbounded_octets_typeContext extends ParserRuleContext {
		public TerminalNode KW_OCTETS() { return getToken(FlyweightParser.KW_OCTETS, 0); }
		public Unbounded_octets_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unbounded_octets_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterUnbounded_octets_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitUnbounded_octets_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitUnbounded_octets_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Unbounded_octets_typeContext unbounded_octets_type() throws RecognitionException {
		Unbounded_octets_typeContext _localctx = new Unbounded_octets_typeContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_unbounded_octets_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(341);
			match(KW_OCTETS);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Enum_typeContext extends ParserRuleContext {
		public TerminalNode KW_ENUM() { return getToken(FlyweightParser.KW_ENUM, 0); }
		public TerminalNode ID() { return getToken(FlyweightParser.ID, 0); }
		public TerminalNode LEFT_BRACE() { return getToken(FlyweightParser.LEFT_BRACE, 0); }
		public Enum_valuesContext enum_values() {
			return getRuleContext(Enum_valuesContext.class,0);
		}
		public TerminalNode RIGHT_BRACE() { return getToken(FlyweightParser.RIGHT_BRACE, 0); }
		public TerminalNode LEFT_BRACKET() { return getToken(FlyweightParser.LEFT_BRACKET, 0); }
		public Enum_explicit_typeContext enum_explicit_type() {
			return getRuleContext(Enum_explicit_typeContext.class,0);
		}
		public TerminalNode RIGHT_BRACKET() { return getToken(FlyweightParser.RIGHT_BRACKET, 0); }
		public Enum_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enum_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterEnum_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitEnum_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitEnum_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Enum_typeContext enum_type() throws RecognitionException {
		Enum_typeContext _localctx = new Enum_typeContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_enum_type);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(343);
			match(KW_ENUM);
			setState(344);
			match(ID);
			setState(349);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LEFT_BRACKET) {
				{
				setState(345);
				match(LEFT_BRACKET);
				setState(346);
				enum_explicit_type();
				setState(347);
				match(RIGHT_BRACKET);
				}
			}

			setState(351);
			match(LEFT_BRACE);
			setState(352);
			enum_values();
			setState(353);
			match(RIGHT_BRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Enum_explicit_typeContext extends ParserRuleContext {
		public Int8_typeContext int8_type() {
			return getRuleContext(Int8_typeContext.class,0);
		}
		public Int16_typeContext int16_type() {
			return getRuleContext(Int16_typeContext.class,0);
		}
		public Int24_typeContext int24_type() {
			return getRuleContext(Int24_typeContext.class,0);
		}
		public Int32_typeContext int32_type() {
			return getRuleContext(Int32_typeContext.class,0);
		}
		public Int64_typeContext int64_type() {
			return getRuleContext(Int64_typeContext.class,0);
		}
		public Unsigned_integer_typeContext unsigned_integer_type() {
			return getRuleContext(Unsigned_integer_typeContext.class,0);
		}
		public String8_typeContext string8_type() {
			return getRuleContext(String8_typeContext.class,0);
		}
		public String16_typeContext string16_type() {
			return getRuleContext(String16_typeContext.class,0);
		}
		public String32_typeContext string32_type() {
			return getRuleContext(String32_typeContext.class,0);
		}
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public Enum_explicit_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enum_explicit_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterEnum_explicit_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitEnum_explicit_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitEnum_explicit_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Enum_explicit_typeContext enum_explicit_type() throws RecognitionException {
		Enum_explicit_typeContext _localctx = new Enum_explicit_typeContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_enum_explicit_type);
		try {
			setState(365);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case KW_INT8:
				enterOuterAlt(_localctx, 1);
				{
				setState(355);
				int8_type();
				}
				break;
			case KW_INT16:
				enterOuterAlt(_localctx, 2);
				{
				setState(356);
				int16_type();
				}
				break;
			case KW_INT24:
				enterOuterAlt(_localctx, 3);
				{
				setState(357);
				int24_type();
				}
				break;
			case KW_INT32:
				enterOuterAlt(_localctx, 4);
				{
				setState(358);
				int32_type();
				}
				break;
			case KW_INT64:
				enterOuterAlt(_localctx, 5);
				{
				setState(359);
				int64_type();
				}
				break;
			case KW_UINT8:
			case KW_UINT16:
			case KW_UINT24:
			case KW_UINT32:
			case KW_UINT64:
			case KW_VARUINT32:
				enterOuterAlt(_localctx, 6);
				{
				setState(360);
				unsigned_integer_type();
				}
				break;
			case KW_STRING8:
				enterOuterAlt(_localctx, 7);
				{
				setState(361);
				string8_type();
				}
				break;
			case KW_STRING16:
				enterOuterAlt(_localctx, 8);
				{
				setState(362);
				string16_type();
				}
				break;
			case KW_STRING32:
				enterOuterAlt(_localctx, 9);
				{
				setState(363);
				string32_type();
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 10);
				{
				setState(364);
				declarator();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Enum_valuesContext extends ParserRuleContext {
		public Enum_value_terminalContext enum_value_terminal() {
			return getRuleContext(Enum_value_terminalContext.class,0);
		}
		public List<Enum_value_non_terminalContext> enum_value_non_terminal() {
			return getRuleContexts(Enum_value_non_terminalContext.class);
		}
		public Enum_value_non_terminalContext enum_value_non_terminal(int i) {
			return getRuleContext(Enum_value_non_terminalContext.class,i);
		}
		public Enum_valuesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enum_values; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterEnum_values(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitEnum_values(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitEnum_values(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Enum_valuesContext enum_values() throws RecognitionException {
		Enum_valuesContext _localctx = new Enum_valuesContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_enum_values);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(370);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,16,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(367);
					enum_value_non_terminal();
					}
					} 
				}
				setState(372);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,16,_ctx);
			}
			setState(373);
			enum_value_terminal();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Enum_value_non_terminalContext extends ParserRuleContext {
		public Enum_valueContext enum_value() {
			return getRuleContext(Enum_valueContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(FlyweightParser.COMMA, 0); }
		public Enum_value_non_terminalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enum_value_non_terminal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterEnum_value_non_terminal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitEnum_value_non_terminal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitEnum_value_non_terminal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Enum_value_non_terminalContext enum_value_non_terminal() throws RecognitionException {
		Enum_value_non_terminalContext _localctx = new Enum_value_non_terminalContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_enum_value_non_terminal);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(375);
			enum_value();
			setState(376);
			match(COMMA);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Enum_value_terminalContext extends ParserRuleContext {
		public Enum_valueContext enum_value() {
			return getRuleContext(Enum_valueContext.class,0);
		}
		public Enum_value_terminalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enum_value_terminal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterEnum_value_terminal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitEnum_value_terminal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitEnum_value_terminal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Enum_value_terminalContext enum_value_terminal() throws RecognitionException {
		Enum_value_terminalContext _localctx = new Enum_value_terminalContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_enum_value_terminal);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(378);
			enum_value();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Enum_valueContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(FlyweightParser.ID, 0); }
		public TerminalNode LEFT_BRACKET() { return getToken(FlyweightParser.LEFT_BRACKET, 0); }
		public TerminalNode RIGHT_BRACKET() { return getToken(FlyweightParser.RIGHT_BRACKET, 0); }
		public Int_literalContext int_literal() {
			return getRuleContext(Int_literalContext.class,0);
		}
		public String_literalContext string_literal() {
			return getRuleContext(String_literalContext.class,0);
		}
		public Enum_valueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enum_value; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterEnum_value(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitEnum_value(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitEnum_value(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Enum_valueContext enum_value() throws RecognitionException {
		Enum_valueContext _localctx = new Enum_valueContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_enum_value);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(380);
			match(ID);
			setState(388);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LEFT_BRACKET) {
				{
				setState(381);
				match(LEFT_BRACKET);
				setState(384);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case UNSIGNED_INTEGER_LITERAL:
				case HEX_LITERAL:
				case MINUS:
					{
					setState(382);
					int_literal();
					}
					break;
				case STRING_LITERAL:
					{
					setState(383);
					string_literal();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(386);
				match(RIGHT_BRACKET);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Struct_typeContext extends ParserRuleContext {
		public TerminalNode KW_STRUCT() { return getToken(FlyweightParser.KW_STRUCT, 0); }
		public TerminalNode ID() { return getToken(FlyweightParser.ID, 0); }
		public TerminalNode LEFT_BRACE() { return getToken(FlyweightParser.LEFT_BRACE, 0); }
		public Member_listContext member_list() {
			return getRuleContext(Member_listContext.class,0);
		}
		public TerminalNode RIGHT_BRACE() { return getToken(FlyweightParser.RIGHT_BRACE, 0); }
		public TerminalNode KW_EXTENDS() { return getToken(FlyweightParser.KW_EXTENDS, 0); }
		public Scoped_nameContext scoped_name() {
			return getRuleContext(Scoped_nameContext.class,0);
		}
		public TerminalNode LEFT_SQUARE_BRACKET() { return getToken(FlyweightParser.LEFT_SQUARE_BRACKET, 0); }
		public Type_idContext type_id() {
			return getRuleContext(Type_idContext.class,0);
		}
		public TerminalNode RIGHT_SQUARE_BRACKET() { return getToken(FlyweightParser.RIGHT_SQUARE_BRACKET, 0); }
		public Struct_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_struct_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterStruct_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitStruct_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitStruct_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Struct_typeContext struct_type() throws RecognitionException {
		Struct_typeContext _localctx = new Struct_typeContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_struct_type);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(390);
			match(KW_STRUCT);
			setState(391);
			match(ID);
			setState(394);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==KW_EXTENDS) {
				{
				setState(392);
				match(KW_EXTENDS);
				setState(393);
				scoped_name();
				}
			}

			setState(400);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LEFT_SQUARE_BRACKET) {
				{
				setState(396);
				match(LEFT_SQUARE_BRACKET);
				setState(397);
				type_id();
				setState(398);
				match(RIGHT_SQUARE_BRACKET);
				}
			}

			setState(402);
			match(LEFT_BRACE);
			setState(403);
			member_list();
			setState(404);
			match(RIGHT_BRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Type_idContext extends ParserRuleContext {
		public Uint_literalContext uint_literal() {
			return getRuleContext(Uint_literalContext.class,0);
		}
		public Type_idContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_id; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterType_id(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitType_id(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitType_id(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_idContext type_id() throws RecognitionException {
		Type_idContext _localctx = new Type_idContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_type_id);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(406);
			uint_literal();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Member_listContext extends ParserRuleContext {
		public List<MemberContext> member() {
			return getRuleContexts(MemberContext.class);
		}
		public MemberContext member(int i) {
			return getRuleContext(MemberContext.class,i);
		}
		public Unbounded_memberContext unbounded_member() {
			return getRuleContext(Unbounded_memberContext.class,0);
		}
		public Member_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_member_list; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterMember_list(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitMember_list(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitMember_list(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Member_listContext member_list() throws RecognitionException {
		Member_listContext _localctx = new Member_listContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_member_list);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(411);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,21,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(408);
					member();
					}
					} 
				}
				setState(413);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,21,_ctx);
			}
			setState(415);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==KW_OCTETS) {
				{
				setState(414);
				unbounded_member();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MemberContext extends ParserRuleContext {
		public Type_specContext type_spec() {
			return getRuleContext(Type_specContext.class,0);
		}
		public DeclaratorsContext declarators() {
			return getRuleContext(DeclaratorsContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(FlyweightParser.SEMICOLON, 0); }
		public Uint_member_with_defaultContext uint_member_with_default() {
			return getRuleContext(Uint_member_with_defaultContext.class,0);
		}
		public Int_member_with_defaultContext int_member_with_default() {
			return getRuleContext(Int_member_with_defaultContext.class,0);
		}
		public String_member_with_defaultContext string_member_with_default() {
			return getRuleContext(String_member_with_defaultContext.class,0);
		}
		public String_member_with_null_defaultContext string_member_with_null_default() {
			return getRuleContext(String_member_with_null_defaultContext.class,0);
		}
		public Octets_member_with_defaultContext octets_member_with_default() {
			return getRuleContext(Octets_member_with_defaultContext.class,0);
		}
		public Enum_member_with_defaultContext enum_member_with_default() {
			return getRuleContext(Enum_member_with_defaultContext.class,0);
		}
		public Integer_array_memberContext integer_array_member() {
			return getRuleContext(Integer_array_memberContext.class,0);
		}
		public Varint_array_memberContext varint_array_member() {
			return getRuleContext(Varint_array_memberContext.class,0);
		}
		public Array_memberContext array_member() {
			return getRuleContext(Array_memberContext.class,0);
		}
		public MemberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_member; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterMember(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitMember(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitMember(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MemberContext member() throws RecognitionException {
		MemberContext _localctx = new MemberContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_member);
		try {
			setState(448);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,23,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(417);
				type_spec();
				setState(418);
				declarators();
				setState(419);
				match(SEMICOLON);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(421);
				uint_member_with_default();
				setState(422);
				match(SEMICOLON);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(424);
				int_member_with_default();
				setState(425);
				match(SEMICOLON);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(427);
				string_member_with_default();
				setState(428);
				match(SEMICOLON);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(430);
				string_member_with_null_default();
				setState(431);
				match(SEMICOLON);
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(433);
				octets_member_with_default();
				setState(434);
				match(SEMICOLON);
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(436);
				enum_member_with_default();
				setState(437);
				match(SEMICOLON);
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(439);
				integer_array_member();
				setState(440);
				match(SEMICOLON);
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(442);
				varint_array_member();
				setState(443);
				match(SEMICOLON);
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(445);
				array_member();
				setState(446);
				match(SEMICOLON);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Uint_member_with_defaultContext extends ParserRuleContext {
		public Unsigned_integer_typeContext unsigned_integer_type() {
			return getRuleContext(Unsigned_integer_typeContext.class,0);
		}
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public TerminalNode EQUALS() { return getToken(FlyweightParser.EQUALS, 0); }
		public Uint_literalContext uint_literal() {
			return getRuleContext(Uint_literalContext.class,0);
		}
		public Uint_member_with_defaultContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_uint_member_with_default; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterUint_member_with_default(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitUint_member_with_default(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitUint_member_with_default(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Uint_member_with_defaultContext uint_member_with_default() throws RecognitionException {
		Uint_member_with_defaultContext _localctx = new Uint_member_with_defaultContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_uint_member_with_default);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(450);
			unsigned_integer_type();
			setState(451);
			declarator();
			setState(452);
			match(EQUALS);
			setState(453);
			uint_literal();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Int_member_with_defaultContext extends ParserRuleContext {
		public Signed_integer_typeContext signed_integer_type() {
			return getRuleContext(Signed_integer_typeContext.class,0);
		}
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public TerminalNode EQUALS() { return getToken(FlyweightParser.EQUALS, 0); }
		public Int_literalContext int_literal() {
			return getRuleContext(Int_literalContext.class,0);
		}
		public Int_member_with_defaultContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_int_member_with_default; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterInt_member_with_default(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitInt_member_with_default(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitInt_member_with_default(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Int_member_with_defaultContext int_member_with_default() throws RecognitionException {
		Int_member_with_defaultContext _localctx = new Int_member_with_defaultContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_int_member_with_default);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(455);
			signed_integer_type();
			setState(456);
			declarator();
			setState(457);
			match(EQUALS);
			setState(458);
			int_literal();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class String_member_with_defaultContext extends ParserRuleContext {
		public String8_typeContext string8_type() {
			return getRuleContext(String8_typeContext.class,0);
		}
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public TerminalNode EQUALS() { return getToken(FlyweightParser.EQUALS, 0); }
		public String_literalContext string_literal() {
			return getRuleContext(String_literalContext.class,0);
		}
		public String16_typeContext string16_type() {
			return getRuleContext(String16_typeContext.class,0);
		}
		public String32_typeContext string32_type() {
			return getRuleContext(String32_typeContext.class,0);
		}
		public Varstring_typeContext varstring_type() {
			return getRuleContext(Varstring_typeContext.class,0);
		}
		public String_member_with_defaultContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_string_member_with_default; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterString_member_with_default(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitString_member_with_default(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitString_member_with_default(this);
			else return visitor.visitChildren(this);
		}
	}

	public final String_member_with_defaultContext string_member_with_default() throws RecognitionException {
		String_member_with_defaultContext _localctx = new String_member_with_defaultContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_string_member_with_default);
		try {
			setState(480);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case KW_STRING8:
				enterOuterAlt(_localctx, 1);
				{
				setState(460);
				string8_type();
				setState(461);
				declarator();
				setState(462);
				match(EQUALS);
				setState(463);
				string_literal();
				}
				break;
			case KW_STRING16:
				enterOuterAlt(_localctx, 2);
				{
				setState(465);
				string16_type();
				setState(466);
				declarator();
				setState(467);
				match(EQUALS);
				setState(468);
				string_literal();
				}
				break;
			case KW_STRING32:
				enterOuterAlt(_localctx, 3);
				{
				setState(470);
				string32_type();
				setState(471);
				declarator();
				setState(472);
				match(EQUALS);
				setState(473);
				string_literal();
				}
				break;
			case KW_VARSTRING:
				enterOuterAlt(_localctx, 4);
				{
				setState(475);
				varstring_type();
				setState(476);
				declarator();
				setState(477);
				match(EQUALS);
				setState(478);
				string_literal();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class String_member_with_null_defaultContext extends ParserRuleContext {
		public String8_typeContext string8_type() {
			return getRuleContext(String8_typeContext.class,0);
		}
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public Default_nullContext default_null() {
			return getRuleContext(Default_nullContext.class,0);
		}
		public String16_typeContext string16_type() {
			return getRuleContext(String16_typeContext.class,0);
		}
		public String32_typeContext string32_type() {
			return getRuleContext(String32_typeContext.class,0);
		}
		public Varstring_typeContext varstring_type() {
			return getRuleContext(Varstring_typeContext.class,0);
		}
		public String_member_with_null_defaultContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_string_member_with_null_default; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterString_member_with_null_default(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitString_member_with_null_default(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitString_member_with_null_default(this);
			else return visitor.visitChildren(this);
		}
	}

	public final String_member_with_null_defaultContext string_member_with_null_default() throws RecognitionException {
		String_member_with_null_defaultContext _localctx = new String_member_with_null_defaultContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_string_member_with_null_default);
		try {
			setState(498);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case KW_STRING8:
				enterOuterAlt(_localctx, 1);
				{
				setState(482);
				string8_type();
				setState(483);
				declarator();
				setState(484);
				default_null();
				}
				break;
			case KW_STRING16:
				enterOuterAlt(_localctx, 2);
				{
				setState(486);
				string16_type();
				setState(487);
				declarator();
				setState(488);
				default_null();
				}
				break;
			case KW_STRING32:
				enterOuterAlt(_localctx, 3);
				{
				setState(490);
				string32_type();
				setState(491);
				declarator();
				setState(492);
				default_null();
				}
				break;
			case KW_VARSTRING:
				enterOuterAlt(_localctx, 4);
				{
				setState(494);
				varstring_type();
				setState(495);
				declarator();
				setState(496);
				default_null();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Octets_member_with_defaultContext extends ParserRuleContext {
		public Octets_typeContext octets_type() {
			return getRuleContext(Octets_typeContext.class,0);
		}
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public Default_nullContext default_null() {
			return getRuleContext(Default_nullContext.class,0);
		}
		public Octets_member_with_defaultContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_octets_member_with_default; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterOctets_member_with_default(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitOctets_member_with_default(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitOctets_member_with_default(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Octets_member_with_defaultContext octets_member_with_default() throws RecognitionException {
		Octets_member_with_defaultContext _localctx = new Octets_member_with_defaultContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_octets_member_with_default);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(500);
			octets_type();
			setState(501);
			declarator();
			setState(502);
			default_null();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Enum_member_with_defaultContext extends ParserRuleContext {
		public Scoped_nameContext scoped_name() {
			return getRuleContext(Scoped_nameContext.class,0);
		}
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public TerminalNode EQUALS() { return getToken(FlyweightParser.EQUALS, 0); }
		public TerminalNode ID() { return getToken(FlyweightParser.ID, 0); }
		public Enum_member_with_defaultContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enum_member_with_default; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterEnum_member_with_default(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitEnum_member_with_default(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitEnum_member_with_default(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Enum_member_with_defaultContext enum_member_with_default() throws RecognitionException {
		Enum_member_with_defaultContext _localctx = new Enum_member_with_defaultContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_enum_member_with_default);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(504);
			scoped_name();
			setState(505);
			declarator();
			setState(506);
			match(EQUALS);
			setState(507);
			match(ID);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Integer_array_memberContext extends ParserRuleContext {
		public Int8_typeContext int8_type() {
			return getRuleContext(Int8_typeContext.class,0);
		}
		public TerminalNode LEFT_SQUARE_BRACKET() { return getToken(FlyweightParser.LEFT_SQUARE_BRACKET, 0); }
		public TerminalNode RIGHT_SQUARE_BRACKET() { return getToken(FlyweightParser.RIGHT_SQUARE_BRACKET, 0); }
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public Positive_int_constContext positive_int_const() {
			return getRuleContext(Positive_int_constContext.class,0);
		}
		public TerminalNode ID() { return getToken(FlyweightParser.ID, 0); }
		public Default_nullContext default_null() {
			return getRuleContext(Default_nullContext.class,0);
		}
		public Int16_typeContext int16_type() {
			return getRuleContext(Int16_typeContext.class,0);
		}
		public Int24_typeContext int24_type() {
			return getRuleContext(Int24_typeContext.class,0);
		}
		public Int32_typeContext int32_type() {
			return getRuleContext(Int32_typeContext.class,0);
		}
		public Int64_typeContext int64_type() {
			return getRuleContext(Int64_typeContext.class,0);
		}
		public Uint8_typeContext uint8_type() {
			return getRuleContext(Uint8_typeContext.class,0);
		}
		public Uint16_typeContext uint16_type() {
			return getRuleContext(Uint16_typeContext.class,0);
		}
		public Uint24_typeContext uint24_type() {
			return getRuleContext(Uint24_typeContext.class,0);
		}
		public Uint32_typeContext uint32_type() {
			return getRuleContext(Uint32_typeContext.class,0);
		}
		public Uint64_typeContext uint64_type() {
			return getRuleContext(Uint64_typeContext.class,0);
		}
		public Integer_array_memberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_integer_array_member; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterInteger_array_member(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitInteger_array_member(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitInteger_array_member(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Integer_array_memberContext integer_array_member() throws RecognitionException {
		Integer_array_memberContext _localctx = new Integer_array_memberContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_integer_array_member);
		int _la;
		try {
			setState(619);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case KW_INT8:
				enterOuterAlt(_localctx, 1);
				{
				setState(509);
				int8_type();
				setState(510);
				match(LEFT_SQUARE_BRACKET);
				setState(513);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case UNSIGNED_INTEGER_LITERAL:
				case HEX_LITERAL:
					{
					setState(511);
					positive_int_const();
					}
					break;
				case ID:
					{
					setState(512);
					match(ID);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(515);
				match(RIGHT_SQUARE_BRACKET);
				setState(516);
				declarator();
				setState(518);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__0) {
					{
					setState(517);
					default_null();
					}
				}

				}
				break;
			case KW_INT16:
				enterOuterAlt(_localctx, 2);
				{
				setState(520);
				int16_type();
				setState(521);
				match(LEFT_SQUARE_BRACKET);
				setState(524);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case UNSIGNED_INTEGER_LITERAL:
				case HEX_LITERAL:
					{
					setState(522);
					positive_int_const();
					}
					break;
				case ID:
					{
					setState(523);
					match(ID);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(526);
				match(RIGHT_SQUARE_BRACKET);
				setState(527);
				declarator();
				setState(529);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__0) {
					{
					setState(528);
					default_null();
					}
				}

				}
				break;
			case KW_INT24:
				enterOuterAlt(_localctx, 3);
				{
				setState(531);
				int24_type();
				setState(532);
				match(LEFT_SQUARE_BRACKET);
				setState(535);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case UNSIGNED_INTEGER_LITERAL:
				case HEX_LITERAL:
					{
					setState(533);
					positive_int_const();
					}
					break;
				case ID:
					{
					setState(534);
					match(ID);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(537);
				match(RIGHT_SQUARE_BRACKET);
				setState(538);
				declarator();
				setState(540);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__0) {
					{
					setState(539);
					default_null();
					}
				}

				}
				break;
			case KW_INT32:
				enterOuterAlt(_localctx, 4);
				{
				setState(542);
				int32_type();
				setState(543);
				match(LEFT_SQUARE_BRACKET);
				setState(546);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case UNSIGNED_INTEGER_LITERAL:
				case HEX_LITERAL:
					{
					setState(544);
					positive_int_const();
					}
					break;
				case ID:
					{
					setState(545);
					match(ID);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(548);
				match(RIGHT_SQUARE_BRACKET);
				setState(549);
				declarator();
				setState(551);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__0) {
					{
					setState(550);
					default_null();
					}
				}

				}
				break;
			case KW_INT64:
				enterOuterAlt(_localctx, 5);
				{
				setState(553);
				int64_type();
				setState(554);
				match(LEFT_SQUARE_BRACKET);
				setState(557);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case UNSIGNED_INTEGER_LITERAL:
				case HEX_LITERAL:
					{
					setState(555);
					positive_int_const();
					}
					break;
				case ID:
					{
					setState(556);
					match(ID);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(559);
				match(RIGHT_SQUARE_BRACKET);
				setState(560);
				declarator();
				setState(562);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__0) {
					{
					setState(561);
					default_null();
					}
				}

				}
				break;
			case KW_UINT8:
				enterOuterAlt(_localctx, 6);
				{
				setState(564);
				uint8_type();
				setState(565);
				match(LEFT_SQUARE_BRACKET);
				setState(568);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case UNSIGNED_INTEGER_LITERAL:
				case HEX_LITERAL:
					{
					setState(566);
					positive_int_const();
					}
					break;
				case ID:
					{
					setState(567);
					match(ID);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(570);
				match(RIGHT_SQUARE_BRACKET);
				setState(571);
				declarator();
				setState(573);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__0) {
					{
					setState(572);
					default_null();
					}
				}

				}
				break;
			case KW_UINT16:
				enterOuterAlt(_localctx, 7);
				{
				setState(575);
				uint16_type();
				setState(576);
				match(LEFT_SQUARE_BRACKET);
				setState(579);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case UNSIGNED_INTEGER_LITERAL:
				case HEX_LITERAL:
					{
					setState(577);
					positive_int_const();
					}
					break;
				case ID:
					{
					setState(578);
					match(ID);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(581);
				match(RIGHT_SQUARE_BRACKET);
				setState(582);
				declarator();
				setState(584);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__0) {
					{
					setState(583);
					default_null();
					}
				}

				}
				break;
			case KW_UINT24:
				enterOuterAlt(_localctx, 8);
				{
				setState(586);
				uint24_type();
				setState(587);
				match(LEFT_SQUARE_BRACKET);
				setState(590);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case UNSIGNED_INTEGER_LITERAL:
				case HEX_LITERAL:
					{
					setState(588);
					positive_int_const();
					}
					break;
				case ID:
					{
					setState(589);
					match(ID);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(592);
				match(RIGHT_SQUARE_BRACKET);
				setState(593);
				declarator();
				setState(595);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__0) {
					{
					setState(594);
					default_null();
					}
				}

				}
				break;
			case KW_UINT32:
				enterOuterAlt(_localctx, 9);
				{
				setState(597);
				uint32_type();
				setState(598);
				match(LEFT_SQUARE_BRACKET);
				setState(601);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case UNSIGNED_INTEGER_LITERAL:
				case HEX_LITERAL:
					{
					setState(599);
					positive_int_const();
					}
					break;
				case ID:
					{
					setState(600);
					match(ID);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(603);
				match(RIGHT_SQUARE_BRACKET);
				setState(604);
				declarator();
				setState(606);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__0) {
					{
					setState(605);
					default_null();
					}
				}

				}
				break;
			case KW_UINT64:
				enterOuterAlt(_localctx, 10);
				{
				setState(608);
				uint64_type();
				setState(609);
				match(LEFT_SQUARE_BRACKET);
				setState(612);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case UNSIGNED_INTEGER_LITERAL:
				case HEX_LITERAL:
					{
					setState(610);
					positive_int_const();
					}
					break;
				case ID:
					{
					setState(611);
					match(ID);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(614);
				match(RIGHT_SQUARE_BRACKET);
				setState(615);
				declarator();
				setState(617);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__0) {
					{
					setState(616);
					default_null();
					}
				}

				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Varint_array_memberContext extends ParserRuleContext {
		public Varint32_typeContext varint32_type() {
			return getRuleContext(Varint32_typeContext.class,0);
		}
		public TerminalNode LEFT_SQUARE_BRACKET() { return getToken(FlyweightParser.LEFT_SQUARE_BRACKET, 0); }
		public TerminalNode RIGHT_SQUARE_BRACKET() { return getToken(FlyweightParser.RIGHT_SQUARE_BRACKET, 0); }
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public Default_nullContext default_null() {
			return getRuleContext(Default_nullContext.class,0);
		}
		public Varint64_typeContext varint64_type() {
			return getRuleContext(Varint64_typeContext.class,0);
		}
		public Varint_array_memberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varint_array_member; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVarint_array_member(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVarint_array_member(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVarint_array_member(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Varint_array_memberContext varint_array_member() throws RecognitionException {
		Varint_array_memberContext _localctx = new Varint_array_memberContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_varint_array_member);
		int _la;
		try {
			setState(635);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case KW_VARINT32:
				enterOuterAlt(_localctx, 1);
				{
				setState(621);
				varint32_type();
				setState(622);
				match(LEFT_SQUARE_BRACKET);
				setState(623);
				match(RIGHT_SQUARE_BRACKET);
				setState(624);
				declarator();
				setState(626);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__0) {
					{
					setState(625);
					default_null();
					}
				}

				}
				break;
			case KW_VARINT64:
				enterOuterAlt(_localctx, 2);
				{
				setState(628);
				varint64_type();
				setState(629);
				match(LEFT_SQUARE_BRACKET);
				setState(630);
				match(RIGHT_SQUARE_BRACKET);
				setState(631);
				declarator();
				setState(633);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__0) {
					{
					setState(632);
					default_null();
					}
				}

				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Array_memberContext extends ParserRuleContext {
		public Array_typeContext array_type() {
			return getRuleContext(Array_typeContext.class,0);
		}
		public DeclaratorsContext declarators() {
			return getRuleContext(DeclaratorsContext.class,0);
		}
		public Array_memberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_array_member; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterArray_member(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitArray_member(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitArray_member(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Array_memberContext array_member() throws RecognitionException {
		Array_memberContext _localctx = new Array_memberContext(_ctx, getState());
		enterRule(_localctx, 104, RULE_array_member);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(637);
			array_type();
			setState(638);
			declarators();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Default_nullContext extends ParserRuleContext {
		public Default_nullContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_default_null; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterDefault_null(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitDefault_null(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitDefault_null(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Default_nullContext default_null() throws RecognitionException {
		Default_nullContext _localctx = new Default_nullContext(_ctx, getState());
		enterRule(_localctx, 106, RULE_default_null);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(640);
			match(T__0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class List_typeContext extends ParserRuleContext {
		public TerminalNode KW_LIST() { return getToken(FlyweightParser.KW_LIST, 0); }
		public TerminalNode ID() { return getToken(FlyweightParser.ID, 0); }
		public TerminalNode LEFT_BRACE() { return getToken(FlyweightParser.LEFT_BRACE, 0); }
		public List_membersContext list_members() {
			return getRuleContext(List_membersContext.class,0);
		}
		public TerminalNode RIGHT_BRACE() { return getToken(FlyweightParser.RIGHT_BRACE, 0); }
		public List_paramsContext list_params() {
			return getRuleContext(List_paramsContext.class,0);
		}
		public List_usingContext list_using() {
			return getRuleContext(List_usingContext.class,0);
		}
		public List_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_list_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterList_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitList_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitList_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final List_typeContext list_type() throws RecognitionException {
		List_typeContext _localctx = new List_typeContext(_ctx, getState());
		enterRule(_localctx, 108, RULE_list_type);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(642);
			match(KW_LIST);
			setState(644);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LEFT_ANG_BRACKET) {
				{
				setState(643);
				list_params();
				}
			}

			setState(646);
			match(ID);
			setState(648);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==KW_USING) {
				{
				setState(647);
				list_using();
				}
			}

			setState(650);
			match(LEFT_BRACE);
			setState(651);
			list_members();
			setState(652);
			match(RIGHT_BRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class List_paramsContext extends ParserRuleContext {
		public TerminalNode LEFT_ANG_BRACKET() { return getToken(FlyweightParser.LEFT_ANG_BRACKET, 0); }
		public List<Unsigned_integer_typeContext> unsigned_integer_type() {
			return getRuleContexts(Unsigned_integer_typeContext.class);
		}
		public Unsigned_integer_typeContext unsigned_integer_type(int i) {
			return getRuleContext(Unsigned_integer_typeContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(FlyweightParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(FlyweightParser.COMMA, i);
		}
		public TerminalNode RIGHT_ANG_BRACKET() { return getToken(FlyweightParser.RIGHT_ANG_BRACKET, 0); }
		public Uint_literalContext uint_literal() {
			return getRuleContext(Uint_literalContext.class,0);
		}
		public List_paramsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_list_params; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterList_params(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitList_params(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitList_params(this);
			else return visitor.visitChildren(this);
		}
	}

	public final List_paramsContext list_params() throws RecognitionException {
		List_paramsContext _localctx = new List_paramsContext(_ctx, getState());
		enterRule(_localctx, 110, RULE_list_params);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(654);
			match(LEFT_ANG_BRACKET);
			setState(655);
			unsigned_integer_type();
			setState(656);
			match(COMMA);
			setState(657);
			unsigned_integer_type();
			setState(660);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(658);
				match(COMMA);
				setState(659);
				uint_literal();
				}
			}

			setState(662);
			match(RIGHT_ANG_BRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class List_usingContext extends ParserRuleContext {
		public TerminalNode KW_USING() { return getToken(FlyweightParser.KW_USING, 0); }
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public List_usingContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_list_using; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterList_using(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitList_using(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitList_using(this);
			else return visitor.visitChildren(this);
		}
	}

	public final List_usingContext list_using() throws RecognitionException {
		List_usingContext _localctx = new List_usingContext(_ctx, getState());
		enterRule(_localctx, 112, RULE_list_using);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(664);
			match(KW_USING);
			setState(665);
			declarator();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class List_membersContext extends ParserRuleContext {
		public List<List_memberContext> list_member() {
			return getRuleContexts(List_memberContext.class);
		}
		public List_memberContext list_member(int i) {
			return getRuleContext(List_memberContext.class,i);
		}
		public List_unbounded_memberContext list_unbounded_member() {
			return getRuleContext(List_unbounded_memberContext.class,0);
		}
		public List_membersContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_list_members; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterList_members(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitList_members(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitList_members(this);
			else return visitor.visitChildren(this);
		}
	}

	public final List_membersContext list_members() throws RecognitionException {
		List_membersContext _localctx = new List_membersContext(_ctx, getState());
		enterRule(_localctx, 114, RULE_list_members);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(670);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,53,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(667);
					list_member();
					}
					} 
				}
				setState(672);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,53,_ctx);
			}
			setState(674);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==KW_REQUIRED || _la==KW_OCTETS) {
				{
				setState(673);
				list_unbounded_member();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class List_memberContext extends ParserRuleContext {
		public Type_specContext type_spec() {
			return getRuleContext(Type_specContext.class,0);
		}
		public DeclaratorsContext declarators() {
			return getRuleContext(DeclaratorsContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(FlyweightParser.SEMICOLON, 0); }
		public TerminalNode KW_REQUIRED() { return getToken(FlyweightParser.KW_REQUIRED, 0); }
		public Uint_member_with_defaultContext uint_member_with_default() {
			return getRuleContext(Uint_member_with_defaultContext.class,0);
		}
		public Int_member_with_defaultContext int_member_with_default() {
			return getRuleContext(Int_member_with_defaultContext.class,0);
		}
		public Octets_member_with_defaultContext octets_member_with_default() {
			return getRuleContext(Octets_member_with_defaultContext.class,0);
		}
		public Non_primitive_member_with_defaultContext non_primitive_member_with_default() {
			return getRuleContext(Non_primitive_member_with_defaultContext.class,0);
		}
		public Integer_array_memberContext integer_array_member() {
			return getRuleContext(Integer_array_memberContext.class,0);
		}
		public Varint_array_memberContext varint_array_member() {
			return getRuleContext(Varint_array_memberContext.class,0);
		}
		public Array_memberContext array_member() {
			return getRuleContext(Array_memberContext.class,0);
		}
		public Member_with_parametric_typeContext member_with_parametric_type() {
			return getRuleContext(Member_with_parametric_typeContext.class,0);
		}
		public List_memberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_list_member; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterList_member(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitList_member(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitList_member(this);
			else return visitor.visitChildren(this);
		}
	}

	public final List_memberContext list_member() throws RecognitionException {
		List_memberContext _localctx = new List_memberContext(_ctx, getState());
		enterRule(_localctx, 116, RULE_list_member);
		int _la;
		try {
			setState(719);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,60,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(677);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==KW_REQUIRED) {
					{
					setState(676);
					match(KW_REQUIRED);
					}
				}

				setState(679);
				type_spec();
				setState(680);
				declarators();
				setState(681);
				match(SEMICOLON);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(683);
				uint_member_with_default();
				setState(684);
				match(SEMICOLON);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(686);
				int_member_with_default();
				setState(687);
				match(SEMICOLON);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(689);
				octets_member_with_default();
				setState(690);
				match(SEMICOLON);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(692);
				non_primitive_member_with_default();
				setState(693);
				match(SEMICOLON);
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(696);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==KW_REQUIRED) {
					{
					setState(695);
					match(KW_REQUIRED);
					}
				}

				setState(698);
				integer_array_member();
				setState(699);
				match(SEMICOLON);
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(702);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==KW_REQUIRED) {
					{
					setState(701);
					match(KW_REQUIRED);
					}
				}

				setState(704);
				varint_array_member();
				setState(705);
				match(SEMICOLON);
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(708);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==KW_REQUIRED) {
					{
					setState(707);
					match(KW_REQUIRED);
					}
				}

				setState(710);
				array_member();
				setState(711);
				match(SEMICOLON);
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(714);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==KW_REQUIRED) {
					{
					setState(713);
					match(KW_REQUIRED);
					}
				}

				setState(716);
				member_with_parametric_type();
				setState(717);
				match(SEMICOLON);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Non_primitive_member_with_defaultContext extends ParserRuleContext {
		public Type_specContext type_spec() {
			return getRuleContext(Type_specContext.class,0);
		}
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public TerminalNode EQUALS() { return getToken(FlyweightParser.EQUALS, 0); }
		public TerminalNode ID() { return getToken(FlyweightParser.ID, 0); }
		public Int_literalContext int_literal() {
			return getRuleContext(Int_literalContext.class,0);
		}
		public Non_primitive_member_with_defaultContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_non_primitive_member_with_default; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterNon_primitive_member_with_default(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitNon_primitive_member_with_default(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitNon_primitive_member_with_default(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Non_primitive_member_with_defaultContext non_primitive_member_with_default() throws RecognitionException {
		Non_primitive_member_with_defaultContext _localctx = new Non_primitive_member_with_defaultContext(_ctx, getState());
		enterRule(_localctx, 118, RULE_non_primitive_member_with_default);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(721);
			type_spec();
			setState(722);
			declarator();
			setState(723);
			match(EQUALS);
			setState(726);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				{
				setState(724);
				match(ID);
				}
				break;
			case UNSIGNED_INTEGER_LITERAL:
			case HEX_LITERAL:
			case MINUS:
				{
				setState(725);
				int_literal();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class List_unbounded_memberContext extends ParserRuleContext {
		public Unbounded_octets_memberContext unbounded_octets_member() {
			return getRuleContext(Unbounded_octets_memberContext.class,0);
		}
		public TerminalNode KW_REQUIRED() { return getToken(FlyweightParser.KW_REQUIRED, 0); }
		public List_unbounded_memberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_list_unbounded_member; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterList_unbounded_member(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitList_unbounded_member(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitList_unbounded_member(this);
			else return visitor.visitChildren(this);
		}
	}

	public final List_unbounded_memberContext list_unbounded_member() throws RecognitionException {
		List_unbounded_memberContext _localctx = new List_unbounded_memberContext(_ctx, getState());
		enterRule(_localctx, 120, RULE_list_unbounded_member);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(729);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==KW_REQUIRED) {
				{
				setState(728);
				match(KW_REQUIRED);
				}
			}

			setState(731);
			unbounded_octets_member();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Unbounded_memberContext extends ParserRuleContext {
		public Unbounded_octets_memberContext unbounded_octets_member() {
			return getRuleContext(Unbounded_octets_memberContext.class,0);
		}
		public Unbounded_memberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unbounded_member; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterUnbounded_member(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitUnbounded_member(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitUnbounded_member(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Unbounded_memberContext unbounded_member() throws RecognitionException {
		Unbounded_memberContext _localctx = new Unbounded_memberContext(_ctx, getState());
		enterRule(_localctx, 122, RULE_unbounded_member);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(733);
			unbounded_octets_member();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Unbounded_octets_memberContext extends ParserRuleContext {
		public Unbounded_octets_typeContext unbounded_octets_type() {
			return getRuleContext(Unbounded_octets_typeContext.class,0);
		}
		public DeclaratorsContext declarators() {
			return getRuleContext(DeclaratorsContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(FlyweightParser.SEMICOLON, 0); }
		public Unbounded_octets_memberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unbounded_octets_member; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterUnbounded_octets_member(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitUnbounded_octets_member(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitUnbounded_octets_member(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Unbounded_octets_memberContext unbounded_octets_member() throws RecognitionException {
		Unbounded_octets_memberContext _localctx = new Unbounded_octets_memberContext(_ctx, getState());
		enterRule(_localctx, 124, RULE_unbounded_octets_member);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(735);
			unbounded_octets_type();
			setState(736);
			declarators();
			setState(737);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Member_with_parametric_typeContext extends ParserRuleContext {
		public DeclaratorContext membertype;
		public DeclaratorContext param1;
		public DeclaratorContext param2;
		public DeclaratorContext name;
		public TerminalNode LEFT_ANG_BRACKET() { return getToken(FlyweightParser.LEFT_ANG_BRACKET, 0); }
		public TerminalNode RIGHT_ANG_BRACKET() { return getToken(FlyweightParser.RIGHT_ANG_BRACKET, 0); }
		public List<DeclaratorContext> declarator() {
			return getRuleContexts(DeclaratorContext.class);
		}
		public DeclaratorContext declarator(int i) {
			return getRuleContext(DeclaratorContext.class,i);
		}
		public TerminalNode COMMA() { return getToken(FlyweightParser.COMMA, 0); }
		public Member_with_parametric_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_member_with_parametric_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterMember_with_parametric_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitMember_with_parametric_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitMember_with_parametric_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Member_with_parametric_typeContext member_with_parametric_type() throws RecognitionException {
		Member_with_parametric_typeContext _localctx = new Member_with_parametric_typeContext(_ctx, getState());
		enterRule(_localctx, 126, RULE_member_with_parametric_type);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(739);
			((Member_with_parametric_typeContext)_localctx).membertype = declarator();
			setState(740);
			match(LEFT_ANG_BRACKET);
			setState(741);
			((Member_with_parametric_typeContext)_localctx).param1 = declarator();
			setState(744);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(742);
				match(COMMA);
				setState(743);
				((Member_with_parametric_typeContext)_localctx).param2 = declarator();
				}
			}

			setState(746);
			match(RIGHT_ANG_BRACKET);
			setState(747);
			((Member_with_parametric_typeContext)_localctx).name = declarator();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Map_typeContext extends ParserRuleContext {
		public Scoped_nameContext keytype;
		public Scoped_nameContext valuetype;
		public Scoped_nameContext templatetype;
		public TerminalNode KW_MAP() { return getToken(FlyweightParser.KW_MAP, 0); }
		public TerminalNode ID() { return getToken(FlyweightParser.ID, 0); }
		public TerminalNode LEFT_ANG_BRACKET() { return getToken(FlyweightParser.LEFT_ANG_BRACKET, 0); }
		public TerminalNode COMMA() { return getToken(FlyweightParser.COMMA, 0); }
		public TerminalNode RIGHT_ANG_BRACKET() { return getToken(FlyweightParser.RIGHT_ANG_BRACKET, 0); }
		public TerminalNode KW_USING() { return getToken(FlyweightParser.KW_USING, 0); }
		public TerminalNode SEMICOLON() { return getToken(FlyweightParser.SEMICOLON, 0); }
		public List<Scoped_nameContext> scoped_name() {
			return getRuleContexts(Scoped_nameContext.class);
		}
		public Scoped_nameContext scoped_name(int i) {
			return getRuleContext(Scoped_nameContext.class,i);
		}
		public Map_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_map_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterMap_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitMap_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitMap_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Map_typeContext map_type() throws RecognitionException {
		Map_typeContext _localctx = new Map_typeContext(_ctx, getState());
		enterRule(_localctx, 128, RULE_map_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(749);
			match(KW_MAP);
			setState(750);
			match(ID);
			setState(751);
			match(LEFT_ANG_BRACKET);
			setState(752);
			((Map_typeContext)_localctx).keytype = scoped_name();
			setState(753);
			match(COMMA);
			setState(754);
			((Map_typeContext)_localctx).valuetype = scoped_name();
			setState(755);
			match(RIGHT_ANG_BRACKET);
			setState(756);
			match(KW_USING);
			setState(757);
			((Map_typeContext)_localctx).templatetype = scoped_name();
			setState(758);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Union_typeContext extends ParserRuleContext {
		public Scoped_nameContext kindtype;
		public Scoped_nameContext supertype;
		public TerminalNode KW_UNION() { return getToken(FlyweightParser.KW_UNION, 0); }
		public TerminalNode ID() { return getToken(FlyweightParser.ID, 0); }
		public TerminalNode KW_SWITCH() { return getToken(FlyweightParser.KW_SWITCH, 0); }
		public TerminalNode LEFT_BRACKET() { return getToken(FlyweightParser.LEFT_BRACKET, 0); }
		public TerminalNode RIGHT_BRACKET() { return getToken(FlyweightParser.RIGHT_BRACKET, 0); }
		public TerminalNode LEFT_BRACE() { return getToken(FlyweightParser.LEFT_BRACE, 0); }
		public Case_listContext case_list() {
			return getRuleContext(Case_listContext.class,0);
		}
		public TerminalNode RIGHT_BRACE() { return getToken(FlyweightParser.RIGHT_BRACE, 0); }
		public TerminalNode KW_UINT8() { return getToken(FlyweightParser.KW_UINT8, 0); }
		public List<Scoped_nameContext> scoped_name() {
			return getRuleContexts(Scoped_nameContext.class);
		}
		public Scoped_nameContext scoped_name(int i) {
			return getRuleContext(Scoped_nameContext.class,i);
		}
		public TerminalNode KW_EXTENDS() { return getToken(FlyweightParser.KW_EXTENDS, 0); }
		public Union_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_union_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterUnion_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitUnion_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitUnion_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Union_typeContext union_type() throws RecognitionException {
		Union_typeContext _localctx = new Union_typeContext(_ctx, getState());
		enterRule(_localctx, 130, RULE_union_type);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(760);
			match(KW_UNION);
			setState(761);
			match(ID);
			setState(762);
			match(KW_SWITCH);
			setState(763);
			match(LEFT_BRACKET);
			setState(766);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case KW_UINT8:
				{
				setState(764);
				match(KW_UINT8);
				}
				break;
			case DOUBLE_COLON:
			case ID:
				{
				setState(765);
				((Union_typeContext)_localctx).kindtype = scoped_name();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(768);
			match(RIGHT_BRACKET);
			setState(771);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==KW_EXTENDS) {
				{
				setState(769);
				match(KW_EXTENDS);
				setState(770);
				((Union_typeContext)_localctx).supertype = scoped_name();
				}
			}

			setState(773);
			match(LEFT_BRACE);
			setState(774);
			case_list();
			setState(775);
			match(RIGHT_BRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Case_listContext extends ParserRuleContext {
		public List<Case_memberContext> case_member() {
			return getRuleContexts(Case_memberContext.class);
		}
		public Case_memberContext case_member(int i) {
			return getRuleContext(Case_memberContext.class,i);
		}
		public Case_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_case_list; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterCase_list(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitCase_list(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitCase_list(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Case_listContext case_list() throws RecognitionException {
		Case_listContext _localctx = new Case_listContext(_ctx, getState());
		enterRule(_localctx, 132, RULE_case_list);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(780);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==KW_CASE) {
				{
				{
				setState(777);
				case_member();
				}
				}
				setState(782);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Case_memberContext extends ParserRuleContext {
		public TerminalNode KW_CASE() { return getToken(FlyweightParser.KW_CASE, 0); }
		public TerminalNode COLON() { return getToken(FlyweightParser.COLON, 0); }
		public MemberContext member() {
			return getRuleContext(MemberContext.class,0);
		}
		public Uint_literalContext uint_literal() {
			return getRuleContext(Uint_literalContext.class,0);
		}
		public TerminalNode ID() { return getToken(FlyweightParser.ID, 0); }
		public Case_memberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_case_member; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterCase_member(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitCase_member(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitCase_member(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Case_memberContext case_member() throws RecognitionException {
		Case_memberContext _localctx = new Case_memberContext(_ctx, getState());
		enterRule(_localctx, 134, RULE_case_member);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(783);
			match(KW_CASE);
			setState(786);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case UNSIGNED_INTEGER_LITERAL:
			case HEX_LITERAL:
				{
				setState(784);
				uint_literal();
				}
				break;
			case ID:
				{
				setState(785);
				match(ID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(788);
			match(COLON);
			setState(789);
			member();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Variant_typeContext extends ParserRuleContext {
		public TerminalNode KW_VARIANT() { return getToken(FlyweightParser.KW_VARIANT, 0); }
		public TerminalNode ID() { return getToken(FlyweightParser.ID, 0); }
		public TerminalNode KW_SWITCH() { return getToken(FlyweightParser.KW_SWITCH, 0); }
		public TerminalNode LEFT_BRACKET() { return getToken(FlyweightParser.LEFT_BRACKET, 0); }
		public KindContext kind() {
			return getRuleContext(KindContext.class,0);
		}
		public TerminalNode RIGHT_BRACKET() { return getToken(FlyweightParser.RIGHT_BRACKET, 0); }
		public TerminalNode KW_OF() { return getToken(FlyweightParser.KW_OF, 0); }
		public Variant_of_typeContext variant_of_type() {
			return getRuleContext(Variant_of_typeContext.class,0);
		}
		public TerminalNode LEFT_BRACE() { return getToken(FlyweightParser.LEFT_BRACE, 0); }
		public Variant_case_listContext variant_case_list() {
			return getRuleContext(Variant_case_listContext.class,0);
		}
		public TerminalNode RIGHT_BRACE() { return getToken(FlyweightParser.RIGHT_BRACE, 0); }
		public Variant_case_list_without_ofContext variant_case_list_without_of() {
			return getRuleContext(Variant_case_list_without_ofContext.class,0);
		}
		public Variant_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variant_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVariant_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVariant_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVariant_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Variant_typeContext variant_type() throws RecognitionException {
		Variant_typeContext _localctx = new Variant_typeContext(_ctx, getState());
		enterRule(_localctx, 136, RULE_variant_type);
		try {
			setState(813);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,68,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(791);
				match(KW_VARIANT);
				setState(792);
				match(ID);
				setState(793);
				match(KW_SWITCH);
				setState(794);
				match(LEFT_BRACKET);
				setState(795);
				kind();
				setState(796);
				match(RIGHT_BRACKET);
				setState(797);
				match(KW_OF);
				setState(798);
				variant_of_type();
				setState(799);
				match(LEFT_BRACE);
				setState(800);
				variant_case_list();
				setState(801);
				match(RIGHT_BRACE);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(803);
				match(KW_VARIANT);
				setState(804);
				match(ID);
				setState(805);
				match(KW_SWITCH);
				setState(806);
				match(LEFT_BRACKET);
				setState(807);
				kind();
				setState(808);
				match(RIGHT_BRACKET);
				setState(809);
				match(LEFT_BRACE);
				setState(810);
				variant_case_list_without_of();
				setState(811);
				match(RIGHT_BRACE);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class KindContext extends ParserRuleContext {
		public TerminalNode KW_UINT8() { return getToken(FlyweightParser.KW_UINT8, 0); }
		public Scoped_nameContext scoped_name() {
			return getRuleContext(Scoped_nameContext.class,0);
		}
		public KindContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_kind; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterKind(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitKind(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitKind(this);
			else return visitor.visitChildren(this);
		}
	}

	public final KindContext kind() throws RecognitionException {
		KindContext _localctx = new KindContext(_ctx, getState());
		enterRule(_localctx, 138, RULE_kind);
		try {
			setState(817);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case KW_UINT8:
				enterOuterAlt(_localctx, 1);
				{
				setState(815);
				match(KW_UINT8);
				}
				break;
			case DOUBLE_COLON:
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(816);
				scoped_name();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Variant_of_typeContext extends ParserRuleContext {
		public Integer_typeContext integer_type() {
			return getRuleContext(Integer_typeContext.class,0);
		}
		public String_typeContext string_type() {
			return getRuleContext(String_typeContext.class,0);
		}
		public List_keywordContext list_keyword() {
			return getRuleContext(List_keywordContext.class,0);
		}
		public Array_keywordContext array_keyword() {
			return getRuleContext(Array_keywordContext.class,0);
		}
		public Map_keywordContext map_keyword() {
			return getRuleContext(Map_keywordContext.class,0);
		}
		public Octets_keywordContext octets_keyword() {
			return getRuleContext(Octets_keywordContext.class,0);
		}
		public Variant_of_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variant_of_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVariant_of_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVariant_of_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVariant_of_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Variant_of_typeContext variant_of_type() throws RecognitionException {
		Variant_of_typeContext _localctx = new Variant_of_typeContext(_ctx, getState());
		enterRule(_localctx, 140, RULE_variant_of_type);
		try {
			setState(825);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case KW_INT8:
			case KW_INT16:
			case KW_INT24:
			case KW_INT32:
			case KW_INT64:
			case KW_UINT8:
			case KW_UINT16:
			case KW_UINT24:
			case KW_UINT32:
			case KW_UINT64:
			case KW_VARUINT32:
			case KW_VARUINT32N:
			case KW_VARINT32:
			case KW_VARINT64:
				enterOuterAlt(_localctx, 1);
				{
				setState(819);
				integer_type();
				}
				break;
			case KW_STRING:
				enterOuterAlt(_localctx, 2);
				{
				setState(820);
				string_type();
				}
				break;
			case KW_LIST:
				enterOuterAlt(_localctx, 3);
				{
				setState(821);
				list_keyword();
				}
				break;
			case KW_ARRAY:
				enterOuterAlt(_localctx, 4);
				{
				setState(822);
				array_keyword();
				}
				break;
			case KW_MAP:
				enterOuterAlt(_localctx, 5);
				{
				setState(823);
				map_keyword();
				}
				break;
			case KW_OCTETS:
				enterOuterAlt(_localctx, 6);
				{
				setState(824);
				octets_keyword();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Variant_case_listContext extends ParserRuleContext {
		public List<Variant_case_memberContext> variant_case_member() {
			return getRuleContexts(Variant_case_memberContext.class);
		}
		public Variant_case_memberContext variant_case_member(int i) {
			return getRuleContext(Variant_case_memberContext.class,i);
		}
		public Variant_case_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variant_case_list; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVariant_case_list(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVariant_case_list(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVariant_case_list(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Variant_case_listContext variant_case_list() throws RecognitionException {
		Variant_case_listContext _localctx = new Variant_case_listContext(_ctx, getState());
		enterRule(_localctx, 142, RULE_variant_case_list);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(830);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==KW_CASE) {
				{
				{
				setState(827);
				variant_case_member();
				}
				}
				setState(832);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Variant_case_list_without_ofContext extends ParserRuleContext {
		public List<Variant_case_member_no_typeContext> variant_case_member_no_type() {
			return getRuleContexts(Variant_case_member_no_typeContext.class);
		}
		public Variant_case_member_no_typeContext variant_case_member_no_type(int i) {
			return getRuleContext(Variant_case_member_no_typeContext.class,i);
		}
		public List<Variant_case_member_without_ofContext> variant_case_member_without_of() {
			return getRuleContexts(Variant_case_member_without_ofContext.class);
		}
		public Variant_case_member_without_ofContext variant_case_member_without_of(int i) {
			return getRuleContext(Variant_case_member_without_ofContext.class,i);
		}
		public Variant_case_list_without_ofContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variant_case_list_without_of; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVariant_case_list_without_of(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVariant_case_list_without_of(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVariant_case_list_without_of(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Variant_case_list_without_ofContext variant_case_list_without_of() throws RecognitionException {
		Variant_case_list_without_ofContext _localctx = new Variant_case_list_without_ofContext(_ctx, getState());
		enterRule(_localctx, 144, RULE_variant_case_list_without_of);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(844); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(836);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,72,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(833);
						variant_case_member_no_type();
						}
						} 
					}
					setState(838);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,72,_ctx);
				}
				setState(840); 
				_errHandler.sync(this);
				_alt = 1;
				do {
					switch (_alt) {
					case 1:
						{
						{
						setState(839);
						variant_case_member_without_of();
						}
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					setState(842); 
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,73,_ctx);
				} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
				}
				}
				setState(846); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==KW_CASE );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Variant_case_memberContext extends ParserRuleContext {
		public TerminalNode KW_CASE() { return getToken(FlyweightParser.KW_CASE, 0); }
		public Variant_case_valueContext variant_case_value() {
			return getRuleContext(Variant_case_valueContext.class,0);
		}
		public TerminalNode COLON() { return getToken(FlyweightParser.COLON, 0); }
		public Variant_memberContext variant_member() {
			return getRuleContext(Variant_memberContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(FlyweightParser.SEMICOLON, 0); }
		public Variant_case_memberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variant_case_member; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVariant_case_member(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVariant_case_member(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVariant_case_member(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Variant_case_memberContext variant_case_member() throws RecognitionException {
		Variant_case_memberContext _localctx = new Variant_case_memberContext(_ctx, getState());
		enterRule(_localctx, 146, RULE_variant_case_member);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(848);
			match(KW_CASE);
			setState(849);
			variant_case_value();
			setState(850);
			match(COLON);
			setState(851);
			variant_member();
			setState(852);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Variant_case_member_no_typeContext extends ParserRuleContext {
		public TerminalNode KW_CASE() { return getToken(FlyweightParser.KW_CASE, 0); }
		public Variant_case_valueContext variant_case_value() {
			return getRuleContext(Variant_case_valueContext.class,0);
		}
		public TerminalNode COLON() { return getToken(FlyweightParser.COLON, 0); }
		public Variant_case_member_no_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variant_case_member_no_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVariant_case_member_no_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVariant_case_member_no_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVariant_case_member_no_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Variant_case_member_no_typeContext variant_case_member_no_type() throws RecognitionException {
		Variant_case_member_no_typeContext _localctx = new Variant_case_member_no_typeContext(_ctx, getState());
		enterRule(_localctx, 148, RULE_variant_case_member_no_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(854);
			match(KW_CASE);
			setState(855);
			variant_case_value();
			setState(856);
			match(COLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Variant_case_member_without_ofContext extends ParserRuleContext {
		public TerminalNode KW_CASE() { return getToken(FlyweightParser.KW_CASE, 0); }
		public Variant_case_valueContext variant_case_value() {
			return getRuleContext(Variant_case_valueContext.class,0);
		}
		public TerminalNode COLON() { return getToken(FlyweightParser.COLON, 0); }
		public Variant_member_without_ofContext variant_member_without_of() {
			return getRuleContext(Variant_member_without_ofContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(FlyweightParser.SEMICOLON, 0); }
		public Variant_case_member_without_ofContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variant_case_member_without_of; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVariant_case_member_without_of(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVariant_case_member_without_of(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVariant_case_member_without_of(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Variant_case_member_without_ofContext variant_case_member_without_of() throws RecognitionException {
		Variant_case_member_without_ofContext _localctx = new Variant_case_member_without_ofContext(_ctx, getState());
		enterRule(_localctx, 150, RULE_variant_case_member_without_of);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(858);
			match(KW_CASE);
			setState(859);
			variant_case_value();
			setState(860);
			match(COLON);
			setState(861);
			variant_member_without_of();
			setState(862);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Variant_case_valueContext extends ParserRuleContext {
		public Uint_literalContext uint_literal() {
			return getRuleContext(Uint_literalContext.class,0);
		}
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public Variant_case_valueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variant_case_value; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVariant_case_value(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVariant_case_value(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVariant_case_value(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Variant_case_valueContext variant_case_value() throws RecognitionException {
		Variant_case_valueContext _localctx = new Variant_case_valueContext(_ctx, getState());
		enterRule(_localctx, 152, RULE_variant_case_value);
		try {
			setState(866);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case UNSIGNED_INTEGER_LITERAL:
			case HEX_LITERAL:
				enterOuterAlt(_localctx, 1);
				{
				setState(864);
				uint_literal();
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(865);
				declarator();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Variant_memberContext extends ParserRuleContext {
		public Integer_typeContext integer_type() {
			return getRuleContext(Integer_typeContext.class,0);
		}
		public String8_typeContext string8_type() {
			return getRuleContext(String8_typeContext.class,0);
		}
		public String16_typeContext string16_type() {
			return getRuleContext(String16_typeContext.class,0);
		}
		public String32_typeContext string32_type() {
			return getRuleContext(String32_typeContext.class,0);
		}
		public Variant_int_literalContext variant_int_literal() {
			return getRuleContext(Variant_int_literalContext.class,0);
		}
		public Variant_list_memberContext variant_list_member() {
			return getRuleContext(Variant_list_memberContext.class,0);
		}
		public Variant_array_memberContext variant_array_member() {
			return getRuleContext(Variant_array_memberContext.class,0);
		}
		public Variant_map_memberContext variant_map_member() {
			return getRuleContext(Variant_map_memberContext.class,0);
		}
		public Variant_octets_memberContext variant_octets_member() {
			return getRuleContext(Variant_octets_memberContext.class,0);
		}
		public Defined_variant_memberContext defined_variant_member() {
			return getRuleContext(Defined_variant_memberContext.class,0);
		}
		public Variant_memberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variant_member; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVariant_member(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVariant_member(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVariant_member(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Variant_memberContext variant_member() throws RecognitionException {
		Variant_memberContext _localctx = new Variant_memberContext(_ctx, getState());
		enterRule(_localctx, 154, RULE_variant_member);
		try {
			setState(878);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case KW_INT8:
			case KW_INT16:
			case KW_INT24:
			case KW_INT32:
			case KW_INT64:
			case KW_UINT8:
			case KW_UINT16:
			case KW_UINT24:
			case KW_UINT32:
			case KW_UINT64:
			case KW_VARUINT32:
			case KW_VARUINT32N:
			case KW_VARINT32:
			case KW_VARINT64:
				enterOuterAlt(_localctx, 1);
				{
				setState(868);
				integer_type();
				}
				break;
			case KW_STRING8:
				enterOuterAlt(_localctx, 2);
				{
				setState(869);
				string8_type();
				}
				break;
			case KW_STRING16:
				enterOuterAlt(_localctx, 3);
				{
				setState(870);
				string16_type();
				}
				break;
			case KW_STRING32:
				enterOuterAlt(_localctx, 4);
				{
				setState(871);
				string32_type();
				}
				break;
			case UNSIGNED_INTEGER_LITERAL:
				enterOuterAlt(_localctx, 5);
				{
				setState(872);
				variant_int_literal();
				}
				break;
			case KW_LIST:
				enterOuterAlt(_localctx, 6);
				{
				setState(873);
				variant_list_member();
				}
				break;
			case KW_ARRAY:
				enterOuterAlt(_localctx, 7);
				{
				setState(874);
				variant_array_member();
				}
				break;
			case KW_MAP:
				enterOuterAlt(_localctx, 8);
				{
				setState(875);
				variant_map_member();
				}
				break;
			case KW_OCTETS:
				enterOuterAlt(_localctx, 9);
				{
				setState(876);
				variant_octets_member();
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 10);
				{
				setState(877);
				defined_variant_member();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Variant_member_without_ofContext extends ParserRuleContext {
		public Variant_memberContext variant_member() {
			return getRuleContext(Variant_memberContext.class,0);
		}
		public Defined_variant_memberContext defined_variant_member() {
			return getRuleContext(Defined_variant_memberContext.class,0);
		}
		public Defined_variant_member_with_parametric_typeContext defined_variant_member_with_parametric_type() {
			return getRuleContext(Defined_variant_member_with_parametric_typeContext.class,0);
		}
		public Variant_member_without_ofContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variant_member_without_of; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVariant_member_without_of(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVariant_member_without_of(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVariant_member_without_of(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Variant_member_without_ofContext variant_member_without_of() throws RecognitionException {
		Variant_member_without_ofContext _localctx = new Variant_member_without_ofContext(_ctx, getState());
		enterRule(_localctx, 156, RULE_variant_member_without_of);
		try {
			setState(883);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,77,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(880);
				variant_member();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(881);
				defined_variant_member();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(882);
				defined_variant_member_with_parametric_type();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Defined_variant_memberContext extends ParserRuleContext {
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public Defined_variant_memberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_defined_variant_member; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterDefined_variant_member(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitDefined_variant_member(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitDefined_variant_member(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Defined_variant_memberContext defined_variant_member() throws RecognitionException {
		Defined_variant_memberContext _localctx = new Defined_variant_memberContext(_ctx, getState());
		enterRule(_localctx, 158, RULE_defined_variant_member);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(885);
			declarator();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Defined_variant_member_with_parametric_typeContext extends ParserRuleContext {
		public DeclaratorContext membertype;
		public DeclaratorContext param1;
		public DeclaratorContext param2;
		public TerminalNode LEFT_ANG_BRACKET() { return getToken(FlyweightParser.LEFT_ANG_BRACKET, 0); }
		public TerminalNode RIGHT_ANG_BRACKET() { return getToken(FlyweightParser.RIGHT_ANG_BRACKET, 0); }
		public List<DeclaratorContext> declarator() {
			return getRuleContexts(DeclaratorContext.class);
		}
		public DeclaratorContext declarator(int i) {
			return getRuleContext(DeclaratorContext.class,i);
		}
		public TerminalNode COMMA() { return getToken(FlyweightParser.COMMA, 0); }
		public Defined_variant_member_with_parametric_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_defined_variant_member_with_parametric_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterDefined_variant_member_with_parametric_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitDefined_variant_member_with_parametric_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitDefined_variant_member_with_parametric_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Defined_variant_member_with_parametric_typeContext defined_variant_member_with_parametric_type() throws RecognitionException {
		Defined_variant_member_with_parametric_typeContext _localctx = new Defined_variant_member_with_parametric_typeContext(_ctx, getState());
		enterRule(_localctx, 160, RULE_defined_variant_member_with_parametric_type);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(887);
			((Defined_variant_member_with_parametric_typeContext)_localctx).membertype = declarator();
			setState(888);
			match(LEFT_ANG_BRACKET);
			setState(889);
			((Defined_variant_member_with_parametric_typeContext)_localctx).param1 = declarator();
			setState(892);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(890);
				match(COMMA);
				setState(891);
				((Defined_variant_member_with_parametric_typeContext)_localctx).param2 = declarator();
				}
			}

			setState(894);
			match(RIGHT_ANG_BRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Variant_list_memberContext extends ParserRuleContext {
		public TerminalNode KW_LIST() { return getToken(FlyweightParser.KW_LIST, 0); }
		public TerminalNode LEFT_ANG_BRACKET() { return getToken(FlyweightParser.LEFT_ANG_BRACKET, 0); }
		public List<Uint32_typeContext> uint32_type() {
			return getRuleContexts(Uint32_typeContext.class);
		}
		public Uint32_typeContext uint32_type(int i) {
			return getRuleContext(Uint32_typeContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(FlyweightParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(FlyweightParser.COMMA, i);
		}
		public TerminalNode RIGHT_ANG_BRACKET() { return getToken(FlyweightParser.RIGHT_ANG_BRACKET, 0); }
		public Uint_literalContext uint_literal() {
			return getRuleContext(Uint_literalContext.class,0);
		}
		public List<Uint8_typeContext> uint8_type() {
			return getRuleContexts(Uint8_typeContext.class);
		}
		public Uint8_typeContext uint8_type(int i) {
			return getRuleContext(Uint8_typeContext.class,i);
		}
		public List<TerminalNode> UNSIGNED_INTEGER_LITERAL() { return getTokens(FlyweightParser.UNSIGNED_INTEGER_LITERAL); }
		public TerminalNode UNSIGNED_INTEGER_LITERAL(int i) {
			return getToken(FlyweightParser.UNSIGNED_INTEGER_LITERAL, i);
		}
		public Variant_list_memberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variant_list_member; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVariant_list_member(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVariant_list_member(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVariant_list_member(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Variant_list_memberContext variant_list_member() throws RecognitionException {
		Variant_list_memberContext _localctx = new Variant_list_memberContext(_ctx, getState());
		enterRule(_localctx, 162, RULE_variant_list_member);
		int _la;
		try {
			setState(924);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,81,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(896);
				match(KW_LIST);
				setState(897);
				match(LEFT_ANG_BRACKET);
				setState(898);
				uint32_type();
				setState(899);
				match(COMMA);
				setState(900);
				uint32_type();
				setState(903);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(901);
					match(COMMA);
					setState(902);
					uint_literal();
					}
				}

				setState(905);
				match(RIGHT_ANG_BRACKET);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(907);
				match(KW_LIST);
				setState(908);
				match(LEFT_ANG_BRACKET);
				setState(909);
				uint8_type();
				setState(910);
				match(COMMA);
				setState(911);
				uint8_type();
				setState(914);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(912);
					match(COMMA);
					setState(913);
					uint_literal();
					}
				}

				setState(916);
				match(RIGHT_ANG_BRACKET);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(918);
				match(KW_LIST);
				setState(919);
				match(LEFT_ANG_BRACKET);
				setState(920);
				match(UNSIGNED_INTEGER_LITERAL);
				setState(921);
				match(COMMA);
				setState(922);
				match(UNSIGNED_INTEGER_LITERAL);
				setState(923);
				match(RIGHT_ANG_BRACKET);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Variant_array_memberContext extends ParserRuleContext {
		public TerminalNode KW_ARRAY() { return getToken(FlyweightParser.KW_ARRAY, 0); }
		public TerminalNode LEFT_ANG_BRACKET() { return getToken(FlyweightParser.LEFT_ANG_BRACKET, 0); }
		public List<Uint32_typeContext> uint32_type() {
			return getRuleContexts(Uint32_typeContext.class);
		}
		public Uint32_typeContext uint32_type(int i) {
			return getRuleContext(Uint32_typeContext.class,i);
		}
		public TerminalNode COMMA() { return getToken(FlyweightParser.COMMA, 0); }
		public TerminalNode RIGHT_ANG_BRACKET() { return getToken(FlyweightParser.RIGHT_ANG_BRACKET, 0); }
		public List<Uint16_typeContext> uint16_type() {
			return getRuleContexts(Uint16_typeContext.class);
		}
		public Uint16_typeContext uint16_type(int i) {
			return getRuleContext(Uint16_typeContext.class,i);
		}
		public List<Uint8_typeContext> uint8_type() {
			return getRuleContexts(Uint8_typeContext.class);
		}
		public Uint8_typeContext uint8_type(int i) {
			return getRuleContext(Uint8_typeContext.class,i);
		}
		public Variant_array_memberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variant_array_member; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVariant_array_member(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVariant_array_member(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVariant_array_member(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Variant_array_memberContext variant_array_member() throws RecognitionException {
		Variant_array_memberContext _localctx = new Variant_array_memberContext(_ctx, getState());
		enterRule(_localctx, 164, RULE_variant_array_member);
		try {
			setState(947);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,82,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(926);
				match(KW_ARRAY);
				setState(927);
				match(LEFT_ANG_BRACKET);
				setState(928);
				uint32_type();
				setState(929);
				match(COMMA);
				setState(930);
				uint32_type();
				setState(931);
				match(RIGHT_ANG_BRACKET);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(933);
				match(KW_ARRAY);
				setState(934);
				match(LEFT_ANG_BRACKET);
				setState(935);
				uint16_type();
				setState(936);
				match(COMMA);
				setState(937);
				uint16_type();
				setState(938);
				match(RIGHT_ANG_BRACKET);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(940);
				match(KW_ARRAY);
				setState(941);
				match(LEFT_ANG_BRACKET);
				setState(942);
				uint8_type();
				setState(943);
				match(COMMA);
				setState(944);
				uint8_type();
				setState(945);
				match(RIGHT_ANG_BRACKET);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Variant_map_memberContext extends ParserRuleContext {
		public TerminalNode KW_MAP() { return getToken(FlyweightParser.KW_MAP, 0); }
		public TerminalNode LEFT_ANG_BRACKET() { return getToken(FlyweightParser.LEFT_ANG_BRACKET, 0); }
		public Uint32_typeContext uint32_type() {
			return getRuleContext(Uint32_typeContext.class,0);
		}
		public TerminalNode RIGHT_ANG_BRACKET() { return getToken(FlyweightParser.RIGHT_ANG_BRACKET, 0); }
		public Uint16_typeContext uint16_type() {
			return getRuleContext(Uint16_typeContext.class,0);
		}
		public Uint8_typeContext uint8_type() {
			return getRuleContext(Uint8_typeContext.class,0);
		}
		public Variant_map_memberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variant_map_member; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVariant_map_member(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVariant_map_member(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVariant_map_member(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Variant_map_memberContext variant_map_member() throws RecognitionException {
		Variant_map_memberContext _localctx = new Variant_map_memberContext(_ctx, getState());
		enterRule(_localctx, 166, RULE_variant_map_member);
		try {
			setState(964);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,83,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(949);
				match(KW_MAP);
				setState(950);
				match(LEFT_ANG_BRACKET);
				setState(951);
				uint32_type();
				setState(952);
				match(RIGHT_ANG_BRACKET);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(954);
				match(KW_MAP);
				setState(955);
				match(LEFT_ANG_BRACKET);
				setState(956);
				uint16_type();
				setState(957);
				match(RIGHT_ANG_BRACKET);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(959);
				match(KW_MAP);
				setState(960);
				match(LEFT_ANG_BRACKET);
				setState(961);
				uint8_type();
				setState(962);
				match(RIGHT_ANG_BRACKET);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Variant_octets_memberContext extends ParserRuleContext {
		public TerminalNode KW_OCTETS() { return getToken(FlyweightParser.KW_OCTETS, 0); }
		public TerminalNode LEFT_SQUARE_BRACKET() { return getToken(FlyweightParser.LEFT_SQUARE_BRACKET, 0); }
		public Uint32_typeContext uint32_type() {
			return getRuleContext(Uint32_typeContext.class,0);
		}
		public TerminalNode RIGHT_SQUARE_BRACKET() { return getToken(FlyweightParser.RIGHT_SQUARE_BRACKET, 0); }
		public Uint16_typeContext uint16_type() {
			return getRuleContext(Uint16_typeContext.class,0);
		}
		public Uint8_typeContext uint8_type() {
			return getRuleContext(Uint8_typeContext.class,0);
		}
		public Variant_octets_memberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variant_octets_member; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVariant_octets_member(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVariant_octets_member(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVariant_octets_member(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Variant_octets_memberContext variant_octets_member() throws RecognitionException {
		Variant_octets_memberContext _localctx = new Variant_octets_memberContext(_ctx, getState());
		enterRule(_localctx, 168, RULE_variant_octets_member);
		try {
			setState(981);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,84,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(966);
				match(KW_OCTETS);
				setState(967);
				match(LEFT_SQUARE_BRACKET);
				setState(968);
				uint32_type();
				setState(969);
				match(RIGHT_SQUARE_BRACKET);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(971);
				match(KW_OCTETS);
				setState(972);
				match(LEFT_SQUARE_BRACKET);
				setState(973);
				uint16_type();
				setState(974);
				match(RIGHT_SQUARE_BRACKET);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(976);
				match(KW_OCTETS);
				setState(977);
				match(LEFT_SQUARE_BRACKET);
				setState(978);
				uint8_type();
				setState(979);
				match(RIGHT_SQUARE_BRACKET);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Typedef_typeContext extends ParserRuleContext {
		public Token originaltype;
		public Token typedeftype;
		public Token keytype;
		public Token valuetype;
		public TerminalNode KW_TYPEDEF() { return getToken(FlyweightParser.KW_TYPEDEF, 0); }
		public TerminalNode KW_AS() { return getToken(FlyweightParser.KW_AS, 0); }
		public TerminalNode SEMICOLON() { return getToken(FlyweightParser.SEMICOLON, 0); }
		public List<TerminalNode> ID() { return getTokens(FlyweightParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(FlyweightParser.ID, i);
		}
		public List<TerminalNode> LEFT_ANG_BRACKET() { return getTokens(FlyweightParser.LEFT_ANG_BRACKET); }
		public TerminalNode LEFT_ANG_BRACKET(int i) {
			return getToken(FlyweightParser.LEFT_ANG_BRACKET, i);
		}
		public TerminalNode COMMA() { return getToken(FlyweightParser.COMMA, 0); }
		public List<TerminalNode> RIGHT_ANG_BRACKET() { return getTokens(FlyweightParser.RIGHT_ANG_BRACKET); }
		public TerminalNode RIGHT_ANG_BRACKET(int i) {
			return getToken(FlyweightParser.RIGHT_ANG_BRACKET, i);
		}
		public Typedef_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typedef_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterTypedef_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitTypedef_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitTypedef_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Typedef_typeContext typedef_type() throws RecognitionException {
		Typedef_typeContext _localctx = new Typedef_typeContext(_ctx, getState());
		enterRule(_localctx, 170, RULE_typedef_type);
		try {
			setState(1001);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,85,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(983);
				match(KW_TYPEDEF);
				setState(984);
				((Typedef_typeContext)_localctx).originaltype = match(ID);
				setState(985);
				match(KW_AS);
				setState(986);
				((Typedef_typeContext)_localctx).typedeftype = match(ID);
				setState(987);
				match(SEMICOLON);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(988);
				match(KW_TYPEDEF);
				setState(989);
				((Typedef_typeContext)_localctx).originaltype = match(ID);
				setState(990);
				match(LEFT_ANG_BRACKET);
				setState(991);
				((Typedef_typeContext)_localctx).keytype = match(ID);
				setState(992);
				match(COMMA);
				setState(993);
				((Typedef_typeContext)_localctx).valuetype = match(ID);
				setState(994);
				match(RIGHT_ANG_BRACKET);
				setState(995);
				match(KW_AS);
				setState(996);
				((Typedef_typeContext)_localctx).typedeftype = match(ID);
				setState(997);
				match(LEFT_ANG_BRACKET);
				setState(998);
				((Typedef_typeContext)_localctx).valuetype = match(ID);
				setState(999);
				match(RIGHT_ANG_BRACKET);
				setState(1000);
				match(SEMICOLON);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Array_typeContext extends ParserRuleContext {
		public Simple_type_specContext simple_type_spec() {
			return getRuleContext(Simple_type_specContext.class,0);
		}
		public TerminalNode LEFT_SQUARE_BRACKET() { return getToken(FlyweightParser.LEFT_SQUARE_BRACKET, 0); }
		public TerminalNode RIGHT_SQUARE_BRACKET() { return getToken(FlyweightParser.RIGHT_SQUARE_BRACKET, 0); }
		public Array_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_array_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterArray_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitArray_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitArray_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Array_typeContext array_type() throws RecognitionException {
		Array_typeContext _localctx = new Array_typeContext(_ctx, getState());
		enterRule(_localctx, 172, RULE_array_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1003);
			simple_type_spec();
			setState(1004);
			match(LEFT_SQUARE_BRACKET);
			setState(1005);
			match(RIGHT_SQUARE_BRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Map_keywordContext extends ParserRuleContext {
		public TerminalNode KW_MAP() { return getToken(FlyweightParser.KW_MAP, 0); }
		public Map_keywordContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_map_keyword; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterMap_keyword(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitMap_keyword(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitMap_keyword(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Map_keywordContext map_keyword() throws RecognitionException {
		Map_keywordContext _localctx = new Map_keywordContext(_ctx, getState());
		enterRule(_localctx, 174, RULE_map_keyword);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1007);
			match(KW_MAP);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class String_typeContext extends ParserRuleContext {
		public TerminalNode KW_STRING() { return getToken(FlyweightParser.KW_STRING, 0); }
		public String_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_string_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterString_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitString_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitString_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final String_typeContext string_type() throws RecognitionException {
		String_typeContext _localctx = new String_typeContext(_ctx, getState());
		enterRule(_localctx, 176, RULE_string_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1009);
			match(KW_STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class String8_typeContext extends ParserRuleContext {
		public TerminalNode KW_STRING8() { return getToken(FlyweightParser.KW_STRING8, 0); }
		public String8_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_string8_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterString8_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitString8_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitString8_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final String8_typeContext string8_type() throws RecognitionException {
		String8_typeContext _localctx = new String8_typeContext(_ctx, getState());
		enterRule(_localctx, 178, RULE_string8_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1011);
			match(KW_STRING8);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class String16_typeContext extends ParserRuleContext {
		public TerminalNode KW_STRING16() { return getToken(FlyweightParser.KW_STRING16, 0); }
		public String16_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_string16_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterString16_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitString16_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitString16_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final String16_typeContext string16_type() throws RecognitionException {
		String16_typeContext _localctx = new String16_typeContext(_ctx, getState());
		enterRule(_localctx, 180, RULE_string16_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1013);
			match(KW_STRING16);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class String32_typeContext extends ParserRuleContext {
		public TerminalNode KW_STRING32() { return getToken(FlyweightParser.KW_STRING32, 0); }
		public String32_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_string32_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterString32_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitString32_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitString32_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final String32_typeContext string32_type() throws RecognitionException {
		String32_typeContext _localctx = new String32_typeContext(_ctx, getState());
		enterRule(_localctx, 182, RULE_string32_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1015);
			match(KW_STRING32);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Varstring_typeContext extends ParserRuleContext {
		public TerminalNode KW_VARSTRING() { return getToken(FlyweightParser.KW_VARSTRING, 0); }
		public Varstring_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varstring_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVarstring_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVarstring_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVarstring_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Varstring_typeContext varstring_type() throws RecognitionException {
		Varstring_typeContext _localctx = new Varstring_typeContext(_ctx, getState());
		enterRule(_localctx, 184, RULE_varstring_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1017);
			match(KW_VARSTRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class List_keywordContext extends ParserRuleContext {
		public TerminalNode KW_LIST() { return getToken(FlyweightParser.KW_LIST, 0); }
		public List_keywordContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_list_keyword; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterList_keyword(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitList_keyword(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitList_keyword(this);
			else return visitor.visitChildren(this);
		}
	}

	public final List_keywordContext list_keyword() throws RecognitionException {
		List_keywordContext _localctx = new List_keywordContext(_ctx, getState());
		enterRule(_localctx, 186, RULE_list_keyword);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1019);
			match(KW_LIST);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Array_keywordContext extends ParserRuleContext {
		public TerminalNode KW_ARRAY() { return getToken(FlyweightParser.KW_ARRAY, 0); }
		public Array_keywordContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_array_keyword; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterArray_keyword(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitArray_keyword(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitArray_keyword(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Array_keywordContext array_keyword() throws RecognitionException {
		Array_keywordContext _localctx = new Array_keywordContext(_ctx, getState());
		enterRule(_localctx, 188, RULE_array_keyword);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1021);
			match(KW_ARRAY);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Octets_keywordContext extends ParserRuleContext {
		public TerminalNode KW_OCTETS() { return getToken(FlyweightParser.KW_OCTETS, 0); }
		public TerminalNode LEFT_SQUARE_BRACKET() { return getToken(FlyweightParser.LEFT_SQUARE_BRACKET, 0); }
		public TerminalNode RIGHT_SQUARE_BRACKET() { return getToken(FlyweightParser.RIGHT_SQUARE_BRACKET, 0); }
		public Octets_keywordContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_octets_keyword; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterOctets_keyword(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitOctets_keyword(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitOctets_keyword(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Octets_keywordContext octets_keyword() throws RecognitionException {
		Octets_keywordContext _localctx = new Octets_keywordContext(_ctx, getState());
		enterRule(_localctx, 190, RULE_octets_keyword);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1023);
			match(KW_OCTETS);
			setState(1024);
			match(LEFT_SQUARE_BRACKET);
			setState(1025);
			match(RIGHT_SQUARE_BRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Int_literalContext extends ParserRuleContext {
		public Uint_literalContext uint_literal() {
			return getRuleContext(Uint_literalContext.class,0);
		}
		public TerminalNode MINUS() { return getToken(FlyweightParser.MINUS, 0); }
		public Int_literalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_int_literal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterInt_literal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitInt_literal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitInt_literal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Int_literalContext int_literal() throws RecognitionException {
		Int_literalContext _localctx = new Int_literalContext(_ctx, getState());
		enterRule(_localctx, 192, RULE_int_literal);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1028);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==MINUS) {
				{
				setState(1027);
				match(MINUS);
				}
			}

			setState(1030);
			uint_literal();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Uint_literalContext extends ParserRuleContext {
		public TerminalNode UNSIGNED_INTEGER_LITERAL() { return getToken(FlyweightParser.UNSIGNED_INTEGER_LITERAL, 0); }
		public TerminalNode HEX_LITERAL() { return getToken(FlyweightParser.HEX_LITERAL, 0); }
		public Uint_literalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_uint_literal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterUint_literal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitUint_literal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitUint_literal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Uint_literalContext uint_literal() throws RecognitionException {
		Uint_literalContext _localctx = new Uint_literalContext(_ctx, getState());
		enterRule(_localctx, 194, RULE_uint_literal);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1032);
			_la = _input.LA(1);
			if ( !(_la==UNSIGNED_INTEGER_LITERAL || _la==HEX_LITERAL) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class String_literalContext extends ParserRuleContext {
		public TerminalNode STRING_LITERAL() { return getToken(FlyweightParser.STRING_LITERAL, 0); }
		public String_literalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_string_literal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterString_literal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitString_literal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitString_literal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final String_literalContext string_literal() throws RecognitionException {
		String_literalContext _localctx = new String_literalContext(_ctx, getState());
		enterRule(_localctx, 196, RULE_string_literal);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1034);
			match(STRING_LITERAL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Variant_int_literalContext extends ParserRuleContext {
		public TerminalNode UNSIGNED_INTEGER_LITERAL() { return getToken(FlyweightParser.UNSIGNED_INTEGER_LITERAL, 0); }
		public Variant_int_literalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variant_int_literal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).enterVariant_int_literal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlyweightListener ) ((FlyweightListener)listener).exitVariant_int_literal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlyweightVisitor ) return ((FlyweightVisitor<? extends T>)visitor).visitVariant_int_literal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Variant_int_literalContext variant_int_literal() throws RecognitionException {
		Variant_int_literalContext _localctx = new Variant_int_literalContext(_ctx, getState());
		enterRule(_localctx, 198, RULE_variant_int_literal);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1036);
			match(UNSIGNED_INTEGER_LITERAL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001B\u040f\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0002"+
		"(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007,\u0002"+
		"-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u00071\u0002"+
		"2\u00072\u00023\u00073\u00024\u00074\u00025\u00075\u00026\u00076\u0002"+
		"7\u00077\u00028\u00078\u00029\u00079\u0002:\u0007:\u0002;\u0007;\u0002"+
		"<\u0007<\u0002=\u0007=\u0002>\u0007>\u0002?\u0007?\u0002@\u0007@\u0002"+
		"A\u0007A\u0002B\u0007B\u0002C\u0007C\u0002D\u0007D\u0002E\u0007E\u0002"+
		"F\u0007F\u0002G\u0007G\u0002H\u0007H\u0002I\u0007I\u0002J\u0007J\u0002"+
		"K\u0007K\u0002L\u0007L\u0002M\u0007M\u0002N\u0007N\u0002O\u0007O\u0002"+
		"P\u0007P\u0002Q\u0007Q\u0002R\u0007R\u0002S\u0007S\u0002T\u0007T\u0002"+
		"U\u0007U\u0002V\u0007V\u0002W\u0007W\u0002X\u0007X\u0002Y\u0007Y\u0002"+
		"Z\u0007Z\u0002[\u0007[\u0002\\\u0007\\\u0002]\u0007]\u0002^\u0007^\u0002"+
		"_\u0007_\u0002`\u0007`\u0002a\u0007a\u0002b\u0007b\u0002c\u0007c\u0001"+
		"\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0005"+
		"\u0001\u00cf\b\u0001\n\u0001\f\u0001\u00d2\t\u0001\u0001\u0001\u0005\u0001"+
		"\u00d5\b\u0001\n\u0001\f\u0001\u00d8\t\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0004\u0003\u0004\u00e4\b\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0005\u0004\u00e9\b\u0004\n\u0004\f\u0004\u00ec\t\u0004\u0001\u0005"+
		"\u0001\u0005\u0003\u0005\u00f0\b\u0005\u0001\u0006\u0001\u0006\u0001\u0007"+
		"\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0003\t\u00fb\b\t"+
		"\u0001\n\u0001\n\u0003\n\u00ff\b\n\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0003\u000b\u0107\b\u000b\u0001\f"+
		"\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0003\f\u0110\b\f\u0001"+
		"\r\u0001\r\u0001\r\u0005\r\u0115\b\r\n\r\f\r\u0118\t\r\u0001\u000e\u0001"+
		"\u000e\u0001\u000f\u0001\u000f\u0003\u000f\u011e\b\u000f\u0001\u0010\u0001"+
		"\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001"+
		"\u0010\u0003\u0010\u0128\b\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u0130\b\u0011\u0001\u0012\u0001"+
		"\u0012\u0001\u0013\u0001\u0013\u0001\u0014\u0001\u0014\u0001\u0015\u0001"+
		"\u0015\u0001\u0016\u0001\u0016\u0001\u0017\u0001\u0017\u0001\u0018\u0001"+
		"\u0018\u0001\u0019\u0001\u0019\u0001\u001a\u0001\u001a\u0001\u001b\u0001"+
		"\u001b\u0001\u001c\u0001\u001c\u0001\u001d\u0001\u001d\u0001\u001e\u0001"+
		"\u001e\u0001\u001f\u0001\u001f\u0001 \u0001 \u0001 \u0001 \u0003 \u0152"+
		"\b \u0001 \u0001 \u0001!\u0001!\u0001\"\u0001\"\u0001\"\u0001\"\u0001"+
		"\"\u0001\"\u0003\"\u015e\b\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001#\u0001"+
		"#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0003#\u016e"+
		"\b#\u0001$\u0005$\u0171\b$\n$\f$\u0174\t$\u0001$\u0001$\u0001%\u0001%"+
		"\u0001%\u0001&\u0001&\u0001\'\u0001\'\u0001\'\u0001\'\u0003\'\u0181\b"+
		"\'\u0001\'\u0001\'\u0003\'\u0185\b\'\u0001(\u0001(\u0001(\u0001(\u0003"+
		"(\u018b\b(\u0001(\u0001(\u0001(\u0001(\u0003(\u0191\b(\u0001(\u0001(\u0001"+
		"(\u0001(\u0001)\u0001)\u0001*\u0005*\u019a\b*\n*\f*\u019d\t*\u0001*\u0003"+
		"*\u01a0\b*\u0001+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001"+
		"+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001"+
		"+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001"+
		"+\u0001+\u0001+\u0003+\u01c1\b+\u0001,\u0001,\u0001,\u0001,\u0001,\u0001"+
		"-\u0001-\u0001-\u0001-\u0001-\u0001.\u0001.\u0001.\u0001.\u0001.\u0001"+
		".\u0001.\u0001.\u0001.\u0001.\u0001.\u0001.\u0001.\u0001.\u0001.\u0001"+
		".\u0001.\u0001.\u0001.\u0001.\u0003.\u01e1\b.\u0001/\u0001/\u0001/\u0001"+
		"/\u0001/\u0001/\u0001/\u0001/\u0001/\u0001/\u0001/\u0001/\u0001/\u0001"+
		"/\u0001/\u0001/\u0003/\u01f3\b/\u00010\u00010\u00010\u00010\u00011\u0001"+
		"1\u00011\u00011\u00011\u00012\u00012\u00012\u00012\u00032\u0202\b2\u0001"+
		"2\u00012\u00012\u00032\u0207\b2\u00012\u00012\u00012\u00012\u00032\u020d"+
		"\b2\u00012\u00012\u00012\u00032\u0212\b2\u00012\u00012\u00012\u00012\u0003"+
		"2\u0218\b2\u00012\u00012\u00012\u00032\u021d\b2\u00012\u00012\u00012\u0001"+
		"2\u00032\u0223\b2\u00012\u00012\u00012\u00032\u0228\b2\u00012\u00012\u0001"+
		"2\u00012\u00032\u022e\b2\u00012\u00012\u00012\u00032\u0233\b2\u00012\u0001"+
		"2\u00012\u00012\u00032\u0239\b2\u00012\u00012\u00012\u00032\u023e\b2\u0001"+
		"2\u00012\u00012\u00012\u00032\u0244\b2\u00012\u00012\u00012\u00032\u0249"+
		"\b2\u00012\u00012\u00012\u00012\u00032\u024f\b2\u00012\u00012\u00012\u0003"+
		"2\u0254\b2\u00012\u00012\u00012\u00012\u00032\u025a\b2\u00012\u00012\u0001"+
		"2\u00032\u025f\b2\u00012\u00012\u00012\u00012\u00032\u0265\b2\u00012\u0001"+
		"2\u00012\u00032\u026a\b2\u00032\u026c\b2\u00013\u00013\u00013\u00013\u0001"+
		"3\u00033\u0273\b3\u00013\u00013\u00013\u00013\u00013\u00033\u027a\b3\u0003"+
		"3\u027c\b3\u00014\u00014\u00014\u00015\u00015\u00016\u00016\u00036\u0285"+
		"\b6\u00016\u00016\u00036\u0289\b6\u00016\u00016\u00016\u00016\u00017\u0001"+
		"7\u00017\u00017\u00017\u00017\u00037\u0295\b7\u00017\u00017\u00018\u0001"+
		"8\u00018\u00019\u00059\u029d\b9\n9\f9\u02a0\t9\u00019\u00039\u02a3\b9"+
		"\u0001:\u0003:\u02a6\b:\u0001:\u0001:\u0001:\u0001:\u0001:\u0001:\u0001"+
		":\u0001:\u0001:\u0001:\u0001:\u0001:\u0001:\u0001:\u0001:\u0001:\u0001"+
		":\u0003:\u02b9\b:\u0001:\u0001:\u0001:\u0001:\u0003:\u02bf\b:\u0001:\u0001"+
		":\u0001:\u0001:\u0003:\u02c5\b:\u0001:\u0001:\u0001:\u0001:\u0003:\u02cb"+
		"\b:\u0001:\u0001:\u0001:\u0003:\u02d0\b:\u0001;\u0001;\u0001;\u0001;\u0001"+
		";\u0003;\u02d7\b;\u0001<\u0003<\u02da\b<\u0001<\u0001<\u0001=\u0001=\u0001"+
		">\u0001>\u0001>\u0001>\u0001?\u0001?\u0001?\u0001?\u0001?\u0003?\u02e9"+
		"\b?\u0001?\u0001?\u0001?\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001"+
		"@\u0001@\u0001@\u0001@\u0001@\u0001A\u0001A\u0001A\u0001A\u0001A\u0001"+
		"A\u0003A\u02ff\bA\u0001A\u0001A\u0001A\u0003A\u0304\bA\u0001A\u0001A\u0001"+
		"A\u0001A\u0001B\u0005B\u030b\bB\nB\fB\u030e\tB\u0001C\u0001C\u0001C\u0003"+
		"C\u0313\bC\u0001C\u0001C\u0001C\u0001D\u0001D\u0001D\u0001D\u0001D\u0001"+
		"D\u0001D\u0001D\u0001D\u0001D\u0001D\u0001D\u0001D\u0001D\u0001D\u0001"+
		"D\u0001D\u0001D\u0001D\u0001D\u0001D\u0001D\u0003D\u032e\bD\u0001E\u0001"+
		"E\u0003E\u0332\bE\u0001F\u0001F\u0001F\u0001F\u0001F\u0001F\u0003F\u033a"+
		"\bF\u0001G\u0005G\u033d\bG\nG\fG\u0340\tG\u0001H\u0005H\u0343\bH\nH\f"+
		"H\u0346\tH\u0001H\u0004H\u0349\bH\u000bH\fH\u034a\u0004H\u034d\bH\u000b"+
		"H\fH\u034e\u0001I\u0001I\u0001I\u0001I\u0001I\u0001I\u0001J\u0001J\u0001"+
		"J\u0001J\u0001K\u0001K\u0001K\u0001K\u0001K\u0001K\u0001L\u0001L\u0003"+
		"L\u0363\bL\u0001M\u0001M\u0001M\u0001M\u0001M\u0001M\u0001M\u0001M\u0001"+
		"M\u0001M\u0003M\u036f\bM\u0001N\u0001N\u0001N\u0003N\u0374\bN\u0001O\u0001"+
		"O\u0001P\u0001P\u0001P\u0001P\u0001P\u0003P\u037d\bP\u0001P\u0001P\u0001"+
		"Q\u0001Q\u0001Q\u0001Q\u0001Q\u0001Q\u0001Q\u0003Q\u0388\bQ\u0001Q\u0001"+
		"Q\u0001Q\u0001Q\u0001Q\u0001Q\u0001Q\u0001Q\u0001Q\u0003Q\u0393\bQ\u0001"+
		"Q\u0001Q\u0001Q\u0001Q\u0001Q\u0001Q\u0001Q\u0001Q\u0003Q\u039d\bQ\u0001"+
		"R\u0001R\u0001R\u0001R\u0001R\u0001R\u0001R\u0001R\u0001R\u0001R\u0001"+
		"R\u0001R\u0001R\u0001R\u0001R\u0001R\u0001R\u0001R\u0001R\u0001R\u0001"+
		"R\u0003R\u03b4\bR\u0001S\u0001S\u0001S\u0001S\u0001S\u0001S\u0001S\u0001"+
		"S\u0001S\u0001S\u0001S\u0001S\u0001S\u0001S\u0001S\u0003S\u03c5\bS\u0001"+
		"T\u0001T\u0001T\u0001T\u0001T\u0001T\u0001T\u0001T\u0001T\u0001T\u0001"+
		"T\u0001T\u0001T\u0001T\u0001T\u0003T\u03d6\bT\u0001U\u0001U\u0001U\u0001"+
		"U\u0001U\u0001U\u0001U\u0001U\u0001U\u0001U\u0001U\u0001U\u0001U\u0001"+
		"U\u0001U\u0001U\u0001U\u0001U\u0003U\u03ea\bU\u0001V\u0001V\u0001V\u0001"+
		"V\u0001W\u0001W\u0001X\u0001X\u0001Y\u0001Y\u0001Z\u0001Z\u0001[\u0001"+
		"[\u0001\\\u0001\\\u0001]\u0001]\u0001^\u0001^\u0001_\u0001_\u0001_\u0001"+
		"_\u0001`\u0003`\u0405\b`\u0001`\u0001`\u0001a\u0001a\u0001b\u0001b\u0001"+
		"c\u0001c\u0001c\u0000\u0000d\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010"+
		"\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,.02468:<>@BDFHJLNPR"+
		"TVXZ\\^`bdfhjlnprtvxz|~\u0080\u0082\u0084\u0086\u0088\u008a\u008c\u008e"+
		"\u0090\u0092\u0094\u0096\u0098\u009a\u009c\u009e\u00a0\u00a2\u00a4\u00a6"+
		"\u00a8\u00aa\u00ac\u00ae\u00b0\u00b2\u00b4\u00b6\u00b8\u00ba\u00bc\u00be"+
		"\u00c0\u00c2\u00c4\u00c6\u0000\u0002\u0001\u0000=>\u0001\u0000\u0002\u0003"+
		"\u0448\u0000\u00c8\u0001\u0000\u0000\u0000\u0002\u00ca\u0001\u0000\u0000"+
		"\u0000\u0004\u00db\u0001\u0000\u0000\u0000\u0006\u00df\u0001\u0000\u0000"+
		"\u0000\b\u00e3\u0001\u0000\u0000\u0000\n\u00ef\u0001\u0000\u0000\u0000"+
		"\f\u00f1\u0001\u0000\u0000\u0000\u000e\u00f3\u0001\u0000\u0000\u0000\u0010"+
		"\u00f5\u0001\u0000\u0000\u0000\u0012\u00fa\u0001\u0000\u0000\u0000\u0014"+
		"\u00fe\u0001\u0000\u0000\u0000\u0016\u0106\u0001\u0000\u0000\u0000\u0018"+
		"\u010f\u0001\u0000\u0000\u0000\u001a\u0111\u0001\u0000\u0000\u0000\u001c"+
		"\u0119\u0001\u0000\u0000\u0000\u001e\u011d\u0001\u0000\u0000\u0000 \u0127"+
		"\u0001\u0000\u0000\u0000\"\u012f\u0001\u0000\u0000\u0000$\u0131\u0001"+
		"\u0000\u0000\u0000&\u0133\u0001\u0000\u0000\u0000(\u0135\u0001\u0000\u0000"+
		"\u0000*\u0137\u0001\u0000\u0000\u0000,\u0139\u0001\u0000\u0000\u0000."+
		"\u013b\u0001\u0000\u0000\u00000\u013d\u0001\u0000\u0000\u00002\u013f\u0001"+
		"\u0000\u0000\u00004\u0141\u0001\u0000\u0000\u00006\u0143\u0001\u0000\u0000"+
		"\u00008\u0145\u0001\u0000\u0000\u0000:\u0147\u0001\u0000\u0000\u0000<"+
		"\u0149\u0001\u0000\u0000\u0000>\u014b\u0001\u0000\u0000\u0000@\u014d\u0001"+
		"\u0000\u0000\u0000B\u0155\u0001\u0000\u0000\u0000D\u0157\u0001\u0000\u0000"+
		"\u0000F\u016d\u0001\u0000\u0000\u0000H\u0172\u0001\u0000\u0000\u0000J"+
		"\u0177\u0001\u0000\u0000\u0000L\u017a\u0001\u0000\u0000\u0000N\u017c\u0001"+
		"\u0000\u0000\u0000P\u0186\u0001\u0000\u0000\u0000R\u0196\u0001\u0000\u0000"+
		"\u0000T\u019b\u0001\u0000\u0000\u0000V\u01c0\u0001\u0000\u0000\u0000X"+
		"\u01c2\u0001\u0000\u0000\u0000Z\u01c7\u0001\u0000\u0000\u0000\\\u01e0"+
		"\u0001\u0000\u0000\u0000^\u01f2\u0001\u0000\u0000\u0000`\u01f4\u0001\u0000"+
		"\u0000\u0000b\u01f8\u0001\u0000\u0000\u0000d\u026b\u0001\u0000\u0000\u0000"+
		"f\u027b\u0001\u0000\u0000\u0000h\u027d\u0001\u0000\u0000\u0000j\u0280"+
		"\u0001\u0000\u0000\u0000l\u0282\u0001\u0000\u0000\u0000n\u028e\u0001\u0000"+
		"\u0000\u0000p\u0298\u0001\u0000\u0000\u0000r\u029e\u0001\u0000\u0000\u0000"+
		"t\u02cf\u0001\u0000\u0000\u0000v\u02d1\u0001\u0000\u0000\u0000x\u02d9"+
		"\u0001\u0000\u0000\u0000z\u02dd\u0001\u0000\u0000\u0000|\u02df\u0001\u0000"+
		"\u0000\u0000~\u02e3\u0001\u0000\u0000\u0000\u0080\u02ed\u0001\u0000\u0000"+
		"\u0000\u0082\u02f8\u0001\u0000\u0000\u0000\u0084\u030c\u0001\u0000\u0000"+
		"\u0000\u0086\u030f\u0001\u0000\u0000\u0000\u0088\u032d\u0001\u0000\u0000"+
		"\u0000\u008a\u0331\u0001\u0000\u0000\u0000\u008c\u0339\u0001\u0000\u0000"+
		"\u0000\u008e\u033e\u0001\u0000\u0000\u0000\u0090\u034c\u0001\u0000\u0000"+
		"\u0000\u0092\u0350\u0001\u0000\u0000\u0000\u0094\u0356\u0001\u0000\u0000"+
		"\u0000\u0096\u035a\u0001\u0000\u0000\u0000\u0098\u0362\u0001\u0000\u0000"+
		"\u0000\u009a\u036e\u0001\u0000\u0000\u0000\u009c\u0373\u0001\u0000\u0000"+
		"\u0000\u009e\u0375\u0001\u0000\u0000\u0000\u00a0\u0377\u0001\u0000\u0000"+
		"\u0000\u00a2\u039c\u0001\u0000\u0000\u0000\u00a4\u03b3\u0001\u0000\u0000"+
		"\u0000\u00a6\u03c4\u0001\u0000\u0000\u0000\u00a8\u03d5\u0001\u0000\u0000"+
		"\u0000\u00aa\u03e9\u0001\u0000\u0000\u0000\u00ac\u03eb\u0001\u0000\u0000"+
		"\u0000\u00ae\u03ef\u0001\u0000\u0000\u0000\u00b0\u03f1\u0001\u0000\u0000"+
		"\u0000\u00b2\u03f3\u0001\u0000\u0000\u0000\u00b4\u03f5\u0001\u0000\u0000"+
		"\u0000\u00b6\u03f7\u0001\u0000\u0000\u0000\u00b8\u03f9\u0001\u0000\u0000"+
		"\u0000\u00ba\u03fb\u0001\u0000\u0000\u0000\u00bc\u03fd\u0001\u0000\u0000"+
		"\u0000\u00be\u03ff\u0001\u0000\u0000\u0000\u00c0\u0404\u0001\u0000\u0000"+
		"\u0000\u00c2\u0408\u0001\u0000\u0000\u0000\u00c4\u040a\u0001\u0000\u0000"+
		"\u0000\u00c6\u040c\u0001\u0000\u0000\u0000\u00c8\u00c9\u0003\u0002\u0001"+
		"\u0000\u00c9\u0001\u0001\u0000\u0000\u0000\u00ca\u00cb\u0005:\u0000\u0000"+
		"\u00cb\u00cc\u0005?\u0000\u0000\u00cc\u00d0\u0005\n\u0000\u0000\u00cd"+
		"\u00cf\u0003\u0004\u0002\u0000\u00ce\u00cd\u0001\u0000\u0000\u0000\u00cf"+
		"\u00d2\u0001\u0000\u0000\u0000\u00d0\u00ce\u0001\u0000\u0000\u0000\u00d0"+
		"\u00d1\u0001\u0000\u0000\u0000\u00d1\u00d6\u0001\u0000\u0000\u0000\u00d2"+
		"\u00d0\u0001\u0000\u0000\u0000\u00d3\u00d5\u0003\n\u0005\u0000\u00d4\u00d3"+
		"\u0001\u0000\u0000\u0000\u00d5\u00d8\u0001\u0000\u0000\u0000\u00d6\u00d4"+
		"\u0001\u0000\u0000\u0000\u00d6\u00d7\u0001\u0000\u0000\u0000\u00d7\u00d9"+
		"\u0001\u0000\u0000\u0000\u00d8\u00d6\u0001\u0000\u0000\u0000\u00d9\u00da"+
		"\u0005\u000b\u0000\u0000\u00da\u0003\u0001\u0000\u0000\u0000\u00db\u00dc"+
		"\u0005;\u0000\u0000\u00dc\u00dd\u0003\u0006\u0003\u0000\u00dd\u00de\u0005"+
		"\u0006\u0000\u0000\u00de\u0005\u0001\u0000\u0000\u0000\u00df\u00e0\u0005"+
		"<\u0000\u0000\u00e0\u00e1\u0007\u0000\u0000\u0000\u00e1\u0007\u0001\u0000"+
		"\u0000\u0000\u00e2\u00e4\u0005\u0014\u0000\u0000\u00e3\u00e2\u0001\u0000"+
		"\u0000\u0000\u00e3\u00e4\u0001\u0000\u0000\u0000\u00e4\u00e5\u0001\u0000"+
		"\u0000\u0000\u00e5\u00ea\u0005?\u0000\u0000\u00e6\u00e7\u0005\u0014\u0000"+
		"\u0000\u00e7\u00e9\u0005?\u0000\u0000\u00e8\u00e6\u0001\u0000\u0000\u0000"+
		"\u00e9\u00ec\u0001\u0000\u0000\u0000\u00ea\u00e8\u0001\u0000\u0000\u0000"+
		"\u00ea\u00eb\u0001\u0000\u0000\u0000\u00eb\t\u0001\u0000\u0000\u0000\u00ec"+
		"\u00ea\u0001\u0000\u0000\u0000\u00ed\u00f0\u0003\u000e\u0007\u0000\u00ee"+
		"\u00f0\u0003\u0002\u0001\u0000\u00ef\u00ed\u0001\u0000\u0000\u0000\u00ef"+
		"\u00ee\u0001\u0000\u0000\u0000\u00f0\u000b\u0001\u0000\u0000\u0000\u00f1"+
		"\u00f2\u0007\u0001\u0000\u0000\u00f2\r\u0001\u0000\u0000\u0000\u00f3\u00f4"+
		"\u0003\u0018\f\u0000\u00f4\u000f\u0001\u0000\u0000\u0000\u00f5\u00f6\u0003"+
		"\u0012\t\u0000\u00f6\u00f7\u0003\u001a\r\u0000\u00f7\u0011\u0001\u0000"+
		"\u0000\u0000\u00f8\u00fb\u0003\u0014\n\u0000\u00f9\u00fb\u0003\u0018\f"+
		"\u0000\u00fa\u00f8\u0001\u0000\u0000\u0000\u00fa\u00f9\u0001\u0000\u0000"+
		"\u0000\u00fb\u0013\u0001\u0000\u0000\u0000\u00fc\u00ff\u0003\u0016\u000b"+
		"\u0000\u00fd\u00ff\u0003\b\u0004\u0000\u00fe\u00fc\u0001\u0000\u0000\u0000"+
		"\u00fe\u00fd\u0001\u0000\u0000\u0000\u00ff\u0015\u0001\u0000\u0000\u0000"+
		"\u0100\u0107\u0003\u001e\u000f\u0000\u0101\u0107\u0003@ \u0000\u0102\u0107"+
		"\u0003\u00b2Y\u0000\u0103\u0107\u0003\u00b4Z\u0000\u0104\u0107\u0003\u00b6"+
		"[\u0000\u0105\u0107\u0003\u00b8\\\u0000\u0106\u0100\u0001\u0000\u0000"+
		"\u0000\u0106\u0101\u0001\u0000\u0000\u0000\u0106\u0102\u0001\u0000\u0000"+
		"\u0000\u0106\u0103\u0001\u0000\u0000\u0000\u0106\u0104\u0001\u0000\u0000"+
		"\u0000\u0106\u0105\u0001\u0000\u0000\u0000\u0107\u0017\u0001\u0000\u0000"+
		"\u0000\u0108\u0110\u0003D\"\u0000\u0109\u0110\u0003P(\u0000\u010a\u0110"+
		"\u0003l6\u0000\u010b\u0110\u0003\u0082A\u0000\u010c\u0110\u0003\u0088"+
		"D\u0000\u010d\u0110\u0003\u00aaU\u0000\u010e\u0110\u0003\u0080@\u0000"+
		"\u010f\u0108\u0001\u0000\u0000\u0000\u010f\u0109\u0001\u0000\u0000\u0000"+
		"\u010f\u010a\u0001\u0000\u0000\u0000\u010f\u010b\u0001\u0000\u0000\u0000"+
		"\u010f\u010c\u0001\u0000\u0000\u0000\u010f\u010d\u0001\u0000\u0000\u0000"+
		"\u010f\u010e\u0001\u0000\u0000\u0000\u0110\u0019\u0001\u0000\u0000\u0000"+
		"\u0111\u0116\u0003\u001c\u000e\u0000\u0112\u0113\u0005\b\u0000\u0000\u0113"+
		"\u0115\u0003\u001c\u000e\u0000\u0114\u0112\u0001\u0000\u0000\u0000\u0115"+
		"\u0118\u0001\u0000\u0000\u0000\u0116\u0114\u0001\u0000\u0000\u0000\u0116"+
		"\u0117\u0001\u0000\u0000\u0000\u0117\u001b\u0001\u0000\u0000\u0000\u0118"+
		"\u0116\u0001\u0000\u0000\u0000\u0119\u011a\u0005?\u0000\u0000\u011a\u001d"+
		"\u0001\u0000\u0000\u0000\u011b\u011e\u0003 \u0010\u0000\u011c\u011e\u0003"+
		"\"\u0011\u0000\u011d\u011b\u0001\u0000\u0000\u0000\u011d\u011c\u0001\u0000"+
		"\u0000\u0000\u011e\u001f\u0001\u0000\u0000\u0000\u011f\u0128\u0003$\u0012"+
		"\u0000\u0120\u0128\u0003&\u0013\u0000\u0121\u0128\u0003(\u0014\u0000\u0122"+
		"\u0128\u0003*\u0015\u0000\u0123\u0128\u0003,\u0016\u0000\u0124\u0128\u0003"+
		"<\u001e\u0000\u0125\u0128\u0003>\u001f\u0000\u0126\u0128\u0003:\u001d"+
		"\u0000\u0127\u011f\u0001\u0000\u0000\u0000\u0127\u0120\u0001\u0000\u0000"+
		"\u0000\u0127\u0121\u0001\u0000\u0000\u0000\u0127\u0122\u0001\u0000\u0000"+
		"\u0000\u0127\u0123\u0001\u0000\u0000\u0000\u0127\u0124\u0001\u0000\u0000"+
		"\u0000\u0127\u0125\u0001\u0000\u0000\u0000\u0127\u0126\u0001\u0000\u0000"+
		"\u0000\u0128!\u0001\u0000\u0000\u0000\u0129\u0130\u0003.\u0017\u0000\u012a"+
		"\u0130\u00030\u0018\u0000\u012b\u0130\u00032\u0019\u0000\u012c\u0130\u0003"+
		"4\u001a\u0000\u012d\u0130\u00036\u001b\u0000\u012e\u0130\u00038\u001c"+
		"\u0000\u012f\u0129\u0001\u0000\u0000\u0000\u012f\u012a\u0001\u0000\u0000"+
		"\u0000\u012f\u012b\u0001\u0000\u0000\u0000\u012f\u012c\u0001\u0000\u0000"+
		"\u0000\u012f\u012d\u0001\u0000\u0000\u0000\u012f\u012e\u0001\u0000\u0000"+
		"\u0000\u0130#\u0001\u0000\u0000\u0000\u0131\u0132\u0005(\u0000\u0000\u0132"+
		"%\u0001\u0000\u0000\u0000\u0133\u0134\u0005)\u0000\u0000\u0134\'\u0001"+
		"\u0000\u0000\u0000\u0135\u0136\u0005*\u0000\u0000\u0136)\u0001\u0000\u0000"+
		"\u0000\u0137\u0138\u0005+\u0000\u0000\u0138+\u0001\u0000\u0000\u0000\u0139"+
		"\u013a\u0005,\u0000\u0000\u013a-\u0001\u0000\u0000\u0000\u013b\u013c\u0005"+
		"-\u0000\u0000\u013c/\u0001\u0000\u0000\u0000\u013d\u013e\u0005.\u0000"+
		"\u0000\u013e1\u0001\u0000\u0000\u0000\u013f\u0140\u0005/\u0000\u0000\u0140"+
		"3\u0001\u0000\u0000\u0000\u0141\u0142\u00050\u0000\u0000\u01425\u0001"+
		"\u0000\u0000\u0000\u0143\u0144\u00051\u0000\u0000\u01447\u0001\u0000\u0000"+
		"\u0000\u0145\u0146\u00052\u0000\u0000\u01469\u0001\u0000\u0000\u0000\u0147"+
		"\u0148\u00053\u0000\u0000\u0148;\u0001\u0000\u0000\u0000\u0149\u014a\u0005"+
		"4\u0000\u0000\u014a=\u0001\u0000\u0000\u0000\u014b\u014c\u00055\u0000"+
		"\u0000\u014c?\u0001\u0000\u0000\u0000\u014d\u014e\u0005#\u0000\u0000\u014e"+
		"\u0151\u0005\f\u0000\u0000\u014f\u0152\u0003\f\u0006\u0000\u0150\u0152"+
		"\u0005?\u0000\u0000\u0151\u014f\u0001\u0000\u0000\u0000\u0151\u0150\u0001"+
		"\u0000\u0000\u0000\u0152\u0153\u0001\u0000\u0000\u0000\u0153\u0154\u0005"+
		"\r\u0000\u0000\u0154A\u0001\u0000\u0000\u0000\u0155\u0156\u0005#\u0000"+
		"\u0000\u0156C\u0001\u0000\u0000\u0000\u0157\u0158\u0005$\u0000\u0000\u0158"+
		"\u015d\u0005?\u0000\u0000\u0159\u015a\u0005\u000e\u0000\u0000\u015a\u015b"+
		"\u0003F#\u0000\u015b\u015c\u0005\u000f\u0000\u0000\u015c\u015e\u0001\u0000"+
		"\u0000\u0000\u015d\u0159\u0001\u0000\u0000\u0000\u015d\u015e\u0001\u0000"+
		"\u0000\u0000\u015e\u015f\u0001\u0000\u0000\u0000\u015f\u0160\u0005\n\u0000"+
		"\u0000\u0160\u0161\u0003H$\u0000\u0161\u0162\u0005\u000b\u0000\u0000\u0162"+
		"E\u0001\u0000\u0000\u0000\u0163\u016e\u0003$\u0012\u0000\u0164\u016e\u0003"+
		"&\u0013\u0000\u0165\u016e\u0003(\u0014\u0000\u0166\u016e\u0003*\u0015"+
		"\u0000\u0167\u016e\u0003,\u0016\u0000\u0168\u016e\u0003\"\u0011\u0000"+
		"\u0169\u016e\u0003\u00b2Y\u0000\u016a\u016e\u0003\u00b4Z\u0000\u016b\u016e"+
		"\u0003\u00b6[\u0000\u016c\u016e\u0003\u001c\u000e\u0000\u016d\u0163\u0001"+
		"\u0000\u0000\u0000\u016d\u0164\u0001\u0000\u0000\u0000\u016d\u0165\u0001"+
		"\u0000\u0000\u0000\u016d\u0166\u0001\u0000\u0000\u0000\u016d\u0167\u0001"+
		"\u0000\u0000\u0000\u016d\u0168\u0001\u0000\u0000\u0000\u016d\u0169\u0001"+
		"\u0000\u0000\u0000\u016d\u016a\u0001\u0000\u0000\u0000\u016d\u016b\u0001"+
		"\u0000\u0000\u0000\u016d\u016c\u0001\u0000\u0000\u0000\u016eG\u0001\u0000"+
		"\u0000\u0000\u016f\u0171\u0003J%\u0000\u0170\u016f\u0001\u0000\u0000\u0000"+
		"\u0171\u0174\u0001\u0000\u0000\u0000\u0172\u0170\u0001\u0000\u0000\u0000"+
		"\u0172\u0173\u0001\u0000\u0000\u0000\u0173\u0175\u0001\u0000\u0000\u0000"+
		"\u0174\u0172\u0001\u0000\u0000\u0000\u0175\u0176\u0003L&\u0000\u0176I"+
		"\u0001\u0000\u0000\u0000\u0177\u0178\u0003N\'\u0000\u0178\u0179\u0005"+
		"\b\u0000\u0000\u0179K\u0001\u0000\u0000\u0000\u017a\u017b\u0003N\'\u0000"+
		"\u017bM\u0001\u0000\u0000\u0000\u017c\u0184\u0005?\u0000\u0000\u017d\u0180"+
		"\u0005\u000e\u0000\u0000\u017e\u0181\u0003\u00c0`\u0000\u017f\u0181\u0003"+
		"\u00c4b\u0000\u0180\u017e\u0001\u0000\u0000\u0000\u0180\u017f\u0001\u0000"+
		"\u0000\u0000\u0181\u0182\u0001\u0000\u0000\u0000\u0182\u0183\u0005\u000f"+
		"\u0000\u0000\u0183\u0185\u0001\u0000\u0000\u0000\u0184\u017d\u0001\u0000"+
		"\u0000\u0000\u0184\u0185\u0001\u0000\u0000\u0000\u0185O\u0001\u0000\u0000"+
		"\u0000\u0186\u0187\u0005%\u0000\u0000\u0187\u018a\u0005?\u0000\u0000\u0188"+
		"\u0189\u0005&\u0000\u0000\u0189\u018b\u0003\b\u0004\u0000\u018a\u0188"+
		"\u0001\u0000\u0000\u0000\u018a\u018b\u0001\u0000\u0000\u0000\u018b\u0190"+
		"\u0001\u0000\u0000\u0000\u018c\u018d\u0005\f\u0000\u0000\u018d\u018e\u0003"+
		"R)\u0000\u018e\u018f\u0005\r\u0000\u0000\u018f\u0191\u0001\u0000\u0000"+
		"\u0000\u0190\u018c\u0001\u0000\u0000\u0000\u0190\u0191\u0001\u0000\u0000"+
		"\u0000\u0191\u0192\u0001\u0000\u0000\u0000\u0192\u0193\u0005\n\u0000\u0000"+
		"\u0193\u0194\u0003T*\u0000\u0194\u0195\u0005\u000b\u0000\u0000\u0195Q"+
		"\u0001\u0000\u0000\u0000\u0196\u0197\u0003\u00c2a\u0000\u0197S\u0001\u0000"+
		"\u0000\u0000\u0198\u019a\u0003V+\u0000\u0199\u0198\u0001\u0000\u0000\u0000"+
		"\u019a\u019d\u0001\u0000\u0000\u0000\u019b\u0199\u0001\u0000\u0000\u0000"+
		"\u019b\u019c\u0001\u0000\u0000\u0000\u019c\u019f\u0001\u0000\u0000\u0000"+
		"\u019d\u019b\u0001\u0000\u0000\u0000\u019e\u01a0\u0003z=\u0000\u019f\u019e"+
		"\u0001\u0000\u0000\u0000\u019f\u01a0\u0001\u0000\u0000\u0000\u01a0U\u0001"+
		"\u0000\u0000\u0000\u01a1\u01a2\u0003\u0012\t\u0000\u01a2\u01a3\u0003\u001a"+
		"\r\u0000\u01a3\u01a4\u0005\u0006\u0000\u0000\u01a4\u01c1\u0001\u0000\u0000"+
		"\u0000\u01a5\u01a6\u0003X,\u0000\u01a6\u01a7\u0005\u0006\u0000\u0000\u01a7"+
		"\u01c1\u0001\u0000\u0000\u0000\u01a8\u01a9\u0003Z-\u0000\u01a9\u01aa\u0005"+
		"\u0006\u0000\u0000\u01aa\u01c1\u0001\u0000\u0000\u0000\u01ab\u01ac\u0003"+
		"\\.\u0000\u01ac\u01ad\u0005\u0006\u0000\u0000\u01ad\u01c1\u0001\u0000"+
		"\u0000\u0000\u01ae\u01af\u0003^/\u0000\u01af\u01b0\u0005\u0006\u0000\u0000"+
		"\u01b0\u01c1\u0001\u0000\u0000\u0000\u01b1\u01b2\u0003`0\u0000\u01b2\u01b3"+
		"\u0005\u0006\u0000\u0000\u01b3\u01c1\u0001\u0000\u0000\u0000\u01b4\u01b5"+
		"\u0003b1\u0000\u01b5\u01b6\u0005\u0006\u0000\u0000\u01b6\u01c1\u0001\u0000"+
		"\u0000\u0000\u01b7\u01b8\u0003d2\u0000\u01b8\u01b9\u0005\u0006\u0000\u0000"+
		"\u01b9\u01c1\u0001\u0000\u0000\u0000\u01ba\u01bb\u0003f3\u0000\u01bb\u01bc"+
		"\u0005\u0006\u0000\u0000\u01bc\u01c1\u0001\u0000\u0000\u0000\u01bd\u01be"+
		"\u0003h4\u0000\u01be\u01bf\u0005\u0006\u0000\u0000\u01bf\u01c1\u0001\u0000"+
		"\u0000\u0000\u01c0\u01a1\u0001\u0000\u0000\u0000\u01c0\u01a5\u0001\u0000"+
		"\u0000\u0000\u01c0\u01a8\u0001\u0000\u0000\u0000\u01c0\u01ab\u0001\u0000"+
		"\u0000\u0000\u01c0\u01ae\u0001\u0000\u0000\u0000\u01c0\u01b1\u0001\u0000"+
		"\u0000\u0000\u01c0\u01b4\u0001\u0000\u0000\u0000\u01c0\u01b7\u0001\u0000"+
		"\u0000\u0000\u01c0\u01ba\u0001\u0000\u0000\u0000\u01c0\u01bd\u0001\u0000"+
		"\u0000\u0000\u01c1W\u0001\u0000\u0000\u0000\u01c2\u01c3\u0003\"\u0011"+
		"\u0000\u01c3\u01c4\u0003\u001c\u000e\u0000\u01c4\u01c5\u0005\t\u0000\u0000"+
		"\u01c5\u01c6\u0003\u00c2a\u0000\u01c6Y\u0001\u0000\u0000\u0000\u01c7\u01c8"+
		"\u0003 \u0010\u0000\u01c8\u01c9\u0003\u001c\u000e\u0000\u01c9\u01ca\u0005"+
		"\t\u0000\u0000\u01ca\u01cb\u0003\u00c0`\u0000\u01cb[\u0001\u0000\u0000"+
		"\u0000\u01cc\u01cd\u0003\u00b2Y\u0000\u01cd\u01ce\u0003\u001c\u000e\u0000"+
		"\u01ce\u01cf\u0005\t\u0000\u0000\u01cf\u01d0\u0003\u00c4b\u0000\u01d0"+
		"\u01e1\u0001\u0000\u0000\u0000\u01d1\u01d2\u0003\u00b4Z\u0000\u01d2\u01d3"+
		"\u0003\u001c\u000e\u0000\u01d3\u01d4\u0005\t\u0000\u0000\u01d4\u01d5\u0003"+
		"\u00c4b\u0000\u01d5\u01e1\u0001\u0000\u0000\u0000\u01d6\u01d7\u0003\u00b6"+
		"[\u0000\u01d7\u01d8\u0003\u001c\u000e\u0000\u01d8\u01d9\u0005\t\u0000"+
		"\u0000\u01d9\u01da\u0003\u00c4b\u0000\u01da\u01e1\u0001\u0000\u0000\u0000"+
		"\u01db\u01dc\u0003\u00b8\\\u0000\u01dc\u01dd\u0003\u001c\u000e\u0000\u01dd"+
		"\u01de\u0005\t\u0000\u0000\u01de\u01df\u0003\u00c4b\u0000\u01df\u01e1"+
		"\u0001\u0000\u0000\u0000\u01e0\u01cc\u0001\u0000\u0000\u0000\u01e0\u01d1"+
		"\u0001\u0000\u0000\u0000\u01e0\u01d6\u0001\u0000\u0000\u0000\u01e0\u01db"+
		"\u0001\u0000\u0000\u0000\u01e1]\u0001\u0000\u0000\u0000\u01e2\u01e3\u0003"+
		"\u00b2Y\u0000\u01e3\u01e4\u0003\u001c\u000e\u0000\u01e4\u01e5\u0003j5"+
		"\u0000\u01e5\u01f3\u0001\u0000\u0000\u0000\u01e6\u01e7\u0003\u00b4Z\u0000"+
		"\u01e7\u01e8\u0003\u001c\u000e\u0000\u01e8\u01e9\u0003j5\u0000\u01e9\u01f3"+
		"\u0001\u0000\u0000\u0000\u01ea\u01eb\u0003\u00b6[\u0000\u01eb\u01ec\u0003"+
		"\u001c\u000e\u0000\u01ec\u01ed\u0003j5\u0000\u01ed\u01f3\u0001\u0000\u0000"+
		"\u0000\u01ee\u01ef\u0003\u00b8\\\u0000\u01ef\u01f0\u0003\u001c\u000e\u0000"+
		"\u01f0\u01f1\u0003j5\u0000\u01f1\u01f3\u0001\u0000\u0000\u0000\u01f2\u01e2"+
		"\u0001\u0000\u0000\u0000\u01f2\u01e6\u0001\u0000\u0000\u0000\u01f2\u01ea"+
		"\u0001\u0000\u0000\u0000\u01f2\u01ee\u0001\u0000\u0000\u0000\u01f3_\u0001"+
		"\u0000\u0000\u0000\u01f4\u01f5\u0003@ \u0000\u01f5\u01f6\u0003\u001c\u000e"+
		"\u0000\u01f6\u01f7\u0003j5\u0000\u01f7a\u0001\u0000\u0000\u0000\u01f8"+
		"\u01f9\u0003\b\u0004\u0000\u01f9\u01fa\u0003\u001c\u000e\u0000\u01fa\u01fb"+
		"\u0005\t\u0000\u0000\u01fb\u01fc\u0005?\u0000\u0000\u01fcc\u0001\u0000"+
		"\u0000\u0000\u01fd\u01fe\u0003$\u0012\u0000\u01fe\u0201\u0005\f\u0000"+
		"\u0000\u01ff\u0202\u0003\f\u0006\u0000\u0200\u0202\u0005?\u0000\u0000"+
		"\u0201\u01ff\u0001\u0000\u0000\u0000\u0201\u0200\u0001\u0000\u0000\u0000"+
		"\u0202\u0203\u0001\u0000\u0000\u0000\u0203\u0204\u0005\r\u0000\u0000\u0204"+
		"\u0206\u0003\u001c\u000e\u0000\u0205\u0207\u0003j5\u0000\u0206\u0205\u0001"+
		"\u0000\u0000\u0000\u0206\u0207\u0001\u0000\u0000\u0000\u0207\u026c\u0001"+
		"\u0000\u0000\u0000\u0208\u0209\u0003&\u0013\u0000\u0209\u020c\u0005\f"+
		"\u0000\u0000\u020a\u020d\u0003\f\u0006\u0000\u020b\u020d\u0005?\u0000"+
		"\u0000\u020c\u020a\u0001\u0000\u0000\u0000\u020c\u020b\u0001\u0000\u0000"+
		"\u0000\u020d\u020e\u0001\u0000\u0000\u0000\u020e\u020f\u0005\r\u0000\u0000"+
		"\u020f\u0211\u0003\u001c\u000e\u0000\u0210\u0212\u0003j5\u0000\u0211\u0210"+
		"\u0001\u0000\u0000\u0000\u0211\u0212\u0001\u0000\u0000\u0000\u0212\u026c"+
		"\u0001\u0000\u0000\u0000\u0213\u0214\u0003(\u0014\u0000\u0214\u0217\u0005"+
		"\f\u0000\u0000\u0215\u0218\u0003\f\u0006\u0000\u0216\u0218\u0005?\u0000"+
		"\u0000\u0217\u0215\u0001\u0000\u0000\u0000\u0217\u0216\u0001\u0000\u0000"+
		"\u0000\u0218\u0219\u0001\u0000\u0000\u0000\u0219\u021a\u0005\r\u0000\u0000"+
		"\u021a\u021c\u0003\u001c\u000e\u0000\u021b\u021d\u0003j5\u0000\u021c\u021b"+
		"\u0001\u0000\u0000\u0000\u021c\u021d\u0001\u0000\u0000\u0000\u021d\u026c"+
		"\u0001\u0000\u0000\u0000\u021e\u021f\u0003*\u0015\u0000\u021f\u0222\u0005"+
		"\f\u0000\u0000\u0220\u0223\u0003\f\u0006\u0000\u0221\u0223\u0005?\u0000"+
		"\u0000\u0222\u0220\u0001\u0000\u0000\u0000\u0222\u0221\u0001\u0000\u0000"+
		"\u0000\u0223\u0224\u0001\u0000\u0000\u0000\u0224\u0225\u0005\r\u0000\u0000"+
		"\u0225\u0227\u0003\u001c\u000e\u0000\u0226\u0228\u0003j5\u0000\u0227\u0226"+
		"\u0001\u0000\u0000\u0000\u0227\u0228\u0001\u0000\u0000\u0000\u0228\u026c"+
		"\u0001\u0000\u0000\u0000\u0229\u022a\u0003,\u0016\u0000\u022a\u022d\u0005"+
		"\f\u0000\u0000\u022b\u022e\u0003\f\u0006\u0000\u022c\u022e\u0005?\u0000"+
		"\u0000\u022d\u022b\u0001\u0000\u0000\u0000\u022d\u022c\u0001\u0000\u0000"+
		"\u0000\u022e\u022f\u0001\u0000\u0000\u0000\u022f\u0230\u0005\r\u0000\u0000"+
		"\u0230\u0232\u0003\u001c\u000e\u0000\u0231\u0233\u0003j5\u0000\u0232\u0231"+
		"\u0001\u0000\u0000\u0000\u0232\u0233\u0001\u0000\u0000\u0000\u0233\u026c"+
		"\u0001\u0000\u0000\u0000\u0234\u0235\u0003.\u0017\u0000\u0235\u0238\u0005"+
		"\f\u0000\u0000\u0236\u0239\u0003\f\u0006\u0000\u0237\u0239\u0005?\u0000"+
		"\u0000\u0238\u0236\u0001\u0000\u0000\u0000\u0238\u0237\u0001\u0000\u0000"+
		"\u0000\u0239\u023a\u0001\u0000\u0000\u0000\u023a\u023b\u0005\r\u0000\u0000"+
		"\u023b\u023d\u0003\u001c\u000e\u0000\u023c\u023e\u0003j5\u0000\u023d\u023c"+
		"\u0001\u0000\u0000\u0000\u023d\u023e\u0001\u0000\u0000\u0000\u023e\u026c"+
		"\u0001\u0000\u0000\u0000\u023f\u0240\u00030\u0018\u0000\u0240\u0243\u0005"+
		"\f\u0000\u0000\u0241\u0244\u0003\f\u0006\u0000\u0242\u0244\u0005?\u0000"+
		"\u0000\u0243\u0241\u0001\u0000\u0000\u0000\u0243\u0242\u0001\u0000\u0000"+
		"\u0000\u0244\u0245\u0001\u0000\u0000\u0000\u0245\u0246\u0005\r\u0000\u0000"+
		"\u0246\u0248\u0003\u001c\u000e\u0000\u0247\u0249\u0003j5\u0000\u0248\u0247"+
		"\u0001\u0000\u0000\u0000\u0248\u0249\u0001\u0000\u0000\u0000\u0249\u026c"+
		"\u0001\u0000\u0000\u0000\u024a\u024b\u00032\u0019\u0000\u024b\u024e\u0005"+
		"\f\u0000\u0000\u024c\u024f\u0003\f\u0006\u0000\u024d\u024f\u0005?\u0000"+
		"\u0000\u024e\u024c\u0001\u0000\u0000\u0000\u024e\u024d\u0001\u0000\u0000"+
		"\u0000\u024f\u0250\u0001\u0000\u0000\u0000\u0250\u0251\u0005\r\u0000\u0000"+
		"\u0251\u0253\u0003\u001c\u000e\u0000\u0252\u0254\u0003j5\u0000\u0253\u0252"+
		"\u0001\u0000\u0000\u0000\u0253\u0254\u0001\u0000\u0000\u0000\u0254\u026c"+
		"\u0001\u0000\u0000\u0000\u0255\u0256\u00034\u001a\u0000\u0256\u0259\u0005"+
		"\f\u0000\u0000\u0257\u025a\u0003\f\u0006\u0000\u0258\u025a\u0005?\u0000"+
		"\u0000\u0259\u0257\u0001\u0000\u0000\u0000\u0259\u0258\u0001\u0000\u0000"+
		"\u0000\u025a\u025b\u0001\u0000\u0000\u0000\u025b\u025c\u0005\r\u0000\u0000"+
		"\u025c\u025e\u0003\u001c\u000e\u0000\u025d\u025f\u0003j5\u0000\u025e\u025d"+
		"\u0001\u0000\u0000\u0000\u025e\u025f\u0001\u0000\u0000\u0000\u025f\u026c"+
		"\u0001\u0000\u0000\u0000\u0260\u0261\u00036\u001b\u0000\u0261\u0264\u0005"+
		"\f\u0000\u0000\u0262\u0265\u0003\f\u0006\u0000\u0263\u0265\u0005?\u0000"+
		"\u0000\u0264\u0262\u0001\u0000\u0000\u0000\u0264\u0263\u0001\u0000\u0000"+
		"\u0000\u0265\u0266\u0001\u0000\u0000\u0000\u0266\u0267\u0005\r\u0000\u0000"+
		"\u0267\u0269\u0003\u001c\u000e\u0000\u0268\u026a\u0003j5\u0000\u0269\u0268"+
		"\u0001\u0000\u0000\u0000\u0269\u026a\u0001\u0000\u0000\u0000\u026a\u026c"+
		"\u0001\u0000\u0000\u0000\u026b\u01fd\u0001\u0000\u0000\u0000\u026b\u0208"+
		"\u0001\u0000\u0000\u0000\u026b\u0213\u0001\u0000\u0000\u0000\u026b\u021e"+
		"\u0001\u0000\u0000\u0000\u026b\u0229\u0001\u0000\u0000\u0000\u026b\u0234"+
		"\u0001\u0000\u0000\u0000\u026b\u023f\u0001\u0000\u0000\u0000\u026b\u024a"+
		"\u0001\u0000\u0000\u0000\u026b\u0255\u0001\u0000\u0000\u0000\u026b\u0260"+
		"\u0001\u0000\u0000\u0000\u026ce\u0001\u0000\u0000\u0000\u026d\u026e\u0003"+
		"<\u001e\u0000\u026e\u026f\u0005\f\u0000\u0000\u026f\u0270\u0005\r\u0000"+
		"\u0000\u0270\u0272\u0003\u001c\u000e\u0000\u0271\u0273\u0003j5\u0000\u0272"+
		"\u0271\u0001\u0000\u0000\u0000\u0272\u0273\u0001\u0000\u0000\u0000\u0273"+
		"\u027c\u0001\u0000\u0000\u0000\u0274\u0275\u0003>\u001f\u0000\u0275\u0276"+
		"\u0005\f\u0000\u0000\u0276\u0277\u0005\r\u0000\u0000\u0277\u0279\u0003"+
		"\u001c\u000e\u0000\u0278\u027a\u0003j5\u0000\u0279\u0278\u0001\u0000\u0000"+
		"\u0000\u0279\u027a\u0001\u0000\u0000\u0000\u027a\u027c\u0001\u0000\u0000"+
		"\u0000\u027b\u026d\u0001\u0000\u0000\u0000\u027b\u0274\u0001\u0000\u0000"+
		"\u0000\u027cg\u0001\u0000\u0000\u0000\u027d\u027e\u0003\u00acV\u0000\u027e"+
		"\u027f\u0003\u001a\r\u0000\u027fi\u0001\u0000\u0000\u0000\u0280\u0281"+
		"\u0005\u0001\u0000\u0000\u0281k\u0001\u0000\u0000\u0000\u0282\u0284\u0005"+
		"\u001e\u0000\u0000\u0283\u0285\u0003n7\u0000\u0284\u0283\u0001\u0000\u0000"+
		"\u0000\u0284\u0285\u0001\u0000\u0000\u0000\u0285\u0286\u0001\u0000\u0000"+
		"\u0000\u0286\u0288\u0005?\u0000\u0000\u0287\u0289\u0003p8\u0000\u0288"+
		"\u0287\u0001\u0000\u0000\u0000\u0288\u0289\u0001\u0000\u0000\u0000\u0289"+
		"\u028a\u0001\u0000\u0000\u0000\u028a\u028b\u0005\n\u0000\u0000\u028b\u028c"+
		"\u0003r9\u0000\u028c\u028d\u0005\u000b\u0000\u0000\u028dm\u0001\u0000"+
		"\u0000\u0000\u028e\u028f\u0005\u0012\u0000\u0000\u028f\u0290\u0003\"\u0011"+
		"\u0000\u0290\u0291\u0005\b\u0000\u0000\u0291\u0294\u0003\"\u0011\u0000"+
		"\u0292\u0293\u0005\b\u0000\u0000\u0293\u0295\u0003\u00c2a\u0000\u0294"+
		"\u0292\u0001\u0000\u0000\u0000\u0294\u0295\u0001\u0000\u0000\u0000\u0295"+
		"\u0296\u0001\u0000\u0000\u0000\u0296\u0297\u0005\u0013\u0000\u0000\u0297"+
		"o\u0001\u0000\u0000\u0000\u0298\u0299\u0005\u001f\u0000\u0000\u0299\u029a"+
		"\u0003\u001c\u000e\u0000\u029aq\u0001\u0000\u0000\u0000\u029b\u029d\u0003"+
		"t:\u0000\u029c\u029b\u0001\u0000\u0000\u0000\u029d\u02a0\u0001\u0000\u0000"+
		"\u0000\u029e\u029c\u0001\u0000\u0000\u0000\u029e\u029f\u0001\u0000\u0000"+
		"\u0000\u029f\u02a2\u0001\u0000\u0000\u0000\u02a0\u029e\u0001\u0000\u0000"+
		"\u0000\u02a1\u02a3\u0003x<\u0000\u02a2\u02a1\u0001\u0000\u0000\u0000\u02a2"+
		"\u02a3\u0001\u0000\u0000\u0000\u02a3s\u0001\u0000\u0000\u0000\u02a4\u02a6"+
		"\u0005\"\u0000\u0000\u02a5\u02a4\u0001\u0000\u0000\u0000\u02a5\u02a6\u0001"+
		"\u0000\u0000\u0000\u02a6\u02a7\u0001\u0000\u0000\u0000\u02a7\u02a8\u0003"+
		"\u0012\t\u0000\u02a8\u02a9\u0003\u001a\r\u0000\u02a9\u02aa\u0005\u0006"+
		"\u0000\u0000\u02aa\u02d0\u0001\u0000\u0000\u0000\u02ab\u02ac\u0003X,\u0000"+
		"\u02ac\u02ad\u0005\u0006\u0000\u0000\u02ad\u02d0\u0001\u0000\u0000\u0000"+
		"\u02ae\u02af\u0003Z-\u0000\u02af\u02b0\u0005\u0006\u0000\u0000\u02b0\u02d0"+
		"\u0001\u0000\u0000\u0000\u02b1\u02b2\u0003`0\u0000\u02b2\u02b3\u0005\u0006"+
		"\u0000\u0000\u02b3\u02d0\u0001\u0000\u0000\u0000\u02b4\u02b5\u0003v;\u0000"+
		"\u02b5\u02b6\u0005\u0006\u0000\u0000\u02b6\u02d0\u0001\u0000\u0000\u0000"+
		"\u02b7\u02b9\u0005\"\u0000\u0000\u02b8\u02b7\u0001\u0000\u0000\u0000\u02b8"+
		"\u02b9\u0001\u0000\u0000\u0000\u02b9\u02ba\u0001\u0000\u0000\u0000\u02ba"+
		"\u02bb\u0003d2\u0000\u02bb\u02bc\u0005\u0006\u0000\u0000\u02bc\u02d0\u0001"+
		"\u0000\u0000\u0000\u02bd\u02bf\u0005\"\u0000\u0000\u02be\u02bd\u0001\u0000"+
		"\u0000\u0000\u02be\u02bf\u0001\u0000\u0000\u0000\u02bf\u02c0\u0001\u0000"+
		"\u0000\u0000\u02c0\u02c1\u0003f3\u0000\u02c1\u02c2\u0005\u0006\u0000\u0000"+
		"\u02c2\u02d0\u0001\u0000\u0000\u0000\u02c3\u02c5\u0005\"\u0000\u0000\u02c4"+
		"\u02c3\u0001\u0000\u0000\u0000\u02c4\u02c5\u0001\u0000\u0000\u0000\u02c5"+
		"\u02c6\u0001\u0000\u0000\u0000\u02c6\u02c7\u0003h4\u0000\u02c7\u02c8\u0005"+
		"\u0006\u0000\u0000\u02c8\u02d0\u0001\u0000\u0000\u0000\u02c9\u02cb\u0005"+
		"\"\u0000\u0000\u02ca\u02c9\u0001\u0000\u0000\u0000\u02ca\u02cb\u0001\u0000"+
		"\u0000\u0000\u02cb\u02cc\u0001\u0000\u0000\u0000\u02cc\u02cd\u0003~?\u0000"+
		"\u02cd\u02ce\u0005\u0006\u0000\u0000\u02ce\u02d0\u0001\u0000\u0000\u0000"+
		"\u02cf\u02a5\u0001\u0000\u0000\u0000\u02cf\u02ab\u0001\u0000\u0000\u0000"+
		"\u02cf\u02ae\u0001\u0000\u0000\u0000\u02cf\u02b1\u0001\u0000\u0000\u0000"+
		"\u02cf\u02b4\u0001\u0000\u0000\u0000\u02cf\u02b8\u0001\u0000\u0000\u0000"+
		"\u02cf\u02be\u0001\u0000\u0000\u0000\u02cf\u02c4\u0001\u0000\u0000\u0000"+
		"\u02cf\u02ca\u0001\u0000\u0000\u0000\u02d0u\u0001\u0000\u0000\u0000\u02d1"+
		"\u02d2\u0003\u0012\t\u0000\u02d2\u02d3\u0003\u001c\u000e\u0000\u02d3\u02d6"+
		"\u0005\t\u0000\u0000\u02d4\u02d7\u0005?\u0000\u0000\u02d5\u02d7\u0003"+
		"\u00c0`\u0000\u02d6\u02d4\u0001\u0000\u0000\u0000\u02d6\u02d5\u0001\u0000"+
		"\u0000\u0000\u02d7w\u0001\u0000\u0000\u0000\u02d8\u02da\u0005\"\u0000"+
		"\u0000\u02d9\u02d8\u0001\u0000\u0000\u0000\u02d9\u02da\u0001\u0000\u0000"+
		"\u0000\u02da\u02db\u0001\u0000\u0000\u0000\u02db\u02dc\u0003|>\u0000\u02dc"+
		"y\u0001\u0000\u0000\u0000\u02dd\u02de\u0003|>\u0000\u02de{\u0001\u0000"+
		"\u0000\u0000\u02df\u02e0\u0003B!\u0000\u02e0\u02e1\u0003\u001a\r\u0000"+
		"\u02e1\u02e2\u0005\u0006\u0000\u0000\u02e2}\u0001\u0000\u0000\u0000\u02e3"+
		"\u02e4\u0003\u001c\u000e\u0000\u02e4\u02e5\u0005\u0012\u0000\u0000\u02e5"+
		"\u02e8\u0003\u001c\u000e\u0000\u02e6\u02e7\u0005\b\u0000\u0000\u02e7\u02e9"+
		"\u0003\u001c\u000e\u0000\u02e8\u02e6\u0001\u0000\u0000\u0000\u02e8\u02e9"+
		"\u0001\u0000\u0000\u0000\u02e9\u02ea\u0001\u0000\u0000\u0000\u02ea\u02eb"+
		"\u0005\u0013\u0000\u0000\u02eb\u02ec\u0003\u001c\u000e\u0000\u02ec\u007f"+
		"\u0001\u0000\u0000\u0000\u02ed\u02ee\u0005!\u0000\u0000\u02ee\u02ef\u0005"+
		"?\u0000\u0000\u02ef\u02f0\u0005\u0012\u0000\u0000\u02f0\u02f1\u0003\b"+
		"\u0004\u0000\u02f1\u02f2\u0005\b\u0000\u0000\u02f2\u02f3\u0003\b\u0004"+
		"\u0000\u02f3\u02f4\u0005\u0013\u0000\u0000\u02f4\u02f5\u0005\u001f\u0000"+
		"\u0000\u02f5\u02f6\u0003\b\u0004\u0000\u02f6\u02f7\u0005\u0006\u0000\u0000"+
		"\u02f7\u0081\u0001\u0000\u0000\u0000\u02f8\u02f9\u00056\u0000\u0000\u02f9"+
		"\u02fa\u0005?\u0000\u0000\u02fa\u02fb\u0005\u001a\u0000\u0000\u02fb\u02fe"+
		"\u0005\u000e\u0000\u0000\u02fc\u02ff\u0005-\u0000\u0000\u02fd\u02ff\u0003"+
		"\b\u0004\u0000\u02fe\u02fc\u0001\u0000\u0000\u0000\u02fe\u02fd\u0001\u0000"+
		"\u0000\u0000\u02ff\u0300\u0001\u0000\u0000\u0000\u0300\u0303\u0005\u000f"+
		"\u0000\u0000\u0301\u0302\u0005&\u0000\u0000\u0302\u0304\u0003\b\u0004"+
		"\u0000\u0303\u0301\u0001\u0000\u0000\u0000\u0303\u0304\u0001\u0000\u0000"+
		"\u0000\u0304\u0305\u0001\u0000\u0000\u0000\u0305\u0306\u0005\n\u0000\u0000"+
		"\u0306\u0307\u0003\u0084B\u0000\u0307\u0308\u0005\u000b\u0000\u0000\u0308"+
		"\u0083\u0001\u0000\u0000\u0000\u0309\u030b\u0003\u0086C\u0000\u030a\u0309"+
		"\u0001\u0000\u0000\u0000\u030b\u030e\u0001\u0000\u0000\u0000\u030c\u030a"+
		"\u0001\u0000\u0000\u0000\u030c\u030d\u0001\u0000\u0000\u0000\u030d\u0085"+
		"\u0001\u0000\u0000\u0000\u030e\u030c\u0001\u0000\u0000\u0000\u030f\u0312"+
		"\u0005\u001c\u0000\u0000\u0310\u0313\u0003\u00c2a\u0000\u0311\u0313\u0005"+
		"?\u0000\u0000\u0312\u0310\u0001\u0000\u0000\u0000\u0312\u0311\u0001\u0000"+
		"\u0000\u0000\u0313\u0314\u0001\u0000\u0000\u0000\u0314\u0315\u0005\u0007"+
		"\u0000\u0000\u0315\u0316\u0003V+\u0000\u0316\u0087\u0001\u0000\u0000\u0000"+
		"\u0317\u0318\u00057\u0000\u0000\u0318\u0319\u0005?\u0000\u0000\u0319\u031a"+
		"\u0005\u001a\u0000\u0000\u031a\u031b\u0005\u000e\u0000\u0000\u031b\u031c"+
		"\u0003\u008aE\u0000\u031c\u031d\u0005\u000f\u0000\u0000\u031d\u031e\u0005"+
		"\u001b\u0000\u0000\u031e\u031f\u0003\u008cF\u0000\u031f\u0320\u0005\n"+
		"\u0000\u0000\u0320\u0321\u0003\u008eG\u0000\u0321\u0322\u0005\u000b\u0000"+
		"\u0000\u0322\u032e\u0001\u0000\u0000\u0000\u0323\u0324\u00057\u0000\u0000"+
		"\u0324\u0325\u0005?\u0000\u0000\u0325\u0326\u0005\u001a\u0000\u0000\u0326"+
		"\u0327\u0005\u000e\u0000\u0000\u0327\u0328\u0003\u008aE\u0000\u0328\u0329"+
		"\u0005\u000f\u0000\u0000\u0329\u032a\u0005\n\u0000\u0000\u032a\u032b\u0003"+
		"\u0090H\u0000\u032b\u032c\u0005\u000b\u0000\u0000\u032c\u032e\u0001\u0000"+
		"\u0000\u0000\u032d\u0317\u0001\u0000\u0000\u0000\u032d\u0323\u0001\u0000"+
		"\u0000\u0000\u032e\u0089\u0001\u0000\u0000\u0000\u032f\u0332\u0005-\u0000"+
		"\u0000\u0330\u0332\u0003\b\u0004\u0000\u0331\u032f\u0001\u0000\u0000\u0000"+
		"\u0331\u0330\u0001\u0000\u0000\u0000\u0332\u008b\u0001\u0000\u0000\u0000"+
		"\u0333\u033a\u0003\u001e\u000f\u0000\u0334\u033a\u0003\u00b0X\u0000\u0335"+
		"\u033a\u0003\u00ba]\u0000\u0336\u033a\u0003\u00bc^\u0000\u0337\u033a\u0003"+
		"\u00aeW\u0000\u0338\u033a\u0003\u00be_\u0000\u0339\u0333\u0001\u0000\u0000"+
		"\u0000\u0339\u0334\u0001\u0000\u0000\u0000\u0339\u0335\u0001\u0000\u0000"+
		"\u0000\u0339\u0336\u0001\u0000\u0000\u0000\u0339\u0337\u0001\u0000\u0000"+
		"\u0000\u0339\u0338\u0001\u0000\u0000\u0000\u033a\u008d\u0001\u0000\u0000"+
		"\u0000\u033b\u033d\u0003\u0092I\u0000\u033c\u033b\u0001\u0000\u0000\u0000"+
		"\u033d\u0340\u0001\u0000\u0000\u0000\u033e\u033c\u0001\u0000\u0000\u0000"+
		"\u033e\u033f\u0001\u0000\u0000\u0000\u033f\u008f\u0001\u0000\u0000\u0000"+
		"\u0340\u033e\u0001\u0000\u0000\u0000\u0341\u0343\u0003\u0094J\u0000\u0342"+
		"\u0341\u0001\u0000\u0000\u0000\u0343\u0346\u0001\u0000\u0000\u0000\u0344"+
		"\u0342\u0001\u0000\u0000\u0000\u0344\u0345\u0001\u0000\u0000\u0000\u0345"+
		"\u0348\u0001\u0000\u0000\u0000\u0346\u0344\u0001\u0000\u0000\u0000\u0347"+
		"\u0349\u0003\u0096K\u0000\u0348\u0347\u0001\u0000\u0000\u0000\u0349\u034a"+
		"\u0001\u0000\u0000\u0000\u034a\u0348\u0001\u0000\u0000\u0000\u034a\u034b"+
		"\u0001\u0000\u0000\u0000\u034b\u034d\u0001\u0000\u0000\u0000\u034c\u0344"+
		"\u0001\u0000\u0000\u0000\u034d\u034e\u0001\u0000\u0000\u0000\u034e\u034c"+
		"\u0001\u0000\u0000\u0000\u034e\u034f\u0001\u0000\u0000\u0000\u034f\u0091"+
		"\u0001\u0000\u0000\u0000\u0350\u0351\u0005\u001c\u0000\u0000\u0351\u0352"+
		"\u0003\u0098L\u0000\u0352\u0353\u0005\u0007\u0000\u0000\u0353\u0354\u0003"+
		"\u009aM\u0000\u0354\u0355\u0005\u0006\u0000\u0000\u0355\u0093\u0001\u0000"+
		"\u0000\u0000\u0356\u0357\u0005\u001c\u0000\u0000\u0357\u0358\u0003\u0098"+
		"L\u0000\u0358\u0359\u0005\u0007\u0000\u0000\u0359\u0095\u0001\u0000\u0000"+
		"\u0000\u035a\u035b\u0005\u001c\u0000\u0000\u035b\u035c\u0003\u0098L\u0000"+
		"\u035c\u035d\u0005\u0007\u0000\u0000\u035d\u035e\u0003\u009cN\u0000\u035e"+
		"\u035f\u0005\u0006\u0000\u0000\u035f\u0097\u0001\u0000\u0000\u0000\u0360"+
		"\u0363\u0003\u00c2a\u0000\u0361\u0363\u0003\u001c\u000e\u0000\u0362\u0360"+
		"\u0001\u0000\u0000\u0000\u0362\u0361\u0001\u0000\u0000\u0000\u0363\u0099"+
		"\u0001\u0000\u0000\u0000\u0364\u036f\u0003\u001e\u000f\u0000\u0365\u036f"+
		"\u0003\u00b2Y\u0000\u0366\u036f\u0003\u00b4Z\u0000\u0367\u036f\u0003\u00b6"+
		"[\u0000\u0368\u036f\u0003\u00c6c\u0000\u0369\u036f\u0003\u00a2Q\u0000"+
		"\u036a\u036f\u0003\u00a4R\u0000\u036b\u036f\u0003\u00a6S\u0000\u036c\u036f"+
		"\u0003\u00a8T\u0000\u036d\u036f\u0003\u009eO\u0000\u036e\u0364\u0001\u0000"+
		"\u0000\u0000\u036e\u0365\u0001\u0000\u0000\u0000\u036e\u0366\u0001\u0000"+
		"\u0000\u0000\u036e\u0367\u0001\u0000\u0000\u0000\u036e\u0368\u0001\u0000"+
		"\u0000\u0000\u036e\u0369\u0001\u0000\u0000\u0000\u036e\u036a\u0001\u0000"+
		"\u0000\u0000\u036e\u036b\u0001\u0000\u0000\u0000\u036e\u036c\u0001\u0000"+
		"\u0000\u0000\u036e\u036d\u0001\u0000\u0000\u0000\u036f\u009b\u0001\u0000"+
		"\u0000\u0000\u0370\u0374\u0003\u009aM\u0000\u0371\u0374\u0003\u009eO\u0000"+
		"\u0372\u0374\u0003\u00a0P\u0000\u0373\u0370\u0001\u0000\u0000\u0000\u0373"+
		"\u0371\u0001\u0000\u0000\u0000\u0373\u0372\u0001\u0000\u0000\u0000\u0374"+
		"\u009d\u0001\u0000\u0000\u0000\u0375\u0376\u0003\u001c\u000e\u0000\u0376"+
		"\u009f\u0001\u0000\u0000\u0000\u0377\u0378\u0003\u001c\u000e\u0000\u0378"+
		"\u0379\u0005\u0012\u0000\u0000\u0379\u037c\u0003\u001c\u000e\u0000\u037a"+
		"\u037b\u0005\b\u0000\u0000\u037b\u037d\u0003\u001c\u000e\u0000\u037c\u037a"+
		"\u0001\u0000\u0000\u0000\u037c\u037d\u0001\u0000\u0000\u0000\u037d\u037e"+
		"\u0001\u0000\u0000\u0000\u037e\u037f\u0005\u0013\u0000\u0000\u037f\u00a1"+
		"\u0001\u0000\u0000\u0000\u0380\u0381\u0005\u001e\u0000\u0000\u0381\u0382"+
		"\u0005\u0012\u0000\u0000\u0382\u0383\u00034\u001a\u0000\u0383\u0384\u0005"+
		"\b\u0000\u0000\u0384\u0387\u00034\u001a\u0000\u0385\u0386\u0005\b\u0000"+
		"\u0000\u0386\u0388\u0003\u00c2a\u0000\u0387\u0385\u0001\u0000\u0000\u0000"+
		"\u0387\u0388\u0001\u0000\u0000\u0000\u0388\u0389\u0001\u0000\u0000\u0000"+
		"\u0389\u038a\u0005\u0013\u0000\u0000\u038a\u039d\u0001\u0000\u0000\u0000"+
		"\u038b\u038c\u0005\u001e\u0000\u0000\u038c\u038d\u0005\u0012\u0000\u0000"+
		"\u038d\u038e\u0003.\u0017\u0000\u038e\u038f\u0005\b\u0000\u0000\u038f"+
		"\u0392\u0003.\u0017\u0000\u0390\u0391\u0005\b\u0000\u0000\u0391\u0393"+
		"\u0003\u00c2a\u0000\u0392\u0390\u0001\u0000\u0000\u0000\u0392\u0393\u0001"+
		"\u0000\u0000\u0000\u0393\u0394\u0001\u0000\u0000\u0000\u0394\u0395\u0005"+
		"\u0013\u0000\u0000\u0395\u039d\u0001\u0000\u0000\u0000\u0396\u0397\u0005"+
		"\u001e\u0000\u0000\u0397\u0398\u0005\u0012\u0000\u0000\u0398\u0399\u0005"+
		"\u0002\u0000\u0000\u0399\u039a\u0005\b\u0000\u0000\u039a\u039b\u0005\u0002"+
		"\u0000\u0000\u039b\u039d\u0005\u0013\u0000\u0000\u039c\u0380\u0001\u0000"+
		"\u0000\u0000\u039c\u038b\u0001\u0000\u0000\u0000\u039c\u0396\u0001\u0000"+
		"\u0000\u0000\u039d\u00a3\u0001\u0000\u0000\u0000\u039e\u039f\u0005 \u0000"+
		"\u0000\u039f\u03a0\u0005\u0012\u0000\u0000\u03a0\u03a1\u00034\u001a\u0000"+
		"\u03a1\u03a2\u0005\b\u0000\u0000\u03a2\u03a3\u00034\u001a\u0000\u03a3"+
		"\u03a4\u0005\u0013\u0000\u0000\u03a4\u03b4\u0001\u0000\u0000\u0000\u03a5"+
		"\u03a6\u0005 \u0000\u0000\u03a6\u03a7\u0005\u0012\u0000\u0000\u03a7\u03a8"+
		"\u00030\u0018\u0000\u03a8\u03a9\u0005\b\u0000\u0000\u03a9\u03aa\u0003"+
		"0\u0018\u0000\u03aa\u03ab\u0005\u0013\u0000\u0000\u03ab\u03b4\u0001\u0000"+
		"\u0000\u0000\u03ac\u03ad\u0005 \u0000\u0000\u03ad\u03ae\u0005\u0012\u0000"+
		"\u0000\u03ae\u03af\u0003.\u0017\u0000\u03af\u03b0\u0005\b\u0000\u0000"+
		"\u03b0\u03b1\u0003.\u0017\u0000\u03b1\u03b2\u0005\u0013\u0000\u0000\u03b2"+
		"\u03b4\u0001\u0000\u0000\u0000\u03b3\u039e\u0001\u0000\u0000\u0000\u03b3"+
		"\u03a5\u0001\u0000\u0000\u0000\u03b3\u03ac\u0001\u0000\u0000\u0000\u03b4"+
		"\u00a5\u0001\u0000\u0000\u0000\u03b5\u03b6\u0005!\u0000\u0000\u03b6\u03b7"+
		"\u0005\u0012\u0000\u0000\u03b7\u03b8\u00034\u001a\u0000\u03b8\u03b9\u0005"+
		"\u0013\u0000\u0000\u03b9\u03c5\u0001\u0000\u0000\u0000\u03ba\u03bb\u0005"+
		"!\u0000\u0000\u03bb\u03bc\u0005\u0012\u0000\u0000\u03bc\u03bd\u00030\u0018"+
		"\u0000\u03bd\u03be\u0005\u0013\u0000\u0000\u03be\u03c5\u0001\u0000\u0000"+
		"\u0000\u03bf\u03c0\u0005!\u0000\u0000\u03c0\u03c1\u0005\u0012\u0000\u0000"+
		"\u03c1\u03c2\u0003.\u0017\u0000\u03c2\u03c3\u0005\u0013\u0000\u0000\u03c3"+
		"\u03c5\u0001\u0000\u0000\u0000\u03c4\u03b5\u0001\u0000\u0000\u0000\u03c4"+
		"\u03ba\u0001\u0000\u0000\u0000\u03c4\u03bf\u0001\u0000\u0000\u0000\u03c5"+
		"\u00a7\u0001\u0000\u0000\u0000\u03c6\u03c7\u0005#\u0000\u0000\u03c7\u03c8"+
		"\u0005\f\u0000\u0000\u03c8\u03c9\u00034\u001a\u0000\u03c9\u03ca\u0005"+
		"\r\u0000\u0000\u03ca\u03d6\u0001\u0000\u0000\u0000\u03cb\u03cc\u0005#"+
		"\u0000\u0000\u03cc\u03cd\u0005\f\u0000\u0000\u03cd\u03ce\u00030\u0018"+
		"\u0000\u03ce\u03cf\u0005\r\u0000\u0000\u03cf\u03d6\u0001\u0000\u0000\u0000"+
		"\u03d0\u03d1\u0005#\u0000\u0000\u03d1\u03d2\u0005\f\u0000\u0000\u03d2"+
		"\u03d3\u0003.\u0017\u0000\u03d3\u03d4\u0005\r\u0000\u0000\u03d4\u03d6"+
		"\u0001\u0000\u0000\u0000\u03d5\u03c6\u0001\u0000\u0000\u0000\u03d5\u03cb"+
		"\u0001\u0000\u0000\u0000\u03d5\u03d0\u0001\u0000\u0000\u0000\u03d6\u00a9"+
		"\u0001\u0000\u0000\u0000\u03d7\u03d8\u00058\u0000\u0000\u03d8\u03d9\u0005"+
		"?\u0000\u0000\u03d9\u03da\u00059\u0000\u0000\u03da\u03db\u0005?\u0000"+
		"\u0000\u03db\u03ea\u0005\u0006\u0000\u0000\u03dc\u03dd\u00058\u0000\u0000"+
		"\u03dd\u03de\u0005?\u0000\u0000\u03de\u03df\u0005\u0012\u0000\u0000\u03df"+
		"\u03e0\u0005?\u0000\u0000\u03e0\u03e1\u0005\b\u0000\u0000\u03e1\u03e2"+
		"\u0005?\u0000\u0000\u03e2\u03e3\u0005\u0013\u0000\u0000\u03e3\u03e4\u0005"+
		"9\u0000\u0000\u03e4\u03e5\u0005?\u0000\u0000\u03e5\u03e6\u0005\u0012\u0000"+
		"\u0000\u03e6\u03e7\u0005?\u0000\u0000\u03e7\u03e8\u0005\u0013\u0000\u0000"+
		"\u03e8\u03ea\u0005\u0006\u0000\u0000\u03e9\u03d7\u0001\u0000\u0000\u0000"+
		"\u03e9\u03dc\u0001\u0000\u0000\u0000\u03ea\u00ab\u0001\u0000\u0000\u0000"+
		"\u03eb\u03ec\u0003\u0014\n\u0000\u03ec\u03ed\u0005\f\u0000\u0000\u03ed"+
		"\u03ee\u0005\r\u0000\u0000\u03ee\u00ad\u0001\u0000\u0000\u0000\u03ef\u03f0"+
		"\u0005!\u0000\u0000\u03f0\u00af\u0001\u0000\u0000\u0000\u03f1\u03f2\u0005"+
		"\u0015\u0000\u0000\u03f2\u00b1\u0001\u0000\u0000\u0000\u03f3\u03f4\u0005"+
		"\u0016\u0000\u0000\u03f4\u00b3\u0001\u0000\u0000\u0000\u03f5\u03f6\u0005"+
		"\u0017\u0000\u0000\u03f6\u00b5\u0001\u0000\u0000\u0000\u03f7\u03f8\u0005"+
		"\u0018\u0000\u0000\u03f8\u00b7\u0001\u0000\u0000\u0000\u03f9\u03fa\u0005"+
		"\u0019\u0000\u0000\u03fa\u00b9\u0001\u0000\u0000\u0000\u03fb\u03fc\u0005"+
		"\u001e\u0000\u0000\u03fc\u00bb\u0001\u0000\u0000\u0000\u03fd\u03fe\u0005"+
		" \u0000\u0000\u03fe\u00bd\u0001\u0000\u0000\u0000\u03ff\u0400\u0005#\u0000"+
		"\u0000\u0400\u0401\u0005\f\u0000\u0000\u0401\u0402\u0005\r\u0000\u0000"+
		"\u0402\u00bf\u0001\u0000\u0000\u0000\u0403\u0405\u0005\u0005\u0000\u0000"+
		"\u0404\u0403\u0001\u0000\u0000\u0000\u0404\u0405\u0001\u0000\u0000\u0000"+
		"\u0405\u0406\u0001\u0000\u0000\u0000\u0406\u0407\u0003\u00c2a\u0000\u0407"+
		"\u00c1\u0001\u0000\u0000\u0000\u0408\u0409\u0007\u0001\u0000\u0000\u0409"+
		"\u00c3\u0001\u0000\u0000\u0000\u040a\u040b\u0005\u0004\u0000\u0000\u040b"+
		"\u00c5\u0001\u0000\u0000\u0000\u040c\u040d\u0005\u0002\u0000\u0000\u040d"+
		"\u00c7\u0001\u0000\u0000\u0000W\u00d0\u00d6\u00e3\u00ea\u00ef\u00fa\u00fe"+
		"\u0106\u010f\u0116\u011d\u0127\u012f\u0151\u015d\u016d\u0172\u0180\u0184"+
		"\u018a\u0190\u019b\u019f\u01c0\u01e0\u01f2\u0201\u0206\u020c\u0211\u0217"+
		"\u021c\u0222\u0227\u022d\u0232\u0238\u023d\u0243\u0248\u024e\u0253\u0259"+
		"\u025e\u0264\u0269\u026b\u0272\u0279\u027b\u0284\u0288\u0294\u029e\u02a2"+
		"\u02a5\u02b8\u02be\u02c4\u02ca\u02cf\u02d6\u02d9\u02e8\u02fe\u0303\u030c"+
		"\u0312\u032d\u0331\u0339\u033e\u0344\u034a\u034e\u0362\u036e\u0373\u037c"+
		"\u0387\u0392\u039c\u03b3\u03c4\u03d5\u03e9\u0404";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}