package Arrays;

public class Q3732_Maximum_Product_of_Three_Elements_After_One_Replacement {

    public long maxProduct(int[] nums) {

        long max1 = 0;
        long max2 = 0;

        for(int n : nums){

            long curr = Math.abs((long) n);

            if(curr > max1){

                max2 = max1;
                max1 = curr;
            }
            else if(curr > max2){

                max2 = curr;
            }

        }

        return max1*max2*100000;

    }
}
