package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import static org.example.Tests.Test1.canBePalindrome;
import static org.example.Tests.Test2.printAllCombinations;
import static org.example.Tests.Test3.mergeLists;
import static org.example.Tests.Test4.plusOne;
import static org.example.Tests.Test5.maxArea;

public class Main {
    public static void main(String[] args) {
   /*
        Scanner sc = new Scanner(System.in);
        String s = sc.next().toLowerCase();
        boolean ok = canBePalindrome(s);
        if (ok) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
        sc.close();
*/
        /*
        //Test2
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        printAllCombinations(n);
        sc.close();*/

        //Test3
        /*List<Integer> list1 = Arrays.asList(1, 2, 4);
        List<Integer> list2 = Arrays.asList(1, 3, 4);

        List<Integer> merged = mergeLists(list1, list2);
        System.out.println(merged);*/

        //Test4
        /*
        int[] number = {1, 2, 3};
        int[] result = plusOne(number);
        System.out.println(Arrays.toString(result));

        int[] number2 = {9, 9, 9};
        System.out.println(Arrays.toString(plusOne(number2)));
        */

        //Test5
        /*int[] heights = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int result = maxArea(heights);
        System.out.println(result);*/


    }
    }