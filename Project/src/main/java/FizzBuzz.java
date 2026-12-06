
public class FizzBuzz {

    // ข้อ 1 (Fizz)
    public static String fizz(int n) {
        if (n % 3 == 0) {
            return "Fizz";
        }
        return String.valueOf(n);
    }


    // ข้อ 2 (Buzz)
    public static String buzz(int n) {
        if (n % 5 == 0) {
            return "Buzz";
        }
        return String.valueOf(n);
    }


    // ข้อ 3 (FizzBuzz)
    public static String fizzBuzz(int n) {
        if (n % 15 == 0) {
            return "FizzBuzz";
        }
        return String.valueOf(n);
    }


    // เพิ่ม: เมธอดสำหรับรวมเงื่อนไข FizzBuzz
    public static String result(int n) {
        if (n % 15 == 0) {
            return "FizzBuzz";
        } else if (n % 3 == 0) {
            return "Fizz";
        } else if (n % 5 == 0) {
            return "Buzz";
        }
        return String.valueOf(n);
    }


    // เพิ่ม: แสดงผลตัวเลขตั้งแต่ 1-100
    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            System.out.println(result(i));
        }
    }
}
