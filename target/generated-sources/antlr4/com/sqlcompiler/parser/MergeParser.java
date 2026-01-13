// Generated from com/sqlcompiler/parser/Merge.g4 by ANTLR 4.13.2
package com.sqlcompiler.parser;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class MergeParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, MERGE=5, INTO=6, USING=7, ON=8, WHEN=9, 
		MATCHED=10, NOT=11, THEN=12, UPDATE=13, SET=14, INSERT=15, VALUES=16, 
		ID=17, WS=18;
	public static final int
		RULE_program = 0, RULE_mergeStmt = 1, RULE_whenMatched = 2, RULE_whenNotMatched = 3, 
		RULE_assignments = 4, RULE_assignment = 5, RULE_columns = 6, RULE_values = 7, 
		RULE_condition = 8, RULE_table = 9;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "mergeStmt", "whenMatched", "whenNotMatched", "assignments", 
			"assignment", "columns", "values", "condition", "table"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'('", "')'", "','", "'='", "'MERGE'", "'INTO'", "'USING'", "'ON'", 
			"'WHEN'", "'MATCHED'", "'NOT'", "'THEN'", "'UPDATE'", "'SET'", "'INSERT'", 
			"'VALUES'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, "MERGE", "INTO", "USING", "ON", "WHEN", 
			"MATCHED", "NOT", "THEN", "UPDATE", "SET", "INSERT", "VALUES", "ID", 
			"WS"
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
	public String getGrammarFileName() { return "Merge.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public MergeParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public MergeStmtContext mergeStmt() {
			return getRuleContext(MergeStmtContext.class,0);
		}
		public TerminalNode EOF() { return getToken(MergeParser.EOF, 0); }
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MergeVisitor ) return ((MergeVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(20);
			mergeStmt();
			setState(21);
			match(EOF);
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
	public static class MergeStmtContext extends ParserRuleContext {
		public TerminalNode MERGE() { return getToken(MergeParser.MERGE, 0); }
		public TerminalNode INTO() { return getToken(MergeParser.INTO, 0); }
		public List<TableContext> table() {
			return getRuleContexts(TableContext.class);
		}
		public TableContext table(int i) {
			return getRuleContext(TableContext.class,i);
		}
		public TerminalNode USING() { return getToken(MergeParser.USING, 0); }
		public TerminalNode ON() { return getToken(MergeParser.ON, 0); }
		public ConditionContext condition() {
			return getRuleContext(ConditionContext.class,0);
		}
		public WhenMatchedContext whenMatched() {
			return getRuleContext(WhenMatchedContext.class,0);
		}
		public WhenNotMatchedContext whenNotMatched() {
			return getRuleContext(WhenNotMatchedContext.class,0);
		}
		public MergeStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_mergeStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).enterMergeStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).exitMergeStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MergeVisitor ) return ((MergeVisitor<? extends T>)visitor).visitMergeStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MergeStmtContext mergeStmt() throws RecognitionException {
		MergeStmtContext _localctx = new MergeStmtContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_mergeStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(23);
			match(MERGE);
			setState(24);
			match(INTO);
			setState(25);
			table();
			setState(26);
			match(USING);
			setState(27);
			table();
			setState(28);
			match(ON);
			setState(29);
			condition();
			setState(30);
			whenMatched();
			setState(31);
			whenNotMatched();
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
	public static class WhenMatchedContext extends ParserRuleContext {
		public TerminalNode WHEN() { return getToken(MergeParser.WHEN, 0); }
		public TerminalNode MATCHED() { return getToken(MergeParser.MATCHED, 0); }
		public TerminalNode THEN() { return getToken(MergeParser.THEN, 0); }
		public TerminalNode UPDATE() { return getToken(MergeParser.UPDATE, 0); }
		public TerminalNode SET() { return getToken(MergeParser.SET, 0); }
		public AssignmentsContext assignments() {
			return getRuleContext(AssignmentsContext.class,0);
		}
		public WhenMatchedContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whenMatched; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).enterWhenMatched(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).exitWhenMatched(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MergeVisitor ) return ((MergeVisitor<? extends T>)visitor).visitWhenMatched(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WhenMatchedContext whenMatched() throws RecognitionException {
		WhenMatchedContext _localctx = new WhenMatchedContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_whenMatched);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(33);
			match(WHEN);
			setState(34);
			match(MATCHED);
			setState(35);
			match(THEN);
			setState(36);
			match(UPDATE);
			setState(37);
			match(SET);
			setState(38);
			assignments();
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
	public static class WhenNotMatchedContext extends ParserRuleContext {
		public TerminalNode WHEN() { return getToken(MergeParser.WHEN, 0); }
		public TerminalNode NOT() { return getToken(MergeParser.NOT, 0); }
		public TerminalNode MATCHED() { return getToken(MergeParser.MATCHED, 0); }
		public TerminalNode THEN() { return getToken(MergeParser.THEN, 0); }
		public TerminalNode INSERT() { return getToken(MergeParser.INSERT, 0); }
		public ColumnsContext columns() {
			return getRuleContext(ColumnsContext.class,0);
		}
		public TerminalNode VALUES() { return getToken(MergeParser.VALUES, 0); }
		public ValuesContext values() {
			return getRuleContext(ValuesContext.class,0);
		}
		public WhenNotMatchedContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whenNotMatched; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).enterWhenNotMatched(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).exitWhenNotMatched(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MergeVisitor ) return ((MergeVisitor<? extends T>)visitor).visitWhenNotMatched(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WhenNotMatchedContext whenNotMatched() throws RecognitionException {
		WhenNotMatchedContext _localctx = new WhenNotMatchedContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_whenNotMatched);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(40);
			match(WHEN);
			setState(41);
			match(NOT);
			setState(42);
			match(MATCHED);
			setState(43);
			match(THEN);
			setState(44);
			match(INSERT);
			setState(45);
			match(T__0);
			setState(46);
			columns();
			setState(47);
			match(T__1);
			setState(48);
			match(VALUES);
			setState(49);
			match(T__0);
			setState(50);
			values();
			setState(51);
			match(T__1);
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
	public static class AssignmentsContext extends ParserRuleContext {
		public List<AssignmentContext> assignment() {
			return getRuleContexts(AssignmentContext.class);
		}
		public AssignmentContext assignment(int i) {
			return getRuleContext(AssignmentContext.class,i);
		}
		public AssignmentsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignments; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).enterAssignments(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).exitAssignments(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MergeVisitor ) return ((MergeVisitor<? extends T>)visitor).visitAssignments(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentsContext assignments() throws RecognitionException {
		AssignmentsContext _localctx = new AssignmentsContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_assignments);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(53);
			assignment();
			setState(58);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__2) {
				{
				{
				setState(54);
				match(T__2);
				setState(55);
				assignment();
				}
				}
				setState(60);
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
	public static class AssignmentContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(MergeParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(MergeParser.ID, i);
		}
		public AssignmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).enterAssignment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).exitAssignment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MergeVisitor ) return ((MergeVisitor<? extends T>)visitor).visitAssignment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentContext assignment() throws RecognitionException {
		AssignmentContext _localctx = new AssignmentContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_assignment);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(61);
			match(ID);
			setState(62);
			match(T__3);
			setState(63);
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
	public static class ColumnsContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(MergeParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(MergeParser.ID, i);
		}
		public ColumnsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_columns; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).enterColumns(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).exitColumns(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MergeVisitor ) return ((MergeVisitor<? extends T>)visitor).visitColumns(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ColumnsContext columns() throws RecognitionException {
		ColumnsContext _localctx = new ColumnsContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_columns);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(65);
			match(ID);
			setState(70);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__2) {
				{
				{
				setState(66);
				match(T__2);
				setState(67);
				match(ID);
				}
				}
				setState(72);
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
	public static class ValuesContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(MergeParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(MergeParser.ID, i);
		}
		public ValuesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_values; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).enterValues(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).exitValues(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MergeVisitor ) return ((MergeVisitor<? extends T>)visitor).visitValues(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValuesContext values() throws RecognitionException {
		ValuesContext _localctx = new ValuesContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_values);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(73);
			match(ID);
			setState(78);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__2) {
				{
				{
				setState(74);
				match(T__2);
				setState(75);
				match(ID);
				}
				}
				setState(80);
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
	public static class ConditionContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(MergeParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(MergeParser.ID, i);
		}
		public ConditionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).enterCondition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).exitCondition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MergeVisitor ) return ((MergeVisitor<? extends T>)visitor).visitCondition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConditionContext condition() throws RecognitionException {
		ConditionContext _localctx = new ConditionContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_condition);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(81);
			match(ID);
			setState(82);
			match(T__3);
			setState(83);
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
	public static class TableContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(MergeParser.ID, 0); }
		public TableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_table; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).enterTable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MergeListener ) ((MergeListener)listener).exitTable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MergeVisitor ) return ((MergeVisitor<? extends T>)visitor).visitTable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TableContext table() throws RecognitionException {
		TableContext _localctx = new TableContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_table);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(85);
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

	public static final String _serializedATN =
		"\u0004\u0001\u0012X\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0005\u00049\b\u0004\n\u0004\f\u0004<\t\u0004"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0005\u0006E\b\u0006\n\u0006\f\u0006H\t\u0006\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0005\u0007M\b\u0007\n\u0007\f\u0007P\t\u0007"+
		"\u0001\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0000\u0000\n"+
		"\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0000\u0000P\u0000\u0014"+
		"\u0001\u0000\u0000\u0000\u0002\u0017\u0001\u0000\u0000\u0000\u0004!\u0001"+
		"\u0000\u0000\u0000\u0006(\u0001\u0000\u0000\u0000\b5\u0001\u0000\u0000"+
		"\u0000\n=\u0001\u0000\u0000\u0000\fA\u0001\u0000\u0000\u0000\u000eI\u0001"+
		"\u0000\u0000\u0000\u0010Q\u0001\u0000\u0000\u0000\u0012U\u0001\u0000\u0000"+
		"\u0000\u0014\u0015\u0003\u0002\u0001\u0000\u0015\u0016\u0005\u0000\u0000"+
		"\u0001\u0016\u0001\u0001\u0000\u0000\u0000\u0017\u0018\u0005\u0005\u0000"+
		"\u0000\u0018\u0019\u0005\u0006\u0000\u0000\u0019\u001a\u0003\u0012\t\u0000"+
		"\u001a\u001b\u0005\u0007\u0000\u0000\u001b\u001c\u0003\u0012\t\u0000\u001c"+
		"\u001d\u0005\b\u0000\u0000\u001d\u001e\u0003\u0010\b\u0000\u001e\u001f"+
		"\u0003\u0004\u0002\u0000\u001f \u0003\u0006\u0003\u0000 \u0003\u0001\u0000"+
		"\u0000\u0000!\"\u0005\t\u0000\u0000\"#\u0005\n\u0000\u0000#$\u0005\f\u0000"+
		"\u0000$%\u0005\r\u0000\u0000%&\u0005\u000e\u0000\u0000&\'\u0003\b\u0004"+
		"\u0000\'\u0005\u0001\u0000\u0000\u0000()\u0005\t\u0000\u0000)*\u0005\u000b"+
		"\u0000\u0000*+\u0005\n\u0000\u0000+,\u0005\f\u0000\u0000,-\u0005\u000f"+
		"\u0000\u0000-.\u0005\u0001\u0000\u0000./\u0003\f\u0006\u0000/0\u0005\u0002"+
		"\u0000\u000001\u0005\u0010\u0000\u000012\u0005\u0001\u0000\u000023\u0003"+
		"\u000e\u0007\u000034\u0005\u0002\u0000\u00004\u0007\u0001\u0000\u0000"+
		"\u00005:\u0003\n\u0005\u000067\u0005\u0003\u0000\u000079\u0003\n\u0005"+
		"\u000086\u0001\u0000\u0000\u00009<\u0001\u0000\u0000\u0000:8\u0001\u0000"+
		"\u0000\u0000:;\u0001\u0000\u0000\u0000;\t\u0001\u0000\u0000\u0000<:\u0001"+
		"\u0000\u0000\u0000=>\u0005\u0011\u0000\u0000>?\u0005\u0004\u0000\u0000"+
		"?@\u0005\u0011\u0000\u0000@\u000b\u0001\u0000\u0000\u0000AF\u0005\u0011"+
		"\u0000\u0000BC\u0005\u0003\u0000\u0000CE\u0005\u0011\u0000\u0000DB\u0001"+
		"\u0000\u0000\u0000EH\u0001\u0000\u0000\u0000FD\u0001\u0000\u0000\u0000"+
		"FG\u0001\u0000\u0000\u0000G\r\u0001\u0000\u0000\u0000HF\u0001\u0000\u0000"+
		"\u0000IN\u0005\u0011\u0000\u0000JK\u0005\u0003\u0000\u0000KM\u0005\u0011"+
		"\u0000\u0000LJ\u0001\u0000\u0000\u0000MP\u0001\u0000\u0000\u0000NL\u0001"+
		"\u0000\u0000\u0000NO\u0001\u0000\u0000\u0000O\u000f\u0001\u0000\u0000"+
		"\u0000PN\u0001\u0000\u0000\u0000QR\u0005\u0011\u0000\u0000RS\u0005\u0004"+
		"\u0000\u0000ST\u0005\u0011\u0000\u0000T\u0011\u0001\u0000\u0000\u0000"+
		"UV\u0005\u0011\u0000\u0000V\u0013\u0001\u0000\u0000\u0000\u0003:FN";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}