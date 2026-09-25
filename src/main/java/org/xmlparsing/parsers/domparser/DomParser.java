package org.xmlparsing.parsers.domparser;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xmlparsing.models.*;
import org.xmlparsing.parsers.exceptions.ParsingException;
import org.xmlparsing.parsers.templates.Parser;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;

import java.io.File;

import java.util.ArrayList;

public class DomParser extends Parser
{
    private final Document document;

    public DomParser(File file) {
        super(file);

        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            document = builder.parse(file);

            document.getDocumentElement().normalize();
        }
        catch (Exception e)
        {
            // Перетворюємо важкі checked exceptions на Runtime,
            // адже якщо парсер не зміг створитися — це фатальний збій конфігурації
            throw new IllegalStateException("Failed to initialize DOM Parser", e);
        }
    }

    @Override
    public ArrayList<Gun> parse() {
        NodeList elements = (NodeList) document.getElementsByTagName("Gun");
        ArrayList<Gun> guns = new ArrayList<>();

        try
        {
            for (int i = 0;i < elements.getLength();i++)
            {
                Gun gun = parseGun(elements.item(i));
                guns.add(gun);
            }

            return guns;
        }
        catch (Exception e) {
            throw new ParsingException("Parsing failed:" + e);
        }
    }

    private Gun parseGun(Node node)
    {
        Gun gun = new Gun();
        ArrayList<Material> materials = new ArrayList<>();
        TTC ttc = new TTC();

        if (node.getNodeType() == Node.ELEMENT_NODE) {
            Element element = (Element) node;

            String id = element.getAttribute("id");
            String model = element.getElementsByTagName("Model").item(0).getTextContent();
            String handy = element.getElementsByTagName("Handy").item(0).getTextContent();
            String origin = element.getElementsByTagName("Origin").item(0).getTextContent();
            String firingRangeCategory = element.getElementsByTagName("FiringRangeCategory").item(0).getTextContent();
            String aimingRange = element.getElementsByTagName("AimingRange").item(0).getTextContent();
            String hasMagazine = element.getElementsByTagName("HasMagazine").item(0).getTextContent();
            String hasOptics = element.getElementsByTagName("HasOptics").item(0).getTextContent();
            NodeList materialNodes = element.getElementsByTagName("Material");

            if(handy.equalsIgnoreCase("two-handed"))
            {
                gun.setHandy(Handy.TwoHanded);
            }
            else if(handy.equalsIgnoreCase("one-handed"))
            {
                gun.setHandy(Handy.OneHanded);
            }

            gun.setId(id);

            gun.setModel(model);

            gun.setOrigin(origin);

            ttc.setFiringRangeCategory(FiringRangeCategory.valueOf(firingRangeCategory));

            ttc.setAimingRange(Integer.parseInt(aimingRange));

            ttc.setHasMagazine(Boolean.parseBoolean(hasMagazine));

            ttc.setHasOptics(Boolean.parseBoolean(hasOptics));

            for (int i = 0;i < materialNodes.getLength();i++)
            {
                materials.add(Material.valueOf(materialNodes.item(i).getTextContent()));
            }
        }

        gun.setTtc(ttc);
        gun.setMaterials(materials);

        return gun;
    }
}
