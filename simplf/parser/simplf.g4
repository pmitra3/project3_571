grammar simplf;
@header {
package simplf.parser;
import simplf.Stmt;
import simplf.Expr;
}
program
    : declaration* ;

declaration
    : funDecl | varDecl | statement ;
funDecl
    : FUN id LEFT_PAREN RIGHT_PAREN block
    | FUN id LEFT_PAREN params RIGHT_PAREN block ;
params
    : id (COMMA id)* ;
varDecl
    : VAR id SEMICOLON
    | VAR id EQUAL expression SEMICOLON ;
statement
    : exprStatement
    | ifStatement
    | printStatement
    | whileStatement
    | forStatement
    | block ;
block
    : LEFT_BRACE program RIGHT_BRACE ;
ifStatement
    : IF LEFT_PAREN expression RIGHT_PAREN statement
    | IF LEFT_PAREN expression RIGHT_PAREN statement ELSE statement ;
whileStatement
    : WHILE LEFT_PAREN expression RIGHT_PAREN statement ;
forStatement
    : FOR LEFT_PAREN expression SEMICOLON expression SEMICOLON expression RIGHT_PAREN statement ;
exprStatement
    : expression SEMICOLON ;
printStatement
    : PRINT expression SEMICOLON ;
arguments
    : expression (COMMA expression)* ;
expression
    : assignment ;
assignment
    : id EQUAL assignment
    | logical ;
logical
    : logical or equality
    | logical and equality
    | equality ;
equality
    : equality equal_equal comparison
    | equality bang_equal comparison
    | comparison ;
comparison
    : comparison greater term
    | comparison greater_equal term
    | comparison less term
    | comparison less_equal term
    | term ;
term
    : term plus factor
    | term minus factor
    | factor ;
factor
    : factor star unary
    | factor slash unary
    | unary ;
unary
    : minus unary
    | bang unary
    | call ;
call
    : primary LEFT_PAREN arguments? rparen
    | primary ;
lambda
    : LAMBDA params COLON expression ;
primary
    : LEFT_PAREN expression RIGHT_PAREN
    | lambda
    | literal
    | id ;
literal
    : STRINGLIT
    | NUMBER
    | TRUE
    | FALSE
    | NIL ;
id : IDENTIFIER ;
or : OR ;
and : AND ;
bang_equal : BANG_EQUAL ;
equal_equal : EQUAL_EQUAL ;
greater : GREATER ;
greater_equal : GREATER_EQUAL ;
less : LESS ;
less_equal : LESS_EQUAL ;
plus : PLUS ;
minus : MINUS ;
star : STAR ;
slash : SLASH ;
bang : BANG ;
rparen : RIGHT_PAREN ;
LEFT_PAREN  : '(' ;
RIGHT_PAREN : ')' ;
LEFT_BRACE  : '{' ;
RIGHT_BRACE : '}' ;
COMMA       : ',' ;
DOT         : '.' ;
MINUS       : '-' ;
PLUS        : '+' ;
SEMICOLON   : ';' ;
COLON       : ':' ;
STAR        : '*' ;
SLASH       : '/' ;
BANG        : '!' ;
BANG_EQUAL  : '!=' ;
EQUAL       : '=' ;
EQUAL_EQUAL : '==' ;
GREATER     : '>' ;
GREATER_EQUAL   : '>=' ;
LESS        : '<' ;
LESS_EQUAL  : '<=' ;
AND         : 'and' ;
CLASS       : 'class' ;
ELSE        : 'else' ;
FALSE       : 'false' ;
FOR         : 'for' ;
FUN         : 'fun' ;
IF          : 'if' ;
NIL         : 'nil' ;
OR          : 'or' ;
PRINT       : 'print' ;
SUPER       : 'super' ;
THIS        : 'this' ;
TRUE        : 'true' ;
VAR         : 'var' ;
WHILE       : 'while' ;
LAMBDA      : 'lambda' ;
IDENTIFIER  : [a-zA-Z_][a-zA-Z0-9_]* ;
STRINGLIT   : '"' (~["\n\r])* '"' ;
NUMBER      : [0-9]+ | [0-9]+'.'[0-9]+ ;
COMMENT     : '//' (~[\n])* '\n' -> skip ;
WHITESPACE  : [ \r\n\t]+ -> skip ;
