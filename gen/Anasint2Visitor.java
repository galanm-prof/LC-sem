// Generated from C:/FJGM/Investigacion/ProyectosGenerativeAI/LP/SemanticAnaliser/Gemini-2.5-pro/Lec/src/Anasint3.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Anasint2}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface Anasint2Visitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Anasint2#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(Anasint2.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#contexts}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContexts(Anasint2.ContextsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#context}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContext(Anasint2.ContextContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#assignments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignments(Anasint2.AssignmentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(Anasint2.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#default}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefault(Anasint2.DefaultContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#expressions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressions(Anasint2.ExpressionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(Anasint2.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#expression1}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression1(Anasint2.Expression1Context ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#expression2}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression2(Anasint2.Expression2Context ctx);
}