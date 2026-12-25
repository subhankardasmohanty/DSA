package Strings;

public class Q657_Robot_Return_to_Origin {

    public boolean judgeCircle(String moves) {

        int a = 0;
        int b = 0;

        for(char ch : moves.toCharArray()){

            if(ch == 'R'){
                a++;
            }
            if(ch == 'L'){
                a--;
            }
            if(ch == 'U'){
                b++;
            }
            if(ch == 'D'){
                b--;
            }

        }

        return a == 0 && b == 0;

    }
}
