package org.example;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;

public class CalculatorTest {
    Calculator calculator;

    @BeforeClass
    public void setup(){
        calculator = new Calculator();
    }

    @Test
    public void AddTest(){
        Assert.assertEquals(calculator.add(1,2), 3);
    }

    @Test
    public void subtractTest(){
        Assert.assertEquals(calculator.subtract(10,8),2);
    }

    @Test
    public void multiplyTest(){
        Assert.assertEquals(calculator.multiply(10,8),80);
    }

    @Test
    public void divisionTest(){
        Assert.assertEquals(calculator.divide(10,5),2);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void divideByZero(){
        calculator.divide(10,0);
    }

}
