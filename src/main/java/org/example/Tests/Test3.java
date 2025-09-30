package org.example.Tests;

import java.util.ArrayList;
import java.util.List;

public class Test3 {

    /*გააერთიანე ორი დალაგებული ლისტი ერთ დალაგებულ ლისტში.
       მაგ: list1 = [1,2,4], list2 = [1,3,4] result=[1,1,2,3,4,4]*/
    public static List<Integer> mergeLists(List<Integer> list1, List<Integer> list2) {
        List<Integer> result = new ArrayList<>();
        int i = 0;
        int j = 0;


        while (i < list1.size() && j < list2.size()) {
            if (list1.get(i) <= list2.get(j)) {
                result.add(list1.get(i));
                i++;
            } else {
                result.add(list2.get(j));
                j++;
            }
        }

        // თუ list1-ში დარჩა რამე
        while (i < list1.size()) {
            result.add(list1.get(i));
            i++;
        }

        // თუ list2-ში დარჩა რამე
        while (j < list2.size()) {
            result.add(list2.get(j));
            j++;
        }

        return result;
    }
}
