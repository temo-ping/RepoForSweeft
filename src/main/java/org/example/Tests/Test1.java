package org.example.Tests;

public class Test1 {

    /*მოცემულია სტრინგი s რომელიც შეიცავს მხოლოდ პატარა ლათინურ ასოებს.
    დააბრუნეთ “YES” იმ შემთხვევაში თუ მაქსიმუმ 1 სიმბოლოს წაშლით სტრინგი
    შეიძლება გახდეს პალინდრომი. თუარადა “NO”
      მაგ: s=”afga” შედეგი=”YES” რადგანაც g ს წაშლით afa პალინდრომია.*/
    public static boolean canBePalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;
        char[] a = s.toCharArray();

        while (i < j) {
            if (a[i] == a[j]) {
                i++;
                j--;
            } else {

                return isPal(a, i + 1, j) || isPal(a, i, j - 1);
            }
        }
        return true;
    }


    private static boolean isPal(char[] a, int from, int to) {
        while (from < to) {
            if (a[from] != a[to]) return false;
            from++;
            to--;
        }
        return true;
    }
}
