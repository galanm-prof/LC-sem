parser grammar Anasint;
options{
   tokenVocab=Analex;
   }

// Parser Rules
program: contexts default  expressions EOF;

contexts: (context)+;

context: CONTEXT NUMBER assignments;

assignments: (assignment)+;

assignment: VARIABLE ASSIGN NUMBER SEMICOLON;

default: DEFAULT NUMBER;

expressions: EXPRESSIONS (expression SEMICOLON)*;

expression: expression1 ((PLUS|MINUS) expression)?;

expression1: expression2 (TIMES expression1)?;

expression2: VARIABLE OPENBRACKET NUMBER CLOSEDBRACKET #VarCtxt
| VARIABLE #Var
| NUMBER #Num
| OPENPARENTHESIS expression CLOSEDPARENTHESIS #ParExp
;