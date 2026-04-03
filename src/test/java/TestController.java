import org.example.Calculator;
import org.junit.Assert;
import org.junit.Test;

public class TestController {
    @Test
    public void testAddTwoNumbersShouldReturnCorrectSum(){
        Calculator calculator=new Calculator();
        int x=10;
        int y=8;
        int sum=calculator.add(x,y);
        Assert.assertEquals("sum of the numbers is not correct",18,sum);
    }
    @Test
    public void testAddTwoNegativeNumbersShouldReturnNegativeSum(){
        Calculator calculator=new Calculator();
        int x=-10;
        int y=-8;
        int sum=calculator.add(x,y);
        Assert.assertEquals("sum of the numbers is not correct",-18,sum);
        Assert.assertTrue("sum of two negative numbers should be negative",sum<0);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testAddShouldThrowIllegalArgumentExceptionIfSumExceedsIntegerMax(){
        Calculator calculator=new Calculator();
        int x=Integer.MAX_VALUE;
        int y=10;
        int sum=calculator.add(x,y);
    }
    @Test
    public void testSubstractTwoNumbersShouldReturnCorrectDifference(){
        Calculator calculator=new Calculator();
        int x=30;
        int y=10;
        int diff=calculator.subStract(x,y);
        Assert.assertEquals("Difference of the two numbers is not correct",20,diff);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testSubstractShouldThrowIllegalArgumentExceptionIfDiffExceedsIntegerMin(){
        Calculator calculator=new Calculator();
        int x=Integer.MIN_VALUE;
        int y=10;
        calculator.subStract(x,y);
    }
    @Test
    public void testMultiplyTwoNumbersShouldReturnCorrectProduct(){
        Calculator calculator=new Calculator();
        int x=10;
        int y=8;
        int product=calculator.multiply(x,y);
        Assert.assertEquals("Product of the numbers is not correct",80,product);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testMultiplyShouldThrowExceptionIfExceedsIntegerMax(){
        Calculator calculator=new Calculator();
        int x=Integer.MAX_VALUE;
        int y=10;
        calculator.multiply(x,y);

    }
    @Test
    public void testMultiplyShouldReturnPositiveNumberIfTheNumbersAreNegative(){
        Calculator calculator=new Calculator();
        int x=-3;
        int y=-6;
        int res=calculator.multiply(x,y);
        Assert.assertTrue("Product of two negative number should be Positive",res>0);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testDevideNumberWithZeroShoudThrowAnException(){
        Calculator calculator=new Calculator();
        int x=10;
        int y=0;
        calculator.divide(x,y);
    }
}
