// Generated from com/sqlcompiler/parser/Merge.g4 by ANTLR 4.13.2
package com.sqlcompiler.parser;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link MergeParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface MergeVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link MergeParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(MergeParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link MergeParser#mergeStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMergeStmt(MergeParser.MergeStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link MergeParser#whenMatched}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhenMatched(MergeParser.WhenMatchedContext ctx);
	/**
	 * Visit a parse tree produced by {@link MergeParser#whenNotMatched}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhenNotMatched(MergeParser.WhenNotMatchedContext ctx);
	/**
	 * Visit a parse tree produced by {@link MergeParser#assignments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignments(MergeParser.AssignmentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link MergeParser#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(MergeParser.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link MergeParser#columns}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColumns(MergeParser.ColumnsContext ctx);
	/**
	 * Visit a parse tree produced by {@link MergeParser#values}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValues(MergeParser.ValuesContext ctx);
	/**
	 * Visit a parse tree produced by {@link MergeParser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondition(MergeParser.ConditionContext ctx);
	/**
	 * Visit a parse tree produced by {@link MergeParser#table}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTable(MergeParser.TableContext ctx);
}