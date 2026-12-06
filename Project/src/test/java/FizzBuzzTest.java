import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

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
    @Test
    void buzz_multiplesOfFiveReturnBuzz() {
        assertEquals("Buzz", FizzBuzz.buzz(5));
        assertEquals("Buzz", FizzBuzz.buzz(10));
        assertEquals("Buzz", FizzBuzz.buzz(20));
        assertEquals("Buzz", FizzBuzz.buzz(100));
    }

    @Test
    void buzz_nonMultipleReturnsNumber() {
        assertEquals("1", FizzBuzz.buzz(1));
        assertEquals("7", FizzBuzz.buzz(7));
    }
}