package exam.My_experience_1.task01;

public class ArrayRotation {
    public int [] reverse (int[]input){
        if(input == null || input.length == 0){
            throw new IllegalArgumentException("Не должно быть ноль");
        }
        int [] result = new int[input.length];
        for(int i = 0; i < input.length; i++){
            result[input.length - 1 - i] = input[i];
        }
        return result;
    }
}