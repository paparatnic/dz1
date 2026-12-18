public class Main {
    public static void main(String[] args) {
        Task1.hello();

        Task2.roots(1, -5, 6);
        Task2.roots(1, 2, 1);
        Task2.roots(2, 1, 5);

        for (int i = 1; i <= 500; i++) {
            if (Task3.check(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    // 1
    public static class Task1 {
        public static void hello() {
            System.out.println("бурмалда");
        }
    }

    // 2
    public static class Task2 {
        public static void roots(double a, double b, double c) {
            if (a == 0) {
                System.out.println("a = 0, уравнение не квадратное");
                return;
            }

            double d = b * b - 4 * a * c;

            if (d < 0) {
                System.out.println("Корней нет");
            } else if (d == 0) {
                double x = -b / (2 * a);
                System.out.println("x = " + x);
            } else {
                double x1 = (-b + Math.sqrt(d)) / (2 * a);
                double x2 = (-b - Math.sqrt(d)) / (2 * a);
                System.out.println("x1 = " + x1 + ", x2 = " + x2);
            }
        }
    }

    // 3
    public static class Task3 {
        public static boolean check(int n) {
            return isPal(n) && sum(n) > 10;
        }

        private static int sum(int n) {
            int s = 0;
            while (n > 0) {
                s += n % 10;
                n /= 10;
            }
            return s;
        }

        private static boolean isPal(int n) {
            int tmp = n;
            int rev = 0;
            while (tmp > 0) {
                rev = rev * 10 + tmp % 10;
                tmp /= 10;
            }
            return rev == n;
        }
    }
}