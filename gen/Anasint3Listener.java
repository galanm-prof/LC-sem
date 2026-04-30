// Generated from C:/FJGM/Investigacion/ProyectosGenerativeAI/LP/SemanticAnaliser/Gemini-2.5-pro/Lec/src/Anasint3.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Anasint3}.
 */
public interface Anasint3Listener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Anasint3#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(Anasint3.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(Anasint3.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#contexts}.
	 * @param ctx the parse tree
	 */
	void enterContexts(Anasint3.ContextsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#contexts}.
	 * @param ctx the parse tree
	 */
	void exitContexts(Anasint3.ContextsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#context}.
	 * @param ctx the parse tree
	 */
	void enterContext(Anasint3.ContextContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#context}.
	 * @param ctx the parse tree
	 */
	void exitContext(Anasint3.ContextContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#assignments}.
	 * @param ctx the parse tree
	 */
	void enterAssignments(Anasint3.AssignmentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#assignments}.
	 * @param ctx the parse tree
	 */
	void exitAssignments(Anasint3.AssignmentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(Anasint3.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(Anasint3.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#default}.
	 * @param ctx the parse tree
	 */
	void enterDefault(Anasint3.DefaultContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#default}.
	 * @param ctx the parse tree
	 */
	void exitDefault(Anasint3.DefaultContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#expressions}.
	 * @param ctx the parse tree
	 */
	void enterExpressions(Anasint3.ExpressionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#expressions}.
	 * @param ctx the parse tree
	 */
	void exitExpressions(Anasint3.ExpressionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(Anasint3.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(Anasint3.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#expression1}.
	 * @param ctx the parse tree
	 */
	void enterExpression1(Anasint3.Expression1Context ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#expression1}.
	 * @param ctx the parse tree
	 */
	void exitExpression1(Anasint3.Expression1Context ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#expression2}.
	 * @param ctx the parse tree
	 */
	void enterExpression2(Anasint3.Expression2Context ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#expression2}.
	 * @param ctx the parse tree
	 */
	void exitExpression2(Anasint3.Expression2Context ctx);
}