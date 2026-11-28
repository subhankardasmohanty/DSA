package submit;

import java.util.*;


public class Main {

    public static int gcd(int a, int b) {

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static int lcm(int a, int b) {

        int aa = a / gcd(a, b);
        return aa * b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        while (n > 0) {

            int l = sc.nextInt();
            int a = sc.nextInt();
            int b = sc.nextInt();

            int g1 = gcd(l, a);
            int g2 = gcd(l, b);

            int com = lcm(g1, g2);

            int ans = l / com;

            System.out.println(ans);

            n--;
        }
    }
}