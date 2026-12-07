package Arrays;

import java.util.Arrays;

public class Q4134_K_Step_Array_Simulation {

    public int[] simulateArray(int[] nums, int k) {

        for(int a = 0; a < k; a++){

            int[] arr = Arrays.copyOf(nums, nums.length);

            for(int i = 0; i < nums.length; i++){

                if(i > 0 && nums[i] > nums[i - 1]){

                    arr[i]++;
                }

                if(i < arr.length - 1 && nums[i] <= nums[i + 1]){

                    arr[i]--;
                }
            }

            nums = arr;
        }

        return nums;
    }
}
