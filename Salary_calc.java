class Salary_calc{
    public static void main(String arg[])
    {
        int Annual = 500000;
        int Days = 5;
        int Hour = 8;

        System.out.println("Annual Salaray : " + Annual);
        System.out.println("Monthly Salary : " + Annual / 12);
        int Month = Annual / 52;
        System.out.println("Weekly Salary : " + Month);
        int Daily = Month / Days;
        System.out.println("Daily Salary : " + Daily); 
        System.out.println("Hourly Salary : " + Daily / Hour);
    }
}