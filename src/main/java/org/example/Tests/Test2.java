package org.example.Tests;

public class Test2 {

    /*შემოგდის რაოდენობა int n. დაწერე მეთოდი რომელიც დაბეჭდავს ყველა შესაძლო
     კომბინაციას n რაოდენობის ფრჩხილების გახსნის და დახურვის.
       მაგ: n=2 result={}{}, {{}}*/

    public static void printAllCombinations(int n) {
        if (n <= 0) {
            System.out.println("");
            return;
        }
        StringBuilder sb = new StringBuilder();
        backtrack(sb, 0, 0, n);
    }


    private static void backtrack(StringBuilder sb, int open, int close, int n) {
        if (open == n && close == n) {
            System.out.println(sb.toString());
            return;
        }


        if (open < n) {
            sb.append('{');
            backtrack(sb, open + 1, close, n);
            sb.deleteCharAt(sb.length() - 1); // უკან წაღება (undo)
        }


        if (close < open) {
            sb.append('}');
            backtrack(sb, open, close + 1, n);
            sb.deleteCharAt(sb.length() - 1);
        }
}
}
