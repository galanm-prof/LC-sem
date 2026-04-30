// Generated from C:/FJGM/Investigacion/ProyectosGenerativeAI/LP/SemanticAnaliser/Gemini-2.5-pro/Lec/src/Anasint3.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Anasint3}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface Anasint3Visitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Anasint3#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(Anasint3.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#contexts}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContexts(Anasint3.ContextsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#context}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContext(Anasint3.ContextContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#assignments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignments(Anasint3.AssignmentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(Anasint3.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#default}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefault(Anasint3.DefaultContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#expressions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressions(Anasint3.ExpressionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(Anasint3.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#expression1}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression1(Anasint3.Expression1Context ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#expression2}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression2(Anasint3.Expression2Context ctx);
}