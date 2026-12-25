public class AssignmentOperatorsDemo {
    public static void main(String[] args) {
        // 1. Simple assignment
        int x = 10;
        System.out.println("Initial x = " + x);

        // 2. Arithmetic compound assignment operators
        x += 5;  // x = x + 5  -> 15
        System.out.println("After += 5: " + x);

        x -= 3;  // x = x - 3  -> 12
        System.out.println("After -= 3: " + x);

        x *= 2;  // x = x * 2  -> 24
        System.out.println("After *= 2: " + x);

        x /= 4;  // x = x / 4  -> 6
        System.out.println("After /= 4: " + x);

        x %= 4;  // x = x % 4  -> 2
        System.out.println("After %= 4: " + x);

        // 3. Bitwise & shift compound assignment operators
        int flags = 0b1010; // 10
        flags &= 0b1100; // 8
        System.out.println("After &= 12: " + flags);

        flags |= 0b0011; // 11
        System.out.println("After |= 3: " + flags);

        flags ^= 0b0101; // 14
        System.out.println("After ^= 5: " + flags);

        flags <<= 1; // 28
        System.out.println("After <<= 1: " + flags);

        flags >>= 2; // 7
        System.out.println("After >>= 2: " + flags);

        flags >>>= 1; // 3 (unsigned right shift)
        System.out.println("After >>>= 1: " + flags);

        // 4. Implicit narrowing cast note
        byte b = 10;
        b += 5; // Valid: compound assignment handles implicit cast to byte
        System.out.println("byte b after += 5: " + b);
    }
}

