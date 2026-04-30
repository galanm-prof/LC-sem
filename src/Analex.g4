lexer grammar Analex;

CONTEXT : 'CONTEXT ';
DEFAULT : 'DEFAULT';
EXPRESSIONS:'EXPRESSIONS';
VARIABLE: ('a'..'z'|'A'..'Z')+;
NUMBER:('0'..'9')+;
ASSIGN: '=';
PLUS: '+';
MINUS: '-';
TIMES: '*';
DIV: '/';

SEMICOLON:';';
OPENPARENTHESIS:'(';
CLOSEDPARENTHESIS:')';
OPENBRACKET: '{';
CLOSEDBRACKET: '}';
BT:('\t'|' ') ->skip;
FL:'\r'?'\n' ->skip;
COM: '//' (.)*? FL ->skip;

