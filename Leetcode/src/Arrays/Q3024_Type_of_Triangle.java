package Arrays;

public class Q3024_Type_of_Triangle {

    public String triangleType(int[] nums) {

        // if(nums[0] == nums[1] && nums[0] == nums[2]){
        //     return "equilateral";
        // }

        // Arrays.sort(nums);

        // if(nums[0] + nums[1] > nums[2]){

        //     if(nums[0] != nums[1] && nums[0] != nums[2] && nums[1] != nums[2]){

        //         return "scalene";
        //     }
        //     else{

        //         return "isosceles";
        //     }
        // }

        // return "none";

        int a = nums[0], b = nums[1], c = nums[2];

        if (a + b <= c || a + c <= b || b + c <= a) {

            return "none";
        }

        if (a == b && b == c) {

            return "equilateral";
        }

        if (a == b || b == c || a == c) {

            return "isosceles";
        }

        return "scalene";
    }
}
