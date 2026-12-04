package Strings;

public class Q3884_First_Matching_Character_From_Both_Ends {

    public int firstMatchingIndex(String s) {

        int n = s.length();

        for(int i = 0; i < s.length(); i++){

            if(s.charAt(i) == s.charAt(n - i - 1)){

                return i;
            }
        }

        return -1;
    }
}
