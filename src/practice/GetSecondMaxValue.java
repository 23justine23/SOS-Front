package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GetSecondMaxValue {

    public static void main(String[] args) {

        int[] testNumbers1 = {3,-2};
        System.out.println("Test 1: " + Arrays.toString(testNumbers1));
        System.out.println("Second Max: " + getSecondMaxValue(testNumbers1));

        int[] testNumbers2 = {5,5,4,2};
        System.out.println("\nTest 2: " + Arrays.toString(testNumbers2));
        System.out.println("Second Max: " + getSecondMaxValue(testNumbers2));

        int[] testNumbers3 = {4,4,4};
        System.out.println("\nTest 3: " + Arrays.toString(testNumbers3));
        System.out.println("Second Max: " + getSecondMaxValue(testNumbers3));

        int[] testNumbers4 = {};
        System.out.println("\nTest 4: " + Arrays.toString(testNumbers4));
        System.out.println("Second Max: " + getSecondMaxValue(testNumbers4));
    }

    private static int getSecondMaxValue(int[] numbers){
        if(numbers.length <= 1)
            return -1;
        else{
            List<Integer> numberList = sortNumbers(numbers);
            if (numberList.size() > 1)
                return numberList.get(numberList.size() - 2);
            else
                return -1;
        }
    }

    private static List<Integer> sortNumbers(int[] numbers){

        List<Integer> numberList = new ArrayList<>();

        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers.length - i - 1; j++) {

                if (numbers[j] > numbers[j+1]){
                    int temp = numbers[j];
                    numbers[j] = numbers[j+1];
                    numbers[j+1] = temp;
                }
            }
        }

        numberList.add(numbers[0]);
        for (int i = 1; i < numbers.length; i++) {
            if(numbers[i-1] != numbers[i])
                numberList.add(numbers[i]);
        }

        return numberList;
    }
}
