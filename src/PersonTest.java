import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersonTest
{
    @Test
    void testConstructorAndMethods()
    {
        Person p = new Person("1", "Mary", "Smith", "Dr.", 2000);

        assertEquals("Mary Smith", p.fullName());
        assertEquals("Dr. Mary Smith", p.formalName());
        assertEquals(25, p.getAge(2025));
        assertEquals("1,Mary,Smith,Dr.,2000", p.toCSV());
    }

    @Test
    void testEquals()
    {
        Person p1 = new Person("1", "A", "B", 1990);
        Person p2 = new Person("1", "X", "Y", 2000);
        assertEquals(p1, p2);
    }
}
