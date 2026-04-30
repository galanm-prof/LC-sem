// Generated from C:/FJGM/Investigacion/ProyectosGenerativeAI/LP/SemanticAnaliser/Gemini-2.5-pro/Lec/src/Anasint.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Anasint}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface AnasintVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(Anasint.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#contexts}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContexts(Anasint.ContextsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#context}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContext(Anasint.ContextContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#assignments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignments(Anasint.AssignmentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(Anasint.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#default}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefault(Anasint.DefaultContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#expressions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressions(Anasint.ExpressionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(Anasint.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#expression1}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression1(Anasint.Expression1Context ctx);
	/**
	 * Visit a parse tree produced by the {@code VarCtxt}
	 * labeled alternative in {@link Anasint#expression2}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarCtxt(Anasint.VarCtxtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Var}
	 * labeled alternative in {@link Anasint#expression2}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVar(Anasint.VarContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Num}
	 * labeled alternative in {@link Anasint#expression2}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNum(Anasint.NumContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParExp}
	 * labeled alternative in {@link Anasint#expression2}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParExp(Anasint.ParExpContext ctx);
}