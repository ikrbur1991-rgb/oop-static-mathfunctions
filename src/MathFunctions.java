public class MathFunctions {

    // 1. Ikki int sonni qo'shish
    public int add(int a, int b) {
        return a + b;
    }

    // 2. Ikki int sonni ayirish
    public int sub(int a, int b) {
        return a - b;
    }

    // 3. Ikki int sonni ko'paytirish
    public int multiply(int a, int b) {
        return a * b;
    }

    // 4. Ikki int sonni bo'lish
    public int div(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Nolga bo'lish mumkin emas!");
        }
        return a / b;
    }

    // 5. Bitta int sonning absolyut qiymati
    public int abs(int a) {
        return a < 0 ? -a : a;
    }

    // 6. Bitta int sonning kvadrat qiymati (a^2)
    public int pow(int a) {
        return a * a;
    }
}