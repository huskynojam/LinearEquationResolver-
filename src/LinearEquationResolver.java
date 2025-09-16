import java.util.Scanner;

public class LinearEquationResolver {
    public static void main(String[] args) throws Exception {
        System.out.println("Linear Equation Resolver");
        System.out.println("Given a aquation as 'ax + b = c'");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a: ");
        double a = scanner.nextDouble();

        System.out.println("Enter b: ");
        double b = scanner.nextDouble();


        System.out.println("Enter c: ");
        double c = scanner.nextDouble();

        if (a!=0) {
            double x = (c-b)/a;
            System.out.println("x = " + x);
        } else {
            if (b == c) {
                System.out.println("The solution is all x");
            } else {
                System.out.println("No solution");
            }
        }
    }
}
