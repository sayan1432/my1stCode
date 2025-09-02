package LOOP.java.bASIC;
public class Literal {
    // In Java, literals are fixed values that are represented directly in the code.
    // They can be of various data types such as integers, floating-point numbers, characters, and strings.

    public static void main(String[] args) {
        int integerLiteral = 42; // Integer literal
        float floatLiteral = 3.14f; // Floating-point literal, 'f' indicates it's a float
        double doubleLiteral = 2.71828; // Double literal
        char c = 'A'; // Character literal
        boolean booleanLiteral = true; // Boolean literal
        String stringLiteral = "Hello, Java!"; // String literal
        System.out.println("Integer Literal: " + integerLiteral);
        System.out.println("Float Literal: " + floatLiteral);
        System.out.println("Double Literal: " + doubleLiteral);
        c++;
        int num = 0b1010; // Binary literal, equivalent to decimal 10
        System.out.println(num);// this is treted as binary to decimal
        int hexNum = 0x1A; // Hexadecimal literal, equivalent to decimal 26
        System.out.println(hexNum);// this is treted as hexadecimal to decimal
        System.out.println(c);// Incrementing character literal, it behaves like a number
        System.out.println("Boolean Literal: " + booleanLiteral);
        System.out.println("String Literal: " + stringLiteral);

    }
}
