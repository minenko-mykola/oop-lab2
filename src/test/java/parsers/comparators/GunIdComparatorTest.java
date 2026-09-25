package parsers.comparators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.xmlparsing.comparators.GunIdComparator;
import org.xmlparsing.models.Gun;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GunIdComparatorTest {

    private GunIdComparator comparator;
    private Gun g1;
    private Gun g2;

    @BeforeEach
    void setUp() {
        comparator = new GunIdComparator();
        g1 = new Gun();
        g2 = new Gun();
    }

    @Test
    @DisplayName("Порівняння, коли ID першої зброї лексикографічно менший")
    void compareLess() {
        g1.setId("A-100");
        g1.setModel("A");
        g2.setId("B-200");
        g2.setModel("B"); // Виправлено з g1 на g2

        // Спосіб 1: Перевірка результату самого компаратора (< 0)
        assertTrue(comparator.compare(g1, g2) < 0);

        // Спосіб 2: Перевірка сортування списку
        ArrayList<Gun> guns = new ArrayList<>(List.of(g2, g1)); // Неправильний порядок спочатку
        guns.sort(comparator);

        assertEquals(g1, guns.get(0), "G1 має бути першим");
        assertEquals(g2, guns.get(1), "G2 має бути другим");
    }

    @Test
    @DisplayName("Порівняння, коли ID обох одиниць зброї рівні")
    void compareEqual() {
        g1.setId("AK-47");
        g2.setId("AK-47");

        // Перевірка, що результат дорівнює 0
        assertEquals(0, comparator.compare(g1, g2));
    }

    @Test
    @DisplayName("Порівняння, коли ID першої зброї лексикографічно більший")
    void compareGreater() {
        g1.setId("M-16");
        g2.setId("AK-47");

        // Спосіб 1: Перевірка результату самого компаратора (> 0)
        assertTrue(comparator.compare(g1, g2) > 0);

        // Спосіб 2: Перевірка сортування списку
        ArrayList<Gun> guns = new ArrayList<>(List.of(g1, g2)); // Неправильний порядок спочатку
        guns.sort(comparator);

        assertEquals(g2, guns.get(0), "G2 (AK-47) має бути першим за алфавітом");
        assertEquals(g1, guns.get(1), "G1 (M-16) має бути другим");
    }
}