package Greedy;

import java.util.*;
public class Q3545_Minimum_Deletions_for_At_Most_K_Distinct_Characters {

    public int minDeletion(String s, int k) {

        int[] arr = new int[26];

        for(int i = 0; i < s.length(); i++){

            arr[s.charAt(i) - 'a']++;
        }

        int c = 0;

        for(int n : arr){

            if(n > 0){
                c++;
            }
        }

        if(k >= c){
            return 0;
        }

        Arrays.sort(arr);

        int del = c - k;
        int ans = 0;

        for(int i = 0; i < arr.length; i++){

            if(arr[i] == 0){
                continue;
            }

            ans += arr[i];
            del--;

            if(del == 0){

                break;
            }
        }

        return ans;


    }
}
