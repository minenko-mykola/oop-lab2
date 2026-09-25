package org.xmlparsing.parsers.templates;

import org.xmlparsing.models.Gun;
import org.xmlparsing.parsers.exceptions.ParsingException;

import java.io.File;
import java.util.ArrayList;

public abstract class Parser
{
    protected final File file;

    public Parser(File file) {
        this.file = file;
    }

    public abstract ArrayList<Gun> parse() throws ParsingException;

    @Override
    public boolean equals(Object object) {

        // Перевірка на самопосилання та null / інший тип
        if(object == null) return false;
        if (!(object instanceof Parser parser)) return false;

        return this.file.equals(parser.file);

    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.file);
    }
}
