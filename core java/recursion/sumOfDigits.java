package factorial;

public class sumOfDigits {

    public static void main(String[] args) {
        System.out.println(sum(123455555));
    }

    static int sum(int n){
        if(n<1){
            return 0;
        }
        int rem = n%10;
        int x = n/10;

        return rem + sum(x);
    }
}
