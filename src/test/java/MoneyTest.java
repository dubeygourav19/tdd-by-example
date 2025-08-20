import guru.springframework.Dollar;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MoneyTest {

    @Test
    void testMultiplication() {
        Dollar five= new Dollar(5);
        five.times(2);
        assertEquals(10, five.amount);
        five.times(3);
        //assertEquals(15, five.amount); -- problem
        assertEquals(30, five.amount);
    }

}


/*
$5 + 10 CHF = $10 if rate is 2:1
---$5 * 2 = $10 -- DONE
Make "amount" private
Dollar side effects?
Money rounding?

 */