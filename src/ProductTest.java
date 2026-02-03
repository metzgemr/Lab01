import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductTest
{
    @Test
    void testProduct()
    {
        Product p = new Product("P1", "Laptop", "Gaming", 1200.0);
        assertEquals("P1,Laptop,Gaming,1200.0", p.toCSV());
    }
}
