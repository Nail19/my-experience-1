package excam.My_experience_1.task02;

import exam.My_experience_1.task02.MaxNumber;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MaxNumberTest {

    @Test
    void testMaxNumber() {
        int result = MaxNumber.max(4,7,1);
        assertEquals(7,result);
    }
}
