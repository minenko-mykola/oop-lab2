package org.xmlparsing.parsers.saxparser;

import org.xmlparsing.models.Gun;
import org.xmlparsing.parsers.exceptions.ParsingException;
import org.xmlparsing.parsers.templates.Parser;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;
import java.util.ArrayList;

public class SaxParser extends Parser
{
    private final SAXParser parser;
    private final GunsSaxHandler gunsSaxHandler;

    public SaxParser(File file) {
        super(file);

        try
        {
            SAXParserFactory saxParserFactory = SAXParserFactory.newInstance();
            parser = saxParserFactory.newSAXParser();
            gunsSaxHandler = new GunsSaxHandler();
        }
        catch (Exception e)
        {
            throw new IllegalStateException("Failed to initialize SAX Parser", e);
        }
    }

    @Override
    public ArrayList<Gun> parse() {
        try
        {
            parser.parse(file, gunsSaxHandler);
            // Повертаємо готовий список об'єктів із handler'а
            return gunsSaxHandler.getGuns();
        }
        catch (Exception e) {
            throw new ParsingException("Error while parsing:" + e);
        }
    }
}