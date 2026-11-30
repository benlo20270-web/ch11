import java.util.Scanner;

public class FractionQuiz {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println(
            "Let the Fraction Quiz Begin. Answers should be in the lowest terms. Good luck!");


		
        Fraction f1 = new Fraction();
        Fraction f2 = new Fraction();
        
        int count = 0;
        int outof = 0;

        char operation = Fraction.oper();
        Fraction answer = Fraction.add(f1, f2);
        if (operation == '+') {
            answer = Fraction.add(f1, f2);
            System.out.println("add");
        }
        if (operation == '-') {
            answer = Fraction.subtract(f1, f2);
            System.out.println("sub");
        }
        if (operation == '*') {
            answer = Fraction.mult(f1, f2);
            System.out.println("mult");
        }
        if (operation == '/') {
            answer = Fraction.divide(f1, f2);
            System.out.println("div");
        }

        System.out.print(f1 + " " + operation + " " + f2 + " = ");

        Fraction response = new Fraction(in.nextLine());

        if (response.equals(answer)) {
            System.out.println("correct!");
            count++;
            outof++;
        } else if (response.equals("quit")) {
            System.out.println(" ");
        } else {
            System.out.println("Wrong, the answer was " + answer);
            outof++;
        }
    }






}
