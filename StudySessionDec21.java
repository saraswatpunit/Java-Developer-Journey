public class StudySessionDec21 {

    public static void main(String[] args) {
        // 1. Primitive integer types
        byte smallNumber = 127;                // 8-bit: -128 to 127
        short mediumShort = 32000;             // 16-bit: -32,768 to 32,767
        int orderCount = 1_000_000;            // 32-bit: default integer type
        long userId = 9_223_372_036_854_775_807L; // 64-bit: use 'L' suffix

        // 2. Floating-point types (avoid float/double for money)
        float approximateRate = 18.5f;         // 32-bit: use 'f' suffix
        double latitude = 28.3670;             // 64-bit: default decimal type

        // 3. Character & boolean
        char grade = 'A';                      // 16-bit UTF-16 char
        boolean isActive = true;               // true / false

        // 4. Reference / wrapper types (nullable, useful in DTOs & JSON)
        Integer optionalPageSize = null;
        Long accountBalancePaise = 250_000L;   // Store currency in smallest unit
        String serviceName = "java-backend";

        // 5. Overflow gotcha
        byte overflowed = (byte) (smallNumber + 1);

        // 6. Floating-point precision gotcha
        double floatSum = 0.1 + 0.2;

        System.out.println("=== Java Data Types Demo ===");
        System.out.println("byte: " + smallNumber + " | overflow +1: " + overflowed);
        System.out.println("short: " + mediumShort);
        System.out.println("int: " + orderCount);
        System.out.println("long (userId): " + userId);
        System.out.println("float: " + approximateRate);
        System.out.println("double (lat): " + latitude);
        System.out.println("0.1 + 0.2 = " + floatSum);
        System.out.println("char: " + grade + " | boolean: " + isActive);
        System.out.println("Integer (nullable): " + optionalPageSize);
        System.out.println("Balance (paise): " + accountBalancePaise);
        System.out.println("Service: " + serviceName);
    }
}
