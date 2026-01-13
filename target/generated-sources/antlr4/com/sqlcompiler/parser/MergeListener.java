// Generated from com/sqlcompiler/parser/Merge.g4 by ANTLR 4.13.2
package com.sqlcompiler.parser;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link MergeParser}.
 */
public interface MergeListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link MergeParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(MergeParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link MergeParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(MergeParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link MergeParser#mergeStmt}.
	 * @param ctx the parse tree
	 */
	void enterMergeStmt(MergeParser.MergeStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link MergeParser#mergeStmt}.
	 * @param ctx the parse tree
	 */
	void exitMergeStmt(MergeParser.MergeStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link MergeParser#whenMatched}.
	 * @param ctx the parse tree
	 */
	void enterWhenMatched(MergeParser.WhenMatchedContext ctx);
	/**
	 * Exit a parse tree produced by {@link MergeParser#whenMatched}.
	 * @param ctx the parse tree
	 */
	void exitWhenMatched(MergeParser.WhenMatchedContext ctx);
	/**
	 * Enter a parse tree produced by {@link MergeParser#whenNotMatched}.
	 * @param ctx the parse tree
	 */
	void enterWhenNotMatched(MergeParser.WhenNotMatchedContext ctx);
	/**
	 * Exit a parse tree produced by {@link MergeParser#whenNotMatched}.
	 * @param ctx the parse tree
	 */
	void exitWhenNotMatched(MergeParser.WhenNotMatchedContext ctx);
	/**
	 * Enter a parse tree produced by {@link MergeParser#assignments}.
	 * @param ctx the parse tree
	 */
	void enterAssignments(MergeParser.AssignmentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link MergeParser#assignments}.
	 * @param ctx the parse tree
	 */
	void exitAssignments(MergeParser.AssignmentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link MergeParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(MergeParser.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link MergeParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(MergeParser.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link MergeParser#columns}.
	 * @param ctx the parse tree
	 */
	void enterColumns(MergeParser.ColumnsContext ctx);
	/**
	 * Exit a parse tree produced by {@link MergeParser#columns}.
	 * @param ctx the parse tree
	 */
	void exitColumns(MergeParser.ColumnsContext ctx);
	/**
	 * Enter a parse tree produced by {@link MergeParser#values}.
	 * @param ctx the parse tree
	 */
	void enterValues(MergeParser.ValuesContext ctx);
	/**
	 * Exit a parse tree produced by {@link MergeParser#values}.
	 * @param ctx the parse tree
	 */
	void exitValues(MergeParser.ValuesContext ctx);
	/**
	 * Enter a parse tree produced by {@link MergeParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterCondition(MergeParser.ConditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MergeParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitCondition(MergeParser.ConditionContext ctx);
	/**
	 * Enter a parse tree produced by {@link MergeParser#table}.
	 * @param ctx the parse tree
	 */
	void enterTable(MergeParser.TableContext ctx);
	/**
	 * Exit a parse tree produced by {@link MergeParser#table}.
	 * @param ctx the parse tree
	 */
	void exitTable(MergeParser.TableContext ctx);
}