public class Product
{
    private String name;
    private String description;
    private final String ID;
    private double cost;

    public Product(String ID, String name, String description, double cost)
    {
        this.ID = ID;
        this.name = name;
        this.description = description;
        this.cost = cost;
    }

    public String getID() { return ID; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getCost() { return cost; }

    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setCost(double cost) { this.cost = cost; }

    public String toCSV()
    {
        return ID + "," + name + "," + description + "," + cost;
    }

    public String toJSON()
    {
        return "{ \"ID\":\"" + ID + "\", \"name\":\"" + name +
                "\", \"description\":\"" + description +
                "\", \"cost\":" + cost + " }";
    }

    public String toXML()
    {
        return "<Product><ID>" + ID + "</ID><Name>" + name +
                "</Name><Description>" + description +
                "</Description><Cost>" + cost + "</Cost></Product>";
    }

    @Override
    public String toString()
    {
        return name + " ($" + cost + ")";
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) return true;
        if (!(obj instanceof Product)) return false;
        Product p = (Product) obj;
        return ID.equals(p.ID);
    }
}
