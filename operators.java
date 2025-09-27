class operators{
    public static void main(String[] arg)
    {
        //Arithmatic 
        int a = 20;
        int b = 10;
        int _add = a + b;
        int _sub = a - b;
        int _mul = a * b;
        int _divi = a / b;
        int _mod = a % b; 
        System.out.println("Addition : " + _add);
        System.out.println("Sub : " + _sub);
        System.out.println("Multiple : " + _mul);
        System.out.println("Devide : " + _divi);
        System.out.println("Mod : " + _mod);
        System.out.println("Pre Increment : " + (++_add)); 
        System.out.println("Post Increment : " + (_add++));
        System.out.println("Pre Decrement : " + (--_sub));
        System.out.println("Post Decrement : " + (_sub--));
        //Assignment
        int $a;
        $a = 5;
        $a += 6; 
        System.out.println("Add assign : " + $a);
        int $b;
        $b = 10;
        $b -= 1;
        System.out.println("Sub Assign : " + $b);
        int $c;
        $c = 2;
        $c *= 5;
        System.out.println("Multiple Assign : " + $c);
        int $d;
        $d = 10;
        $d /= 2;
        System.out.println("Divide Assign : " + $d);
        int $e;
        $e = 10;
        $e %= 2;
        System.out.println("Modulus Assign : " + $e);
    } 
}