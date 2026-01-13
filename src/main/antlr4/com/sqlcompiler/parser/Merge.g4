grammar Merge;

program
    : mergeStmt EOF
    ;

mergeStmt
    : MERGE INTO table USING table ON condition
      whenMatched
      whenNotMatched
    ;

whenMatched
    : WHEN MATCHED THEN UPDATE SET assignments
    ;

whenNotMatched
    : WHEN NOT MATCHED THEN
      INSERT '(' columns ')' VALUES '(' values ')'
    ;

assignments
    : assignment (',' assignment)*
    ;

assignment
    : ID '=' ID
    ;

columns
    : ID (',' ID)*
    ;

values
    : ID (',' ID)*
    ;

condition
    : ID '=' ID
    ;

table
    : ID
    ;

MERGE : 'MERGE';
INTO : 'INTO';
USING : 'USING';
ON : 'ON';
WHEN : 'WHEN';
MATCHED : 'MATCHED';
NOT : 'NOT';
THEN : 'THEN';
UPDATE : 'UPDATE';
SET : 'SET';
INSERT : 'INSERT';
VALUES : 'VALUES';

ID : [a-zA-Z_][a-zA-Z0-9_]*;
WS : [ \t\r\n]+ -> skip;
