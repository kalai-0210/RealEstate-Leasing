package realEstate;

public class Property {
    private int propertyId;
    private String name;
    private String address;

    public Property(int propertyId, String name, String address) {
        this.propertyId = propertyId;
        this.name = name;
        this.address = address;
    }

    public int getPropertyId() { return propertyId; }
    public String getName() { return name; }
    public String getAddress() { return address; }

    @Override
    public String toString() {
        return "Property ID: " + propertyId + ", Name: " + name + ", Address: " + address;
    }
}