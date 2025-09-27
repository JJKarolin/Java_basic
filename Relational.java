class Relational{
    public static void main(String[] arg)
    {
        int a = 10;
        int b = 5;
        System.out.println("A : " + a);
        System.out.println("B : " + b);
        
        if(a > b) 
          System.out.println("A is Greter than B");
        else
          System.out.println("B is Greter than A");

        if(a < b)
          System.out.println("A is Less than B");
        else
          System.out.println("B is Less than A");
        int c = a + b;
        if(c >= a)
         System.out.println("True");
         else
         System.out.println("False");

         if(c == 15)
         System.out.println("True");
    }
}