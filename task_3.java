import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)  // Аннотация для параметризованных тестов
public class CheckIsAdultTest {

    private final int age;
    private final boolean result;

    public CheckIsAdultTest(int age, boolean result) {
        this.age = age;
        this.result = result;  // Инициализация полей
    }

    @Parameterized.Parameters  // Аннотация для параметров
    public static Object[][] getTextData() {
        return new Object[][] {
            {19, true},
            {18, true},
            {17, false},
            {21, true},
              
        };
    }

    @Test
    public void checkIsAdultWhenAgeThenResult() {
        Program program = new Program();
        boolean isAdult = program.checkIsAdult(age);
        assertEquals("Ожидалось " + result + " при возрасте " + age, result, isAdult);
    }
}
