package LOOP.java.bASIC;
public class Variable {
    public static void main(String[] args) {
        int a = 5; // here we declare a variable 'a' and assign it the value 5
        int b = 10;// basically int is data type of variable 'a' and 'b'
        int sum = a + b;
        System.out.println(sum);// here sum is a number, so it is not required to use double quotes
        // if we want to print a string, we need to use double quotes
        System.out.println("The sum of a and b is: " + sum);// + this is used to concatenate the string with the variable sum
        // as we use %d for print integer in c
        System.out.printf("The sum of a and b is: %d%n", sum); // %d is used to format the integer value
        // %n is used to print a new line
        System.out.println(a+b); // this will print the sum of a and b directly
    }
}