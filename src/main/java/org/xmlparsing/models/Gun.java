package org.xmlparsing.models;

import java.util.ArrayList;

public class Gun
{
    private String id;
    private String model;
    private Handy handy;
    private String origin;
    private TTC ttc;
    private ArrayList<Material> materials;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Handy getHandy() {
        return handy;
    }

    public void setHandy(Handy handy) {
        this.handy = handy;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public TTC getTtc() {
        return ttc;
    }

    public void setTtc(TTC ttc) {
        this.ttc = ttc;
    }

    public ArrayList<Material> getMaterials() {
        return materials;
    }

    public void setMaterials(ArrayList<Material> materials) {
        this.materials = materials;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof Gun gun)) return false;

        return java.util.Objects.equals(this.id, gun.id) &&
                java.util.Objects.equals(this.model, gun.model) &&
                this.handy == gun.handy && // enum безпечно порівнювати через == (він теж не падає, якщо якийсь null)
                java.util.Objects.equals(this.origin, gun.origin) &&
                java.util.Objects.equals(this.ttc, gun.ttc) &&
                java.util.Objects.equals(this.materials, gun.materials);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, model, handy, origin, ttc, materials);
    }
}
