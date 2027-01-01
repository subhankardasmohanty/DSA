package Arrays;

public class Q3468_Find_the_Number_of_Copy_Arrays {

    public int countArrays(int[] original, int[][] bounds) {

        int min = bounds[0][0] - original[0];
        int max = bounds[0][1] - original[0];

        for(int i = 1; i < original.length; i++){

            int a = bounds[i][0] - original[i];
            int b = bounds[i][1] - original[i];

            min  = Math.max(min, a);
            max = Math.min(max, b);
        }

        return Math.max(0, max - min + 1);

    }
}
