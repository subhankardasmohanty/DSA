package Arrays;

public class Q3065_Minimum_Operations_to_Exceed_Threshold_Value_I {

    public int minOperations(int[] nums, int k) {

        int c = 0;

        for(int n : nums){

            if(n < k){
                c++;
            }
        }

        return c;
    }
}
