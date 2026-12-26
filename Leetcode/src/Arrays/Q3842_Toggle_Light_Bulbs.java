package Arrays;

import java.util.*;

public class Q3842_Toggle_Light_Bulbs {

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        int[] arr = new int[101];

        for (int x : bulbs) {
            arr[x]++;
        }

        List<Integer> result = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {

            if (arr[i] % 2 != 0) {
                result.add(i);
            }
        }

        return result;
    }
}
