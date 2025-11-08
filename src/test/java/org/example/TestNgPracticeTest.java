package org.example;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.Assert;

public class TestNgPracticeTest {

    @Test
    public void testSum(){
        int a=5; int b=10;
        Assert.assertEquals(a+b, 15);
    }

    @DataProvider(name="numbers")
    public Object[][] data(){
        return new Object[][]{{1,2,3}, {4,5,9}};
    }

    @Test(dataProvider = "numbers")
    public void testAddition(int a, int b, int expected){
        Assert.assertEquals(a+b, expected);
    }
}
