package org.xmlparsing.comparators;

import org.xmlparsing.models.Gun;
import java.util.Comparator;

public class GunIdComparator implements Comparator<Gun> {
    @Override
    public int compare(Gun g1, Gun g2) {
        // Захист від null самих об'єктів Gun
        if (g1 == null && g2 == null) return 0;
        if (g1 == null) return -1; // null вважаємо "меншим"
        if (g2 == null) return 1;

        // Безпечне порівняння полів, навіть якщо ID дорівнює null
        return Comparator.comparing(
                Gun::getId,
                Comparator.nullsFirst(String::compareTo)
        ).compare(g1, g2);
    }
}