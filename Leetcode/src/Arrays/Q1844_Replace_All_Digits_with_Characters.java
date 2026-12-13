package Arrays;

public class Q1844_Replace_All_Digits_with_Characters {

    public String replaceDigits(String s) {

        char[] arr = s.toCharArray();

        for(int i = 1; i < arr.length; i+=2){

            int a = arr[i] - '0';

            arr[i] = (char) (arr[i - 1] + a);

        }

        return new String(arr);
    }
}
