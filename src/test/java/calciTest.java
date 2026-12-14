
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class calciTest {

    calci c = new calci();

    @Test
    public void testAddition() {
        assertEquals(15, c.add(10, 5));
    }

    @Test
    public void testSubtraction() {
        assertEquals(5, c.subtract(10, 5));
    }

    @Test
    public void testMultiplication() {
        assertEquals(60, c.multiply(10, 5)); 
        // FAIL intentionally: actual result is 50
    }

    @Test
    public void testDivision() {
        assertEquals(2, c.divide(10, 5));
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
                () -> c.divide(10, 0));
    }
}
