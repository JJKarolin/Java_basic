class swap_two{
    public static void main(String arg[])
    {
        int a = 5;
        int b = 10;
        System.out.println("Befor Swapping : " + "A - " + a + ";B - " + b);
        a = a + b;
        b = a - b;
        a = a - b;
        
        System.out.println("After Swapping : " + "A - " + a + ";B - " + b); 
    }
}