public class Main {
    public static void main(String[] args) {
        MathFunctions mf = new MathFunctions();

        System.out.println("add (10 + 5): " + mf.add(10, 5));
        System.out.println("sub (10 - 4): " + mf.sub(10, 4));
        System.out.println("multiply (6 * 7): " + mf.multiply(6, 7));
        System.out.println("div (20 / 4): " + mf.div(20, 4));
        System.out.println("abs (-12): " + mf.abs(-12));
        System.out.println("pow (5^2): " + mf.pow(5));
    }
}