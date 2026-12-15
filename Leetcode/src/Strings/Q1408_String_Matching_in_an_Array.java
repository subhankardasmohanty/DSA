package Strings;

import java.util.*;

public class Q1408_String_Matching_in_an_Array {

    public List<String> stringMatching(String[] words) {

        List<String> result = new ArrayList<>();
        int n = words.length;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (i != j && words[j].contains(words[i])) {

                    result.add(words[i]);
                    break;
                }
            }
        }

        return result;
    }
}
