package org.example.Tests;

public class Test4 {

    /*შემოგდით დიდი ციფრი ინტეჯერების მასივის სახით. მასივი არ იწყება 0 ით.
     დაუმატე ამ რიცხვს 1 და დააბრუნე ისევ მასივის სახით
      მაგ: number=[1,2,3] result = [1,2,4]. 123+1 =124*/
    public static int[] plusOne(int[] number) {
        int n = number.length;


        for (int i = n - 1; i >= 0; i--) {
            if (number[i] < 9) {
                number[i]++;
                return number;
            }
            number[i] = 0;
        }


        int[] result = new int[n + 1];
        result[0] = 1;
        return result;
    }

}
