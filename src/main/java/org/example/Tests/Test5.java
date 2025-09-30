package org.example.Tests;

public class Test5 {

    /*შემოგდის მთელი რიცხვების მასივი heights, რომლის სიგრძეა n. გატარებულია n
     ვერტიკალური ხაზი ისე, რომ i-ე ხაზის ორი ბოლო წერტილი არის (i, 0) და (i,
     height[i]). იპოვეთ ორი ასეთი ვერტიკალური ხაზი რომლებიც x-ს ღერძთან ერთად
     შექმნიან კონტეინერს ისე, რომ ამ კონტეინერის ფართობი იყოს მაქსიმალური და
     დააბრუნეთ ეს ფართობი შედეგად.
     მაგ: heights = [1,8,6,2,5,4,8,3,7] result= 49. 7x7=49*/

    public static int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        int max = 0;

        while (left < right) {
            int height = Math.min(heights[left], heights[right]);
            int width = right - left;
            int area = height * width;

            if (area > max) {
                max = area;
            }


            if (heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }
        }

        return max;
    }
}
