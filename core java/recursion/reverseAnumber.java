package factorial;

public class reverseAnumber {
    public static void main(String[] args) {

        System.out.println(reverse(1234));
        System.out.println(rev2(1234));
        System.out.println(pali(1234321));
        System.out.println(pali(1234321));

    }
    static int sum = 0;
    static int reverse(int n){

        if(n<1){
            return sum;

        }
        sum = sum*10 + (n%10);
        return  reverse(n/10);
    }


    static int rev2(int n){
        int digits = (int) (Math.log10(n)) +1;
        return helper(n,digits);
    }

    static int helper(int n, int digits) {
        if(n%10==n){
            return n;
        }
        int rem = (n %10);
        return rem *(int )Math.pow(10,digits-1) + helper(n/10,digits-1);
    }
    static boolean pali(int n){
        return rev2(n) == n;
    }

}
