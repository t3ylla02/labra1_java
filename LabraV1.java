public class LabraV1 {


    static boolean isEven(int n) {
        return n % 2 == 0;
    }


    static String sign(int n) {
        if (n > 0) return "positiivinen";
        if (n < 0) return "negatiivinen";
        return "nolla";
    }


    static String describe(int n) {
        if (n == 0) return "nolla";
        String merkki = sign(n);
        String parillisuus = isEven(n) ? "parillinen" : "pariton";
        return merkki + " " + parillisuus;
    }


    static String order2(int a, int b) {
        return Math.min(a, b) + "," + Math.max(a, b);
    }


    static String order3(int a, int b, int c) {
        int min = Math.min(a, Math.min(b, c));
        int max = Math.max(a, Math.max(b, c));
        int mid = (a + b + c) - min - max;
        return min + "," + mid + "," + max;
    }


    static String line(int n, int i) {
        return n + " x " + i + " = " + (n * i) + "\n";
    }


    static String table10(int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 10; i++) {
            sb.append(line(n, i));
        }
        return sb.toString();
    }


    static boolean check(String s) {
        return "java123".equals(s);
    }


    static String login(String[] tries) {
        int m = Math.min(3, tries.length);
        for (int i = 0; i < m; i++) {
            if ("java123".equals(tries[i])) {
                return "Tervetuloa!";
            }
        }
        return "Liian monta...";
    }


    static double average(int[] a) {
        if (a.length == 0) return 0.0;
        int sum = 0;
        for (int v : a) sum += v;
        return (double) sum / a.length;
    }

    static int max(int[] a) {
        if (a.length == 0) return Integer.MIN_VALUE;
        int m = a[0];
        for (int v : a) {
            if (v > m) m = v;
        }
        return m;
    }

    public static void main(String[] args) {
        System.out.println(isEven(8));
        System.out.println(sign(-2));
        System.out.println(describe(0));
        System.out.println(order2(5, 2));
        System.out.println(order3(5, 2, 9));
        System.out.println(line(5, 1));
        System.out.println(table10(2));
        System.out.println(check("java123"));
        System.out.println(login(new String[]{"no", "java123", "x"}));
        System.out.println(average(new int[]{5,10,15}));
        System.out.println(max(new int[]{-1,20,3,7}));
    }
}
