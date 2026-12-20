package javaDSApw;

import java.util.Arrays;

public class missingNumbers {

    public static void missingElement(int[] arr) {

        if (arr.length < 1) {

            System.out.println("Missing Array");
        }

        int size = arr.length + 1;

        int sum = (size * (size + 1)) / 2;

        int sumTwo = Arrays.stream(arr).sum();

        System.out.println(sum - sumTwo + "  sum value " + sum + "  " + sumTwo);
        ;
    }

    public static void main(String[] args) {

        int[] arr = { 5, 1, 3, 2 };
        missingElement(arr);
    }

}
