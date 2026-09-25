package org.xmlparsing.parsers.staxparser;

import org.xmlparsing.models.*;
import org.xmlparsing.parsers.exceptions.ParsingException;
import org.xmlparsing.parsers.templates.Parser;

import javax.xml.stream.XMLEventReader;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.events.StartElement;
import javax.xml.stream.events.EndElement;
import javax.xml.stream.events.XMLEvent;
import javax.xml.stream.events.Characters;
import javax.xml.stream.events.Attribute;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Iterator;

public class StaxParser extends Parser
{
    private final File file; // Зберігаємо файл, щоб можна було перевикористовувати reader за потреби

    // Прапорці для відстеження поточного тегу
    private boolean isModel = false;
    private boolean isHandy = false;
    private boolean isOrigin = false;
    private boolean isFiringRangeCategory = false;
    private boolean isAimingRange = false;
    private boolean isHasMagazine = false;
    private boolean isHasOptics = false;
    private boolean isMaterial = false;

    // Тимчасові об'єкти для поточного елемента
    private Gun currentGun;
    private TTC currentTtc;
    private ArrayList<Material> materials;
    private final ArrayList<Gun> guns = new ArrayList<>();

    public StaxParser(File file) {
        super(file);
        this.file = file;
    }

    @Override
    public ArrayList<Gun> parse()
    {
        guns.clear();

        try
        {
            XMLInputFactory factory = XMLInputFactory.newInstance();
            XMLEventReader eventReader = factory.createXMLEventReader(new FileReader(file));

            while (eventReader.hasNext())
            {
                XMLEvent event = eventReader.nextEvent();

                if (event.isStartElement())
                {
                    parseStartElement(event);
                }
                else if (event.isEndElement())
                {
                    parseEndElement(event);
                }
                else if (event.isCharacters())
                {
                    Characters chars = event.asCharacters();

                    if (!chars.isWhiteSpace()) {
                        parseData(chars);
                    }
                }
            }
            eventReader.close();
        }
        catch (Exception e)
        {
            throw new ParsingException("Error while parsing:" + e);
        }

        return guns;
    }

    private void parseStartElement(XMLEvent event)
    {
        StartElement element = (StartElement) event;
        String tagName = element.getName().getLocalPart();

        if (tagName.equalsIgnoreCase("gun"))
        {
            // Створюємо нові екземпляри для кожної нової гармати
            currentGun = new Gun();
            currentTtc = new TTC();
            materials = new ArrayList<>();

            Iterator<Attribute> iterator = element.getAttributes();
            while (iterator.hasNext())
            {
                Attribute attribute = iterator.next();
                if (attribute.getName().getLocalPart().equalsIgnoreCase("id"))
                {
                    currentGun.setId(attribute.getValue());
                }
            }
        }
        else if (tagName.equalsIgnoreCase("model"))
        {
            isModel = true;
        }
        else if (tagName.equalsIgnoreCase("handy"))
        {
            isHandy = true;
        }
        else if (tagName.equalsIgnoreCase("origin"))
        {
            isOrigin = true;
        }
        else if (tagName.equalsIgnoreCase("firingrangecategory"))
        {
            isFiringRangeCategory = true;
        }
        else if (tagName.equalsIgnoreCase("aimingrange"))
        {
            isAimingRange = true;
        }
        else if (tagName.equalsIgnoreCase("hasmagazine"))
        {
            isHasMagazine = true;
        }
        else if (tagName.equalsIgnoreCase("hasoptics"))
        {
            isHasOptics = true;
        }
        else if (tagName.equalsIgnoreCase("material"))
        {
            isMaterial = true;
        }
    }

    private void parseEndElement(XMLEvent event)
    {
        EndElement element = (EndElement) event;
        String tagName = element.getName().getLocalPart();

        if (tagName.equalsIgnoreCase("gun"))
        {
            // Зв'язуємо вкладені об'єкти та додаємо гармату до загального списку
            currentGun.setTtc(currentTtc);
            currentGun.setMaterials(materials); // Переконайтеся, що такий метод є в моделі Gun
            guns.add(currentGun);
        }
        else if (tagName.equalsIgnoreCase("model"))
        {
            isModel = false;
        }
        else if (tagName.equalsIgnoreCase("handy"))
        {
            isHandy = false;
        }
        else if (tagName.equalsIgnoreCase("origin"))
        {
            isOrigin = false;
        }
        else if (tagName.equalsIgnoreCase("firingrangecategory"))
        {
            isFiringRangeCategory = false;
        }
        else if (tagName.equalsIgnoreCase("aimingrange"))
        {
            isAimingRange = false;
        }
        else if (tagName.equalsIgnoreCase("hasmagazine"))
        {
            isHasMagazine = false;
        }
        else if (tagName.equalsIgnoreCase("hasoptics"))
        {
            isHasOptics = false;
        }
        else if (tagName.equalsIgnoreCase("material"))
        {
            isMaterial = false;
        }
    }

    private void parseData(Characters element)
    {
        String data = element.getData().trim();
        if (data.isEmpty()) return;

        if (isModel)
        {
            currentGun.setModel(data);
        }
        else if (isHandy)
        {
            // Використовуємо ваш enum метод або перевірку
            if (data.equalsIgnoreCase("one-handed"))
            {
                currentGun.setHandy(Handy.OneHanded);
            }
            else if (data.equalsIgnoreCase("two-handed"))
            {
                currentGun.setHandy(Handy.TwoHanded);
            }
        }
        else if (isOrigin)
        {
            currentGun.setOrigin(data);
        }
        else if (isFiringRangeCategory)
        {
            currentTtc.setFiringRangeCategory(FiringRangeCategory.valueOf(data));
        }
        else if (isAimingRange)
        {
            currentTtc.setAimingRange(Integer.parseInt(data));
        }
        else if (isHasMagazine)
        {
            currentTtc.setHasMagazine(Boolean.parseBoolean(data));
        }
        else if (isHasOptics)
        {
            currentTtc.setHasOptics(Boolean.parseBoolean(data));
        }
        else if (isMaterial)
        {
            materials.add(Material.valueOf(data));
        }
    }
}