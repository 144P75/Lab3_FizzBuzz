import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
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
    
    // ข้อ 2 (Buzz)
    @ParameterizedTest
    @ValueSource(ints = {5, 10, 20, 25, 100})
    void buzz_multiplesOfFiveReturnBuzz(int n) {
        assertEquals("Buzz", FizzBuzz.buzz(n));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 7, 11, 98})
    void buzz_nonMultipleReturnsNumber(int n) {
        assertEquals(String.valueOf(n), FizzBuzz.buzz(n));
    }

    // ข้อ 3 (FizzBuzz)
    @ParameterizedTest
    @ValueSource(ints = {15, 30, 45, 90})
    void fizzBuzz_multiplesOfThreeAndFiveReturnFizzBuzz(int n) {
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzz(n));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 3, 5, 9, 10, 98})
    void fizzBuzz_nonMultipleOfBothReturnsNumber(int n) {
        assertEquals(String.valueOf(n), FizzBuzz.fizzBuzz(n));
    }
}
