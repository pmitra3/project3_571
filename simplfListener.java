// Generated from simplf/parser/simplf.g4 by ANTLR 4.13.2

package simplf.parser;
import simplf.Stmt;
import simplf.Expr;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link simplfParser}.
 */
public interface simplfListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link simplfParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(simplfParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(simplfParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration(simplfParser.DeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration(simplfParser.DeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#funDecl}.
	 * @param ctx the parse tree
	 */
	void enterFunDecl(simplfParser.FunDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#funDecl}.
	 * @param ctx the parse tree
	 */
	void exitFunDecl(simplfParser.FunDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#params}.
	 * @param ctx the parse tree
	 */
	void enterParams(simplfParser.ParamsContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#params}.
	 * @param ctx the parse tree
	 */
	void exitParams(simplfParser.ParamsContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#varDecl}.
	 * @param ctx the parse tree
	 */
	void enterVarDecl(simplfParser.VarDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#varDecl}.
	 * @param ctx the parse tree
	 */
	void exitVarDecl(simplfParser.VarDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(simplfParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(simplfParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(simplfParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(simplfParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatement(simplfParser.IfStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatement(simplfParser.IfStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void enterWhileStatement(simplfParser.WhileStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void exitWhileStatement(simplfParser.WhileStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#forStatement}.
	 * @param ctx the parse tree
	 */
	void enterForStatement(simplfParser.ForStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#forStatement}.
	 * @param ctx the parse tree
	 */
	void exitForStatement(simplfParser.ForStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#exprStatement}.
	 * @param ctx the parse tree
	 */
	void enterExprStatement(simplfParser.ExprStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#exprStatement}.
	 * @param ctx the parse tree
	 */
	void exitExprStatement(simplfParser.ExprStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#printStatement}.
	 * @param ctx the parse tree
	 */
	void enterPrintStatement(simplfParser.PrintStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#printStatement}.
	 * @param ctx the parse tree
	 */
	void exitPrintStatement(simplfParser.PrintStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#arguments}.
	 * @param ctx the parse tree
	 */
	void enterArguments(simplfParser.ArgumentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#arguments}.
	 * @param ctx the parse tree
	 */
	void exitArguments(simplfParser.ArgumentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(simplfParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(simplfParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(simplfParser.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(simplfParser.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#logical}.
	 * @param ctx the parse tree
	 */
	void enterLogical(simplfParser.LogicalContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#logical}.
	 * @param ctx the parse tree
	 */
	void exitLogical(simplfParser.LogicalContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#equality}.
	 * @param ctx the parse tree
	 */
	void enterEquality(simplfParser.EqualityContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#equality}.
	 * @param ctx the parse tree
	 */
	void exitEquality(simplfParser.EqualityContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#comparison}.
	 * @param ctx the parse tree
	 */
	void enterComparison(simplfParser.ComparisonContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#comparison}.
	 * @param ctx the parse tree
	 */
	void exitComparison(simplfParser.ComparisonContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#term}.
	 * @param ctx the parse tree
	 */
	void enterTerm(simplfParser.TermContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#term}.
	 * @param ctx the parse tree
	 */
	void exitTerm(simplfParser.TermContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterFactor(simplfParser.FactorContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitFactor(simplfParser.FactorContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#unary}.
	 * @param ctx the parse tree
	 */
	void enterUnary(simplfParser.UnaryContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#unary}.
	 * @param ctx the parse tree
	 */
	void exitUnary(simplfParser.UnaryContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#call}.
	 * @param ctx the parse tree
	 */
	void enterCall(simplfParser.CallContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#call}.
	 * @param ctx the parse tree
	 */
	void exitCall(simplfParser.CallContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#lambda}.
	 * @param ctx the parse tree
	 */
	void enterLambda(simplfParser.LambdaContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#lambda}.
	 * @param ctx the parse tree
	 */
	void exitLambda(simplfParser.LambdaContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#primary}.
	 * @param ctx the parse tree
	 */
	void enterPrimary(simplfParser.PrimaryContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#primary}.
	 * @param ctx the parse tree
	 */
	void exitPrimary(simplfParser.PrimaryContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(simplfParser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(simplfParser.LiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#id}.
	 * @param ctx the parse tree
	 */
	void enterId(simplfParser.IdContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#id}.
	 * @param ctx the parse tree
	 */
	void exitId(simplfParser.IdContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#or}.
	 * @param ctx the parse tree
	 */
	void enterOr(simplfParser.OrContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#or}.
	 * @param ctx the parse tree
	 */
	void exitOr(simplfParser.OrContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#and}.
	 * @param ctx the parse tree
	 */
	void enterAnd(simplfParser.AndContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#and}.
	 * @param ctx the parse tree
	 */
	void exitAnd(simplfParser.AndContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#bang_equal}.
	 * @param ctx the parse tree
	 */
	void enterBang_equal(simplfParser.Bang_equalContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#bang_equal}.
	 * @param ctx the parse tree
	 */
	void exitBang_equal(simplfParser.Bang_equalContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#equal_equal}.
	 * @param ctx the parse tree
	 */
	void enterEqual_equal(simplfParser.Equal_equalContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#equal_equal}.
	 * @param ctx the parse tree
	 */
	void exitEqual_equal(simplfParser.Equal_equalContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#greater}.
	 * @param ctx the parse tree
	 */
	void enterGreater(simplfParser.GreaterContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#greater}.
	 * @param ctx the parse tree
	 */
	void exitGreater(simplfParser.GreaterContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#greater_equal}.
	 * @param ctx the parse tree
	 */
	void enterGreater_equal(simplfParser.Greater_equalContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#greater_equal}.
	 * @param ctx the parse tree
	 */
	void exitGreater_equal(simplfParser.Greater_equalContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#less}.
	 * @param ctx the parse tree
	 */
	void enterLess(simplfParser.LessContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#less}.
	 * @param ctx the parse tree
	 */
	void exitLess(simplfParser.LessContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#less_equal}.
	 * @param ctx the parse tree
	 */
	void enterLess_equal(simplfParser.Less_equalContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#less_equal}.
	 * @param ctx the parse tree
	 */
	void exitLess_equal(simplfParser.Less_equalContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#plus}.
	 * @param ctx the parse tree
	 */
	void enterPlus(simplfParser.PlusContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#plus}.
	 * @param ctx the parse tree
	 */
	void exitPlus(simplfParser.PlusContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#minus}.
	 * @param ctx the parse tree
	 */
	void enterMinus(simplfParser.MinusContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#minus}.
	 * @param ctx the parse tree
	 */
	void exitMinus(simplfParser.MinusContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#star}.
	 * @param ctx the parse tree
	 */
	void enterStar(simplfParser.StarContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#star}.
	 * @param ctx the parse tree
	 */
	void exitStar(simplfParser.StarContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#slash}.
	 * @param ctx the parse tree
	 */
	void enterSlash(simplfParser.SlashContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#slash}.
	 * @param ctx the parse tree
	 */
	void exitSlash(simplfParser.SlashContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#bang}.
	 * @param ctx the parse tree
	 */
	void enterBang(simplfParser.BangContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#bang}.
	 * @param ctx the parse tree
	 */
	void exitBang(simplfParser.BangContext ctx);
	/**
	 * Enter a parse tree produced by {@link simplfParser#rparen}.
	 * @param ctx the parse tree
	 */
	void enterRparen(simplfParser.RparenContext ctx);
	/**
	 * Exit a parse tree produced by {@link simplfParser#rparen}.
	 * @param ctx the parse tree
	 */
	void exitRparen(simplfParser.RparenContext ctx);
}