import java.util.Scanner;

public class AreaCalculator {
    double area;
    // TODO: Define calculateArea(float radius) -> returns area of circle
    // Use Math.PI or 3.14159f for pi
    public double calculateArea(float radius){
        area = Math.PI*radius*radius;
        return area;
    }

    // TODO: Define calculateArea(float length, float breadth) -> returns area of rectangle
    public double calculateArea(float length, float breadth){
        area = length*breadth;
        return area;
    }
    // TODO: Define calculateArea(double base, double height) -> returns area of triangle
    public double calculateArea(double base, double height){
        area = 0.5*base*height;
        return area;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // TODO: Read input for Circle (radius)
        // TODO: Read input for Rectangle (length, breadth)
        // TODO: Read input for Triangle (base, height)
        float radius = sc.nextFloat();
        float length = sc.nextFloat();
        float breadth = sc.nextFloat();
        double base = sc.nextDouble();
        double height =sc.nextDouble();
        AreaCalculator calc = new AreaCalculator();
        // TODO: Call methods and print results formatted to 2 decimal places
        // Hint: Use System.out.printf("%.2f\n", area);
        System.out.printf("%.2f\n", calc.calculateArea(radius));
        System.out.printf("%.2f\n", calc.calculateArea(length, breadth));
        System.out.printf("%.2f\n", calc.calculateArea(base, height));
    }
}
