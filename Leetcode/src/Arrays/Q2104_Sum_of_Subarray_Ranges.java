package Arrays;

public class Q2104_Sum_of_Subarray_Ranges {

    public long subArrayRanges(int[] nums) {

        long sum = 0;

        for(int i = 0; i < nums.length; i++){

            int min = nums[i];
            int max = nums[i];

            int a = i + 1;

            while(a < nums.length){

                if(nums[a] < min){
                    min = nums[a];
                }

                if(nums[a] > max){
                    max = nums[a];
                }

                sum += max - min;
                a++;
            }
        }

        return sum;
    }
}
