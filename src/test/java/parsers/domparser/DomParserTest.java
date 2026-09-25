package parsers.domparser;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.xmlparsing.models.*;
import org.xmlparsing.parsers.domparser.DomParser;
import org.xmlparsing.parsers.exceptions.ParsingException;

import java.io.File;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class DomParserTest {

    private String validFilePath = "src/test/java/xmlfiles/valid_guns.xml";
    private String invalidFilePath = "src/test/java/xmlfiles/invalid_guns.xml";

    @Test
    @DisplayName("Парсинг валідного XML файлу повертає коректний список зброї")
    void parseValidXml()
    {
        DomParser validParser = new DomParser(new File(validFilePath));

        ArrayList<Gun> actualGuns = validParser.parse();

        ArrayList<Gun> expectedGuns = new ArrayList<>();

        Gun expectedGun = new Gun();

        expectedGun.setId("gun_01");
        expectedGun.setModel("AK-47");
        expectedGun.setHandy(Handy.TwoHanded);
        expectedGun.setOrigin("USSR");

        TTC ttc = new TTC();

        ttc.setFiringRangeCategory(FiringRangeCategory.Medium);
        ttc.setAimingRange(400);
        ttc.setHasMagazine(true);
        ttc.setHasOptics(false);

        ArrayList<Material> materials = new ArrayList<>();

        materials.add(Material.Polymer);
        materials.add(Material.Steel);

        expectedGun.setTtc(ttc);
        expectedGun.setMaterials(materials);

        expectedGuns.add(expectedGun);

        assertArrayEquals(expectedGuns.toArray(), actualGuns.toArray(), "Дані розпарсилися неправильно");
    }

    @Test
    @DisplayName("Парсинг невалідного XML файлу має викидати виняток ParsingException")
    void parseInvalidXml()
    {
        assertThrows(ParsingException.class, () -> {
            DomParser invalidParser = new DomParser(new File(invalidFilePath));

            invalidParser.parse();
        }, "Очікувався виняток ParsingException через невалідну структуру XML");
    }
}