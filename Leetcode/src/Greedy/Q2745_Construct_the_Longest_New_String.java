package Greedy;

public class Q2745_Construct_the_Longest_New_String {

    public int longestString(int x, int y, int z) {

        int totalPieces;

        if (x == y) {
            totalPieces = 2 * x + z;
        } else {
            totalPieces = 2 * Math.min(x, y) + 1 + z;
        }

        return totalPieces * 2;
    }
}
