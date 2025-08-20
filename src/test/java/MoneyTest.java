import guru.springframework.Dollar;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MoneyTest {

    @Test
    void testMultiplication() {
        Dollar five= new Dollar(5);
        Dollar product = five.times(2);
        assertEquals(10, product.amount);
        product = five.times(3);
        //assertEquals(30, product.amount);
        assertEquals(15, product.amount);
    }

    @Test
    public void testEquality() {
        assertTrue(new Dollar(5).equals(new Dollar(5)));
        assertFalse(new Dollar(5).equals(new Dollar(6)));
    }

}


/*
$5 + 10 CHF = $10 if rate is 2:1
---$5 * 2 = $10 -- DONE
Make "amount" private
--- Dollar side effects? -- DONE
Money rounding?
--- equals() --DONE
hashCode()
Equal null
Equal Object
 */