import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        System.out.print("Enter another number: ");
        int number2 = input.nextInt();




        System.out.println("Sum: " + (number+number2));
        System.out.println("Subtraction: " + (number-number2));
        System.out.println("Multiplication: " + (number*number2));
        System.out.println("Division: " + (number/number2));
        System.out.println("Remainder: " + (number%number2));
        System.out.println("Greater: " + (Math.max(number, number2)));

        Scanner input2 = new Scanner(System.in);

        System.out.print("Enter your favorite food: ");
       String food = input.nextLine();

       System.out.println("Enter your name: ");
       String name = input2.nextLine();

       System.out.println(name+"loves"+food);

       Scanner input3 = new Scanner(System.in);
       System.out.print("Enter a base ");
       int base = input3.nextInt();

       System.out.println("Enter an exponent");
       int exponent = input3.nextInt();

       System.out.println("Exponent: "+ Math.pow(base,exponent));









    }
}
