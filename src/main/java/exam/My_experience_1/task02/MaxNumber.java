package exam.My_experience_1.task02;

import java.util.Scanner;

public class MaxNumber {
    public static int max(int num1, int num2, int num3) {
        int max = num1;

        if (num2 > max){
            max = num2;
        }
        if (num3 > max){
            max = num3;
        }
        return max;
    }
}
