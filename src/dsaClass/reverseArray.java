package dsaClass;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class reverseArray {
    public static void reverse(int[] arr) {

        int first = 0;
        int last = arr.length - 1;

        while (first < last) {
            int temp = arr[first];
            arr[first] = arr[last];
            arr[last] = temp;
            first++;
            last--;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            System.out.print("--> ");
        }
    }

    public Integer reverseStr(char[] str, char[] vowels) {

        for (int i = 0; i < str.length; i++) {

            if (Arrays.asList(vowels).contains(str[i])) {

                return i;
            } else {
                return null;
            }

        }
        return null;

    }

    public static void reverseVowel(String str) {
        char[] vowels = { 'a', 'e', 'i', 'o', 'u',
                'A', 'E', 'I', 'O', 'U' };

        char[] arr = str.toCharArray();
        List<Integer> newArr = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            if (new String(vowels).indexOf(arr[i]) != -1) {
                newArr.add(i);
            } else {

            }
        }

        for (int i = 0; i < newArr.size() / 2; i++) {

            char temp = arr[newArr.get(i)];
            arr[newArr.get(i)] = arr[newArr.get(newArr.size() - i - 1)];
            arr[newArr.get(newArr.size() - i - 1)] = temp;

        }
        System.out.println(arr);
    }

    public static void main(String args[]) {
        int[] arr = { 2, 3, 5, 7, 9, 12, 14 };
        // reverse(arr);

        String str = "aeroplane";
        System.out.println(str);
        reverseVowel(str);
    }
}
