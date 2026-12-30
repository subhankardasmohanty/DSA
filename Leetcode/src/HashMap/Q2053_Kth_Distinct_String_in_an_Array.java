package HashMap;

import java.util.*;
public class Q2053_Kth_Distinct_String_in_an_Array {

    public String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> map = new HashMap<>();

        for (String s : arr) {

            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        for (String s : arr) {

            if (map.get(s) == 1) {

                k--;

                if (k == 0) {
                    return s;
                }
            }
        }

        return "";
    }
}
