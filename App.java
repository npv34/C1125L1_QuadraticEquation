import src.QuadraticEquation;
import src.Student;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a:");
        double a = scanner.nextDouble();
        System.out.println("Enter b:");
        double b = scanner.nextDouble();
        System.out.println("Enter c:");
        double c = scanner.nextDouble();
        QuadraticEquation equation = new QuadraticEquation(a,b,c);
        System.out.println("Discriminant: " + equation.getDiscriminant());
        System.out.println("Root 1: " + equation.getRoot1());
        System.out.println("Root 2: " + equation.getRoot2());
    }
}
