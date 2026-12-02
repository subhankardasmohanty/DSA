package Arrays;

public class Q1413_Minimum_Value_to_Get_Positive_Step_by_Step_Sum {

    public int minStartValue(int[] nums) {

        int sum = 0;
        int min = 0;

        for (int num : nums) {

            sum += num;

            min = Math.min(min, sum);
        }

        return 1 - min;
    }
}
