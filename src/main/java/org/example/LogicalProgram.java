package org.example;

public class LogicalProgram {
    public static boolean isPrime(int num){
     if(num<=1){
         return false;
     }
     if(num==2){
         return true;
     }
     if(num%2==0){
         return false;
     }
     for(int i=3;i<Math.sqrt(num);i+=2){
         if(num%i==0){
             return false;
         }
     }
    return true;
    }
    public static int secondLargestElementInAnArray(int[] arr){
        if(arr==null &&arr.length<2){
            throw new IllegalArgumentException("Array must have atleast 2 elements");
        }
        int firstLargest=Integer.MIN_VALUE;
        int secondLargest=Integer.MIN_VALUE;
        for(int num : arr){
            if(num>firstLargest){
                secondLargest=firstLargest;
                firstLargest=num;
            } else if (num>secondLargest &&num!=firstLargest) {
                secondLargest=num;

            }
        }
        if(secondLargest==Integer.MIN_VALUE){
            throw new IllegalArgumentException("No second largest element found");
        }
        return secondLargest;
    }

    public static void main(String[] args) {

        System.out.println("Hello");
        System.out.println(isPrime(11));
//        int[] nums={-1,-2,-3,-8,1};
//        System.out.println(secondLargestElementInAnArray(nums));


    }
}
