package Strings;

public class Q3798_Largest_Even_Number {

    public String largestEven(String s) {

        int i = s.length() - 1;

        while (i >= 0 && s.charAt(i) != '2') {
            i--;
        }

        return s.substring(0, i + 1);
    }
}
