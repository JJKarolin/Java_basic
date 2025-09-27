class fahren_celsius{
    public static void main(String[] arg)
    {
        double F = 98.6;

        double C = (F - 32) * 5 / 9;

        System.out.println("Celsius : " + C);

        F = (C * 9 / 5) + 32;

        System.out.println("Fahrenheit : " + F);
    }
}