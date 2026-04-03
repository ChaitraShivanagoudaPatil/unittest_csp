package org.example;

public class Calculator {
    //(2x^2-3y+10)/z
    public int calculateEquation(int x,int y,int z){
        int xSquared=square(x);
        int twoxSquared=multiply(2,xSquared);
        int threeMutipliedY=multiply(3,y);
        int difference=subStract(twoxSquared,threeMutipliedY);
        int totalsum=add(difference,10);
        return divide(totalsum,z);

    }
    public int add(int x,int y){
        long longX=x;
        long longY=y;
        long longSum=longX+longY;
        if(longSum>Integer.MAX_VALUE){
            throw new IllegalArgumentException();
        }

        return x+y;
    }
    public int subStract(int x,int y){
        long longX=x;
        long longY=y;
        if(longX-longY<Integer.MIN_VALUE){
            throw new IllegalArgumentException();
        }
        return x-y;
    }
    public int multiply(int x,int y){
        long longX=x;
        long longY=y;
        if(longX*longY>Integer.MAX_VALUE){
            throw new IllegalArgumentException();
        }
        return x*y;
    }
    public int square(int x){
        return multiply(x,x);
    }
    public int divide(int x,int y){
        if (y == 0) {
            throw new IllegalArgumentException();
        }
        return x/y;
    }

}
