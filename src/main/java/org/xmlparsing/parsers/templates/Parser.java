package org.xmlparsing.parsers.templates;

import org.xmlparsing.models.Gun;

import java.io.File;
import java.util.ArrayList;

public abstract class Parser
{
    protected final File file;

    public Parser(File file) {
        this.file = file;
    }

    public abstract ArrayList<Gun> parse();
}
