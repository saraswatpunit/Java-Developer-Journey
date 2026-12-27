public class UnaryOperatorsDemo {
  public static void main(String[] args) {
    int a = 10;
    boolean flag = false;

    //Unary plus and minus
    int positive = +a;
    int negative = -a;
    System.out.println("Original a: " + a);
    System.out.println("Unary plus (+a): " + positive);
    System.out.println("Unary minus (-a): " + negative);

    // Post-increment and pre-increment
    System.out.println("Post-increment (a++): " + (a++)); // prints 10, then a becomes 11
    System.out.println("After post-increment, a: " + a);
    System.out.println("Pre-increment (++a): " + (++a)); // a becomes 12, then prints 12

    //Post-decrement and pre-decrement
    System.out.println("Post-decrement (a--): " + (a--)); // prints 12, then a becomes 11
    System.out.println("After post-decrement, a: " +a);
    System.out.println("Pre-decrement (--a): " + (--a)); // a becomes 10, then prints 10

    //Logical NOT operator
    System.out.println("flag: " + flag);
    System.out.println("!flag: " + !flag);

    //Bitwise complement operator (~n = -(n + 1))
    int b = 5;
    System.out.println("b: " + b);
    System.out.println("~b: " + (~b));
  }
}