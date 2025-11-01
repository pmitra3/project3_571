// Generated from simplf/parser/simplf.g4 by ANTLR 4.13.2

    package simplf.parser;
    import simplf.Stmt;
    import simplf.Stmt.*;

    import simplf.Expr;
    import simplf.Expr.*;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link simplfParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface simplfVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link simplfParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(simplfParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(simplfParser.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#funDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunDecl(simplfParser.FunDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#params}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParams(simplfParser.ParamsContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#varDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarDecl(simplfParser.VarDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(simplfParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(simplfParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatement(simplfParser.IfStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#whileStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStatement(simplfParser.WhileStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#forStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStatement(simplfParser.ForStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#exprStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprStatement(simplfParser.ExprStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#printStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrintStatement(simplfParser.PrintStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#arguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArguments(simplfParser.ArgumentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(simplfParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#assignExp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignExp(simplfParser.AssignExpContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#lambdaExp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLambdaExp(simplfParser.LambdaExpContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#orExp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrExp(simplfParser.OrExpContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#andExp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAndExp(simplfParser.AndExpContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#equality}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEquality(simplfParser.EqualityContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#comparison}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComparison(simplfParser.ComparisonContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#term}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTerm(simplfParser.TermContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#factor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFactor(simplfParser.FactorContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#unary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnary(simplfParser.UnaryContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#call}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCall(simplfParser.CallContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimary(simplfParser.PrimaryContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(simplfParser.LiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#id}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitId(simplfParser.IdContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#or}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOr(simplfParser.OrContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#and}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnd(simplfParser.AndContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#equal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEqual(simplfParser.EqualContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#bang_equal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBang_equal(simplfParser.Bang_equalContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#equal_equal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEqual_equal(simplfParser.Equal_equalContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#greater}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGreater(simplfParser.GreaterContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#greater_equal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGreater_equal(simplfParser.Greater_equalContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#less}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLess(simplfParser.LessContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#less_equal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLess_equal(simplfParser.Less_equalContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#plus}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPlus(simplfParser.PlusContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#minus}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMinus(simplfParser.MinusContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#slash}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSlash(simplfParser.SlashContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#star}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStar(simplfParser.StarContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#bang}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBang(simplfParser.BangContext ctx);
	/**
	 * Visit a parse tree produced by {@link simplfParser#rparen}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRparen(simplfParser.RparenContext ctx);
}