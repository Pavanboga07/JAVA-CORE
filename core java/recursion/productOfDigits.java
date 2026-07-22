package factorial;

public class productOfDigits {

    public static void main(String[] args)
    {
        System.out.println(product(1234));
    }

    static int product(int n){
        if(n<1){
            return 1;
        }
        int rem = n%10;
        int x = n/10;

        return rem * product(x);
    }
}
