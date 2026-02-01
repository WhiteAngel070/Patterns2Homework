import java.util.Arrays;

public class task4 {
    public void printPositiveNumbers(int[] numbers) {
        Arrays.sort(numbers);

        for (int number : numbers) {
            if (number > 0) {
                System.out.println(number);
            }
        }
    }
}
