package org.xmlparsing.transformers;

import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.io.File;

public class GunsTransformer
{
    private static final String xlstPath = "src/main/java/org/xmlparsing/xmlfiles/transform.xslt";
    private static final String inputPath = "src/main/java/org/xmlparsing/xmlfiles/guns.xml";
    private static final String outputPath = "src/main/java/org/xmlparsing/xmlfiles/groupped_guns.xml";

    public static void transformXml() {
        try {
            TransformerFactory factory = TransformerFactory.newInstance();
            Source xslt = new StreamSource(new File(xlstPath));
            Transformer transformer = factory.newTransformer(xslt);

            Source text = new StreamSource(new File(inputPath));
            transformer.transform(text, new StreamResult(new File(outputPath)));

            System.out.println("XSLT перетворення успішно виконано!");
        }
        catch(Exception e)
        {
            throw new RuntimeException(e);
        }
    }
}
