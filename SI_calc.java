class SI_calc{
    public static void main(String arg[])
    {
        int amount = 100000;
        int interest = 5;
        int years = 4;
        System.out.println("Amount : " + amount);
        System.out.println("Percentage : " + interest + "%");
        System.out.println("Years : " + years);
        System.out.println("Total Interest = " + amount * interest * years / 100);
    }
}