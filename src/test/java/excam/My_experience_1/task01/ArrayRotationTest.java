package excam.My_experience_1.task01;

import exam.My_experience_1.task01.ArrayRotation;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class ArrayRotationTest {
    @Test
    void reverse_basic(){
        ArrayRotation arrayRotation = new ArrayRotation();
        int[] result = arrayRotation.reverse(new int[]{1, 2, 3, 4, 5});
        assertArrayEquals(new int[]{5, 4, 3, 2, 1}, result);
    }

}