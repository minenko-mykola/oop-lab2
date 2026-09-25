package parsers.staxparser;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.xmlparsing.models.*;
import org.xmlparsing.parsers.exceptions.ParsingException;
import org.xmlparsing.parsers.staxparser.StaxParser;

import java.io.File;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StaxParserTest {

    private String validFilePath = "src/test/java/xmlfiles/valid_guns.xml";
    private String invalidFilePath = "src/test/java/xmlfiles/invalid_guns.xml";

    @Test
    @DisplayName("Парсинг валідного XML файлу через StAX повертає коректний список зброї")
    void parseValidXml()
    {
        StaxParser validParser = new StaxParser(new File(validFilePath));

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
    @DisplayName("Парсинг невалідного XML файлу через StAX має викидати виняток ParsingException")
    void parseInvalidXml()
    {
        assertThrows(ParsingException.class, () -> {
            StaxParser invalidParser = new StaxParser(new File(invalidFilePath));

            invalidParser.parse();
        }, "Очікувався виняток ParsingException через невалідну структуру XML");
    }
}