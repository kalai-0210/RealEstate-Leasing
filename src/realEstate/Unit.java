package realEstate;

public class Unit {
    private int unitId;
    private Property property;
    private boolean isVacant = true;

    public Unit(int unitId, Property property) {
        this.unitId = unitId;
        this.property = property;
    }

    public int getUnitId() { return unitId; }
    public Property getProperty() { return property; }
    public boolean isVacant() { return isVacant; }

    public void setVacant(boolean vacant) { isVacant = vacant; }

    @Override
    public String toString() {
        return "Unit ID: " + unitId + " | Property: " + property.getName() + 
               " | Status: " + (isVacant ? "Vacant" : "Occupied");
    }
}