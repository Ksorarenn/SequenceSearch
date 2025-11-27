import java.util.Random;
public class Main {
    public static void main(String[] args) {
        int n = 1000;
        int[] numbers = new int[n];
        Random random = new Random();
        for (int i = 0; i < n; i++) {
            numbers[i] = random.nextInt(10000) + 1;
        }
        int maxAll = -1;
        int max7 = -1;
        int max2 = -1;
        int max14 = -1;
        int secondMaxAll = -1;
        for (int i = 0; i < n; i++) {
            int num = numbers[i];
            if (num > maxAll) {
                secondMaxAll = maxAll;
                maxAll = num;
            } else if (num > secondMaxAll) {
                secondMaxAll = num;
            }
            if (num % 14 == 0) {
                if (num > max14) {
                    max14 = num;
                }
            }
            else if (num % 7 == 0) {
                if (num > max7) {
                    max7 = num;
                }
            }
            else if (num % 2 == 0) {
                if (num > max2) {
                    max2 = num;
                }
            }
        }
        int result = -1;
        if (max14 != -1 && maxAll != -1) {
            if (max14 == maxAll) {
                if (secondMaxAll != -1) {
                    result = Math.max(result, max14 * secondMaxAll);
                }
            } else {
                result = Math.max(result, max14 * maxAll);
            }
        }
        if (max7 != -1 && max2 != -1) {
            result = Math.max(result, max7 * max2);
        }
        if (max14 != -1 && max7 != -1) {
            result = Math.max(result, max14 * max7);
        }
        if (max14 != -1 && max2 != -1) {
            result = Math.max(result, max14 * max2);
        }
        System.out.println(result != -1 ? result : -1);
    }
}
