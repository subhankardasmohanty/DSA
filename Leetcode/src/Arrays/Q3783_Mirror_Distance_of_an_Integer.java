package Arrays;

public class Q3783_Mirror_Distance_of_an_Integer {

    public int mirrorDistance(int n) {

        int num = n;
        int rev = 0;

        while(num > 0){

            rev = rev * 10 + num % 10;
            num /= 10;
        }

        return Math.abs(n - rev);
    }
}
