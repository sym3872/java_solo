package EX1;

import java.util.Arrays;

public class EX {
    public static void main(String[] args) {
        int[] numbers = {35, 10, 50, 20, 40};

        System.out.println("배열 전체: " + Arrays.toString(numbers));
        System.out.println("배열 길이: " + numbers.length);

        System.out.println("\n인덱스와 값");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }

        int sum = 0;
        int max = numbers[0];
        int min = numbers[0];

        for (int number : numbers) {
            sum += number;

            if (number > max) {
                max = number;
            }
            if (number < min) {
                min = number;
            }
        }

        double average = (double) sum / numbers.length;

        System.out.println("\n합계: " + sum);
        System.out.println("평균: " + average);
        System.out.println("최댓값: " + max);
        System.out.println("최솟값: " + min);

        int[] sortedNumbers = Arrays.copyOf(numbers, numbers.length);
        Arrays.sort(sortedNumbers);
        System.out.println("정렬 결과: " + Arrays.toString(sortedNumbers));

        int target = 20;
        boolean found = false;
        for (int number : numbers) {
            if (number == target) {
                found = true;
                break;
            }
        }
        System.out.println(target + " 검색 결과: " + (found ? "있음" : "없음"));
    }
}
