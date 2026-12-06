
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


    // เพิ่ม: ทดสอบผลลัพธ์รวมตามเงื่อนไข FizzBuzz
    @Test
    void result_normalNumberReturnsNumber() {
        assertEquals("1", FizzBuzz.result(1));
        assertEquals("2", FizzBuzz.result(2));
        assertEquals("4", FizzBuzz.result(4));
    }

    @Test
    void result_multiplesOfThreeReturnFizz() {
        assertEquals("Fizz", FizzBuzz.result(3));
        assertEquals("Fizz", FizzBuzz.result(6));
    }

    @Test
    void result_multiplesOfFiveReturnBuzz() {
        assertEquals("Buzz", FizzBuzz.result(5));
        assertEquals("Buzz", FizzBuzz.result(10));
    }

    @Test
    void result_multiplesOfThreeAndFiveReturnFizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzz.result(15));
        assertEquals("FizzBuzz", FizzBuzz.result(30));
    }

    @Test
    void result_boundaryNumbersReturnCorrectResult() {
        assertEquals("1", FizzBuzz.result(1));
        assertEquals("Buzz", FizzBuzz.result(100));
    }
}
