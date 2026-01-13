package com.sqlcompiler.compiler;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

import com.sqlcompiler.parser.MergeLexer;
import com.sqlcompiler.parser.MergeParser;

public class MergeParserApp {

    public static void main(String[] args) throws Exception {

        String input =
            "MERGE INTO target USING source ON id = id " +
            "WHEN MATCHED THEN UPDATE SET name = name " +
            "WHEN NOT MATCHED THEN INSERT (id, name) VALUES (id, name)";

        CharStream cs = CharStreams.fromString(input);
        MergeLexer lexer = new MergeLexer(cs);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        MergeParser parser = new MergeParser(tokens);

        ParseTree tree = parser.program();
        System.out.println(tree.toStringTree(parser));
    }
}
