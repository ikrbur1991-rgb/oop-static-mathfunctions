public class Main {
    public static void main(String[] args) {
        double radius = 5.0;
        System.out.println("Doira yuzi (r = " + radius + "): " + MathFunctions.circleArea(radius));

        double exponent = 2.0;
        System.out.println("e^" + exponent + " = " + MathFunctions.powerOfE(exponent));

        double a = 3.0, b = 4.0, c = 5.0;
        System.out.println("Uchburchak yuzi (a=" + a + ", b=" + b + ", c=" + c + "): " + MathFunctions.triangleArea(a, b, c));
    }
}