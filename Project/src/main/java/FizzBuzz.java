public class FizzBuzz {

    // ข้อ 1 (Fizz)
    public static String fizz(int n) {
        if (n % 3 == 0) {
            return "Fizz";
        }
        return String.valueOf(n);
    }

    
    // Buzz
    public static String buzz(int n) {
        return String.valueOf(n);
    }
}