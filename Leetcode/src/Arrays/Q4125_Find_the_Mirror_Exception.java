package Arrays;

public class Q4125_Find_the_Mirror_Exception {

    public int findMirrorException(int[] nums) {

        boolean[] arr = new boolean[101];

        for(int n : nums){

            arr[n] = true;
        }

        for(int n : nums){

            int rev = reverse(n);

            if(arr[rev] == false){
                return n;
            }
        }

        return -1;
    }

    public int reverse(int n) {
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + (n % 10);
            n /= 10;
        }
        return rev;
    }
}
