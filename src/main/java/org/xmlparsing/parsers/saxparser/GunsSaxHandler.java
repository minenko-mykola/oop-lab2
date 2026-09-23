package org.xmlparsing.parsers.saxparser;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlparsing.models.*;

import java.util.ArrayList;

public class GunsSaxHandler extends DefaultHandler
{
    private boolean isModel = false;
    private boolean isHandy = false;
    private boolean isOrigin = false;
    private boolean isFiringRangeCategory = false;
    private boolean isAimingRange = false;
    private boolean isHasMagazine = false;
    private boolean isHasOptics = false;
    private boolean isMaterial = false;

    private Gun currentGun;
    private TTC currentTtc;
    private ArrayList<Material> materials;
    private final ArrayList<Gun> guns = new ArrayList<>();

    public ArrayList<Gun> getGuns() {
        return guns;
    }

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) {
        if (qName.equalsIgnoreCase("gun"))
        {
            currentGun = new Gun();
            currentTtc = new TTC();
            materials = new ArrayList<>();

            String id = attributes.getValue("id");
            if (id != null) {
                currentGun.setId(id);
            }
        }
        else if (qName.equalsIgnoreCase("model")) {
            isModel = true;
        }
        else if (qName.equalsIgnoreCase("handy")) {
            isHandy = true;
        }
        else if (qName.equalsIgnoreCase("origin")) {
            isOrigin = true;
        }
        else if (qName.equalsIgnoreCase("firingrangecategory")) {
            isFiringRangeCategory = true;
        }
        else if (qName.equalsIgnoreCase("aimingrange")) {
            isAimingRange = true;
        }
        else if (qName.equalsIgnoreCase("hasmagazine")) {
            isHasMagazine = true;
        }
        else if (qName.equalsIgnoreCase("hasoptics")) {
            isHasOptics = true;
        }
        else if (qName.equalsIgnoreCase("material")) {
            isMaterial = true;
        }
    }

    @Override
    public void endElement(String uri, String localName, String qName)
    {
        if (qName.equalsIgnoreCase("gun"))
        {
            currentGun.setTtc(currentTtc);
            currentGun.setMaterials(materials);
            guns.add(currentGun);
        }
        else if (qName.equalsIgnoreCase("model")) {
            isModel = false;
        }
        else if (qName.equalsIgnoreCase("handy")) {
            isHandy = false;
        }
        else if (qName.equalsIgnoreCase("origin")) {
            isOrigin = false;
        }
        else if (qName.equalsIgnoreCase("firingrangecategory")) {
            isFiringRangeCategory = false;
        }
        else if (qName.equalsIgnoreCase("aimingrange")) {
            isAimingRange = false;
        }
        else if (qName.equalsIgnoreCase("hasmagazine")) {
            isHasMagazine = false;
        }
        else if (qName.equalsIgnoreCase("hasoptics")) {
            isHasOptics = false;
        }
        else if (qName.equalsIgnoreCase("material")) {
            isMaterial = false;
        }
    }

    @Override
    public void characters(char[] ch, int start, int length) {
        String data = new String(ch, start, length).trim();
        if (data.isEmpty()) return;

        if (isModel) {
            currentGun.setModel(data);
        }
        else if (isHandy) {
            if (data.equalsIgnoreCase("one-handed")) {
                currentGun.setHandy(Handy.OneHanded);
            }
            else if (data.equalsIgnoreCase("two-handed")) {
                currentGun.setHandy(Handy.TwoHanded);
            }
        }
        else if (isOrigin) {
            currentGun.setOrigin(data);
        }
        else if (isFiringRangeCategory) {
            currentTtc.setFiringRangeCategory(FiringRangeCategory.valueOf(data));
        }
        else if (isAimingRange) {
            currentTtc.setAimingRange(Integer.parseInt(data));
        }
        else if (isHasMagazine) {
            currentTtc.setHasMagazine(Boolean.parseBoolean(data));
        }
        else if (isHasOptics) {
            currentTtc.setHasOptics(Boolean.parseBoolean(data));
        }
        else if (isMaterial) {
            materials.add(Material.valueOf(data));
        }
    }
}