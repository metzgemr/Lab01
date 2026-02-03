import java.util.Calendar;

public class Person
{
    private String firstName;
    private String lastName;
    private final String ID;
    private String title;
    private int YOB;

    public Person(String ID, String firstName, String lastName, String title, int YOB)
    {
        this.ID = ID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.title = title;
        this.YOB = YOB;
    }

    public Person(String ID, String firstName, String lastName, int YOB)
    {
        this(ID, firstName, lastName, "", YOB);
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getID() { return ID; }
    public String getTitle() { return title; }
    public int getYOB() { return YOB; }

    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setTitle(String title) { this.title = title; }
    public void setYOB(int YOB) { this.YOB = YOB; }

    public String fullName()
    {
        return firstName + " " + lastName;
    }

    public String formalName()
    {
        return title + " " + fullName();
    }

    public int getAge()
    {
        int year = Calendar.getInstance().get(Calendar.YEAR);
        return year - YOB;
    }

    public int getAge(int year)
    {
        return year - YOB;
    }

    public String toCSV()
    {
        return ID + "," + firstName + "," + lastName + "," + title + "," + YOB;
    }

    public String toJSON()
    {
        return "{ \"ID\":\"" + ID + "\", \"firstName\":\"" + firstName +
                "\", \"lastName\":\"" + lastName + "\", \"title\":\"" + title +
                "\", \"YOB\":" + YOB + " }";
    }

    public String toXML()
    {
        return "<Person><ID>" + ID + "</ID><FirstName>" + firstName +
                "</FirstName><LastName>" + lastName +
                "</LastName><Title>" + title +
                "</Title><YOB>" + YOB + "</YOB></Person>";
    }

    @Override
    public String toString()
    {
        return formalName() + " (" + ID + ")";
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) return true;
        if (!(obj instanceof Person)) return false;
        Person other = (Person) obj;
        return ID.equals(other.ID);
    }
}
