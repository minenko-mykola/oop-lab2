package org.xmlparsing.parsers.templates;

public class ParserContext {
    protected static Parser parser;

    public static Parser getParser() {
        return parser;
    }

    public static void setParser(Parser parser) {
        ParserContext.parser = parser;
    }
}