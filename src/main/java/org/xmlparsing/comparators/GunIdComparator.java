package org.xmlparsing.comparators;

import org.xmlparsing.models.Gun;

import java.util.Comparator;

public class GunIdComparator implements Comparator<Gun>
{
    @Override
    public int compare(Gun g1, Gun g2) {
        return g1.getId().compareTo(g2.getId());
    }
}
