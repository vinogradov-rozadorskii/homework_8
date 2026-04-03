import java.util.Arrays;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        System.out.println("Задача 1");
        int[] inputArray1 = {12_195, 15_000, 16_790, 4_987, 7_567};
        int sum = 0;
        int max = inputArray1[0];
        int min = inputArray1[0];
        for (int value : inputArray1) {
            sum = sum + value;
            if (value > max) {
                max = value;
            }
            if (value < min) {
                min = value;
            }
        }
        float average = (float) sum / inputArray1.length;
        float[] outputArray1 = {sum, max, min, average};
        for (int i = 0; i < inputArray1.length; i++) {
            System.out.print(inputArray1[i] + " ");
        }
        System.out.println();

        for (int i = 0; i < outputArray1.length; i++) {
            System.out.print(outputArray1[i] + " ");
        }
        System.out.println();
        System.out.println("________");

        System.out.println("Задача 2");
        int [] inputArray2 = {12_195, 15_000, 16_790, 4_987, 7_567};
        float [] outputArray2 = new float[inputArray2.length];
        for (int i = 0; i < inputArray2.length; i++) {
            outputArray2 [i] = (float) inputArray2 [i] * 13 /100;
        }
        for (int i = 0; i < inputArray2.length; i++) {
            System.out.print(inputArray2[i] + " ");
        }
        System.out.println();

        for (int i = 0; i < outputArray2.length; i++) {
            System.out.print(outputArray2[i] + " ");
        }
        System.out.println();
        System.out.println("________");

        System.out.println("Задача 3");
        int[] inputArray3 = {12_195, 15_000, 16_790, 4_987, 7_567};
        boolean[] outputArray3 = new boolean[inputArray3.length];

        for (int i = 0; i < inputArray3.length; i++) {
            if (inputArray3 [i] > 5_000) {
                outputArray3 [i] = true;
            } else {
                outputArray3 [i] = false;
            }
        }
        System.out.println(Arrays.toString(outputArray3));
        System.out.println("________");

        System.out.println("Задача 4");
        int[] inputArray4 = {2_300, 5_600, 1_700, -3_500, 12_500};
        boolean outputArray4 = true;
        int badValue = 0;
        for (int balance : inputArray4) {
            if (balance < 0) {
                outputArray4 = false;
                badValue = balance;
                break;
            }
        }
        System.out.println(Arrays.toString(inputArray4));
        System.out.println(outputArray4);
        if (!outputArray4) {
            System.out.println("Проблемное значение: " + badValue);
        }
        System.out.println("________");

        System.out.println("Задача 5");
        int[] inputArray5 = {10_000, -5_000, 7_500, 0, -2_000};
        int[] outputArray5 = new int[1];
        int count = 0;
        for (int i = 0; i < inputArray5.length; i++) {
            if (inputArray5 [i] > 0) {
                count = count + 1;
            }
        }
        outputArray5 [0] = count;
        System.out.println(Arrays.toString(outputArray5));

    }

}