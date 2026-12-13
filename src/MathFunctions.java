public class MathFunctions {
    public static double PI;
    public static double E;

    static {
        PI = 3.14159265359;
        E = 2.71828182846;
    }

    // Doira yuzini hisoblash: S = pi * r^2
    public static double circleArea(double radius) {
        return PI * radius * radius;
    }

    // e ni berilgan darajaga oshirish: e^a
    public static double powerOfE(double exponent) {
        return Math.pow(E, exponent);
    }

    // Uchburchak yuzini Geron formulasi orqali hisoblash
    public static double triangleArea(double a, double b, double c) {
        double semiPerimeter = (a + b + c) / 2.0;
        return Math.sqrt(semiPerimeter * (semiPerimeter - a) * (semiPerimeter - b) * (semiPerimeter - c));
    }
}