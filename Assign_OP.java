class Assign_OP{
    public static void main(String[] arg)
    {
        int a = 5;
        a += a;

        int b = 50;
        b -= a;

        int c = 2;
        c *= b;

        int d = 5;
        d /= c;

        int f = 5;
        f %= c;
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(f);
    }
}