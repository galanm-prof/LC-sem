// Generated from C:/FJGM/Investigacion/ProyectosGenerativeAI/LP/SemanticAnaliser/Gemini-2.5-pro/Lec/src/Anasint.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Anasint}.
 */
public interface AnasintListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(Anasint.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(Anasint.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#contexts}.
	 * @param ctx the parse tree
	 */
	void enterContexts(Anasint.ContextsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#contexts}.
	 * @param ctx the parse tree
	 */
	void exitContexts(Anasint.ContextsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#context}.
	 * @param ctx the parse tree
	 */
	void enterContext(Anasint.ContextContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#context}.
	 * @param ctx the parse tree
	 */
	void exitContext(Anasint.ContextContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#assignments}.
	 * @param ctx the parse tree
	 */
	void enterAssignments(Anasint.AssignmentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#assignments}.
	 * @param ctx the parse tree
	 */
	void exitAssignments(Anasint.AssignmentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(Anasint.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(Anasint.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#default}.
	 * @param ctx the parse tree
	 */
	void enterDefault(Anasint.DefaultContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#default}.
	 * @param ctx the parse tree
	 */
	void exitDefault(Anasint.DefaultContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#expressions}.
	 * @param ctx the parse tree
	 */
	void enterExpressions(Anasint.ExpressionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#expressions}.
	 * @param ctx the parse tree
	 */
	void exitExpressions(Anasint.ExpressionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(Anasint.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(Anasint.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#expression1}.
	 * @param ctx the parse tree
	 */
	void enterExpression1(Anasint.Expression1Context ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#expression1}.
	 * @param ctx the parse tree
	 */
	void exitExpression1(Anasint.Expression1Context ctx);
	/**
	 * Enter a parse tree produced by the {@code VarCtxt}
	 * labeled alternative in {@link Anasint#expression2}.
	 * @param ctx the parse tree
	 */
	void enterVarCtxt(Anasint.VarCtxtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VarCtxt}
	 * labeled alternative in {@link Anasint#expression2}.
	 * @param ctx the parse tree
	 */
	void exitVarCtxt(Anasint.VarCtxtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Var}
	 * labeled alternative in {@link Anasint#expression2}.
	 * @param ctx the parse tree
	 */
	void enterVar(Anasint.VarContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Var}
	 * labeled alternative in {@link Anasint#expression2}.
	 * @param ctx the parse tree
	 */
	void exitVar(Anasint.VarContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Num}
	 * labeled alternative in {@link Anasint#expression2}.
	 * @param ctx the parse tree
	 */
	void enterNum(Anasint.NumContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Num}
	 * labeled alternative in {@link Anasint#expression2}.
	 * @param ctx the parse tree
	 */
	void exitNum(Anasint.NumContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParExp}
	 * labeled alternative in {@link Anasint#expression2}.
	 * @param ctx the parse tree
	 */
	void enterParExp(Anasint.ParExpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParExp}
	 * labeled alternative in {@link Anasint#expression2}.
	 * @param ctx the parse tree
	 */
	void exitParExp(Anasint.ParExpContext ctx);
}