public class LogicalOperatorsDemo {
    public static void main(String[] args) {
        int age = 22;
        boolean hasVoterId = true;
        boolean isWeekend = false;

        // 1. Logical AND (&&) -> Dono conditions true honi chahiye
        boolean canVote = (age >= 18) && hasVoterId;
        System.out.println("Can Vote (age >= 18 && hasVoterId): " + canVote); // true

        // 2. Logical OR (||) -> Koi bhi ek condition true honi chahiye
        boolean isHoliday = isWeekend || (age < 5);
        System.out.println("Is Holiday (isWeekend || age < 5): " + isHoliday); // false

        // 3. Logical NOT (!) -> Result ko ulta (invert) kar deta hai
        System.out.println("Not a Weekend (!isWeekend): " + (!isWeekend)); // true

        // Short-circuit example
        int x = 5;
        // Kyunki (x > 10) false hai, Java second condition (++x > 5) check hi nahi karega
        boolean check = (x > 10) && (++x > 5);
        System.out.println("Short-circuit result: " + check + ", Value of x: " + x); // false, x = 5
    }
}

