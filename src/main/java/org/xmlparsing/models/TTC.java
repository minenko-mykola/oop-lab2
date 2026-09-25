package org.xmlparsing.models;

public class TTC
{
    private FiringRangeCategory firingRangeCategory;
    private int aimingRange;
    private boolean hasMagazine;
    private boolean hasOptics;

    public FiringRangeCategory getFiringRangeCategory() {
        return firingRangeCategory;
    }

    public void setFiringRangeCategory(FiringRangeCategory firingRangeCategory) {
        this.firingRangeCategory = firingRangeCategory;
    }

    public int getAimingRange() {
        return aimingRange;
    }

    public void setAimingRange(int aimingRange) {
        this.aimingRange = aimingRange;
    }

    public boolean isHasMagazine() {
        return hasMagazine;
    }

    public void setHasMagazine(boolean hasMagazine) {
        this.hasMagazine = hasMagazine;
    }

    public boolean isHasOptics() {
        return hasOptics;
    }

    public void setHasOptics(boolean hasOptics) {
        this.hasOptics = hasOptics;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof TTC ttc)) return false;

        return java.util.Objects.equals(this.firingRangeCategory, ttc.firingRangeCategory) &&
                this.aimingRange == ttc.aimingRange &&
                this.hasMagazine == ttc.hasMagazine &&
                this.hasOptics == ttc.hasOptics;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(firingRangeCategory, aimingRange, hasMagazine, hasOptics);
    }
}
