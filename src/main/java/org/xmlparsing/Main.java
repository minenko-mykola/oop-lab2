package org.xmlparsing;


import org.xmlparsing.models.Gun;
import org.xmlparsing.parsers.domparser.DomParser;
import org.xmlparsing.parsers.saxparser.SaxParser;
import org.xmlparsing.parsers.staxparser.StaxParser;
import org.xmlparsing.parsers.templates.ParserContext;
import org.xmlparsing.transformers.GunsTransformer;

import java.io.File;
import java.util.ArrayList;

public class Main {
    static void main() {

        String path = "src/main/java/org/xmlparsing/xmlfiles/guns.xml";

        File file = new File(path);

        //DOM Parser
        ParserContext.setParser(new DomParser(file));

        System.out.println("DOM Parser:\n");
        ArrayList<Gun> domGuns = ParserContext.getParser().parse();

        for (Gun gun : domGuns)
        {
            System.out.println("Gun ID:" + gun.getId());
            System.out.println("Gun model:" + gun.getModel());
        }

        //SAX Parser
        ParserContext.setParser(new SaxParser(file));

        System.out.println("SAX Parser:\n");
        ArrayList<Gun> saxGuns = ParserContext.getParser().parse();

        for (Gun gun : saxGuns)
        {
            System.out.println("Gun ID:" + gun.getId());
            System.out.println("Gun model:" + gun.getModel());
        }

        //StAX Parser
        System.out.println("StAX Parser:\n");
        ParserContext.setParser(new StaxParser(file));
        ArrayList<Gun> staxGuns = ParserContext.getParser().parse();

        for (Gun gun : staxGuns)
        {
            System.out.println("Gun ID:" + gun.getId());
            System.out.println("Gun model:" + gun.getModel());
        }

        GunsTransformer.transformXml();
    }
}
