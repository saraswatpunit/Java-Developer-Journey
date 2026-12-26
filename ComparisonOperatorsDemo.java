public class ComparisonOperatorsDemo {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.println("Value of a: " + a + ", Value of b: " + b);
        System.out.println("------------------------------------");

        // 1. Equal to (==)
        System.out.println("a == b : " + (a == b)); // false

        // 2. Not equal to (!=)
        System.out.println("a != b : " + (a != b)); // true

        // 3. Greater than (>)
        System.out.println("a > b  : " + (a > b));  // false

        // 4. Less than (<)
        System.out.println("a < b  : " + (a < b));  // true

        // 5. Greater than or equal to (>=)
        System.out.println("a >= 10: " + (a >= 10)); // true

        // 6. Less than or equal to (<=)
        System.out.println("b <= 15: " + (b <= 15)); // false
    }
}

