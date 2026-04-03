package org.example;

import singleton.examples.SingletonOne;

public class Main {
    public static void main(String[] args) {
//        Calculator calculator=new Calculator();
//        int x=10;
//        int y=20;
//        int z=30;
//      int res=  calculator.calculateEquation(x,y,z);
//        System.out.println(res);
       SingletonOne  singletonOne1= SingletonOne.getInstance();
       SingletonOne  singletonOne2= SingletonOne.getInstance();
        System.out.println(singletonOne1==singletonOne2);
    }

}