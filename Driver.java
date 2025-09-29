public class Driver {
    public static void main(String[] args) {
        Polynomial p = new Polynomial();
        System.out.println(p.evaluate(3));

        double[] c1 = {5, 6};
        int[] e1 = {3, 0};
        Polynomial p1 = new Polynomial(c1, e1);

        double[] c2 = {-9, -2};
        int[] e2 = {4, 1};
        Polynomial p2 = new Polynomial(c2, e2);

        Polynomial s = p1.add(p2);
        System.out.println("s(0.1) = " + s.evaluate(0.1));
        if (s.hasRoot(1))
            System.out.println("1 is a root of s");
        else
            System.out.println("1 is not a root of s");

        Polynomial m = p1.multiply(p2);
        System.out.println("m(2) = " + m.evaluate(2.0));

        try {
            String fname = "poly_out.txt";
            m.saveToFile(fname);
            Polynomial m2 = new Polynomial(new java.io.File(fname));
            System.out.println("m2(2) = " + m2.evaluate(2.0));
        } catch (java.io.IOException ex) {
            System.out.println("I/O error: " + ex.getMessage());
        }
    }
}
