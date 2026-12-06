import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzTest {

    // ข้อ 1 (Fizz)
    @Test
    void fizz_multiplesOfThreeReturnFizz() {
        assertEquals("Fizz", FizzBuzz.fizz(3));
        assertEquals("Fizz", FizzBuzz.fizz(6));
        assertEquals("Fizz", FizzBuzz.fizz(9));
        assertEquals("Fizz", FizzBuzz.fizz(99));
    }

    @Test
    void fizz_nonMultipleReturnsNumber() {
        assertEquals("1", FizzBuzz.fizz(1));
        assertEquals("4", FizzBuzz.fizz(4));
    }
}