package parsers.context;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.xmlparsing.parsers.domparser.DomParser;
import org.xmlparsing.parsers.templates.ParserContext;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

class ParserContextTest {

    private final String path = "src/main/java/org/xmlparsing/xmlfiles/guns.xml";
    private final DomParser expectedParser = new DomParser(new File(path));

    @Test
    @DisplayName("Отримання поточного парсера з контексту")
    void getParser()
    {
        ParserContext.setParser(expectedParser);
        assertEquals(expectedParser, ParserContext.getParser(), "Парсери відрізняються");
    }

    @Test
    @DisplayName("Встановлення нового парсера в контекст")
    void setParser()
    {
        ParserContext.setParser(expectedParser);
        assertEquals(expectedParser, ParserContext.getParser(), "Парсери відрізняються");
    }
}