package test;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import main.Calculator;

public class CalculatorTest {
    @Test
    public void testAddition() {
        Calculator calc = new Calculator();
        assertEquals(5, calc.add(2, 3));
        assertEquals(0, calc.add(-1, 1));
    }
}
