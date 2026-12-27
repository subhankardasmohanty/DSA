package Math;

public class Q4153_Maximum_Reachable_Level {

    public int maxLevel(int x, int fastRate, int slowRate, int t) {

        while(x < 100){

            int a = 0;

            if(x < 70){
                a = fastRate;
            }
            else{
                a = slowRate;
            }

            if(a > t){
                break;
            }
            else{

                t -= a;
                x++;
            }
        }

        return x;

    }
}
