package Arrays;

public class Q4148_Total_Character_Score {

    public int calculateScore(String word, String chars, int[] limits) {

        int ans = 0;

        int[] freq = new int[26];

        for(int i = 0; i < word.length(); i++){

            freq[word.charAt(i) - 'a']++;
        }

        for(int i = 0; i < chars.length(); i++){

            int a = chars.charAt(i) - 'a';

            ans += Math.min(freq[a], limits[i]);

        }

        return ans;
    }
}
