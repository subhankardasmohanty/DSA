package Arrays;

public class Q3259_Maximum_Energy_Boost_From_Two_Drinks {

    public long maxEnergyBoost(int[] energyDrinkA, int[] energyDrinkB) {

        int n = energyDrinkA.length;

        long prevA2 = energyDrinkA[0];
        long prevB2 = energyDrinkB[0];

        long prevA1 = prevA2 + energyDrinkA[1];
        long prevB1 = prevB2 + energyDrinkB[1];

        for (int i = 2; i < n; i++) {
            long currA = Math.max(prevA1, prevB2) + energyDrinkA[i];
            long currB = Math.max(prevB1, prevA2) + energyDrinkB[i];

            prevA2 = prevA1;
            prevB2 = prevB1;
            prevA1 = currA;
            prevB1 = currB;
        }

        return Math.max(prevA1, prevB1);
    }
}
