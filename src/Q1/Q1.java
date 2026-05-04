package Q1;

public class Q1 {
    public static void main(String[] args) {

        double A = 2, B = 16, C = 3, X = 5, Y = 2, r = 4;

        // a. sqrt(B^2 + 4AC)
        double a = Math.sqrt(B * B + 4 * A * C);

        // b. sqrt(X + 4Y^3)
        double b = Math.sqrt(X + 4 * Math.pow(Y, 3));

        // c. cube root of X * Y
        double c = Math.cbrt(X * Y);

        // d. area of circle
        double area = Math.PI * r * r;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println("area = " + area);
    }
}
