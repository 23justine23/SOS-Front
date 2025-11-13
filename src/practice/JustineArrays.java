package practice;

import java.util.Arrays;

public class JustineArrays {
    public static void main(String[] args) {
        int[] numbers = {2,3,5,1,4};
        System.out.println(numbers.length);
        Arrays.sort(numbers);

        System.out.println(Arrays.toString(numbers));

        int[][] numbers2 = { {1,2,3},{4,5,6}};
        numbers2[0][0]=1;
        System.out.println(Arrays.deepToString(numbers2));

    }
}
