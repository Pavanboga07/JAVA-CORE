package factorial;



public class steps {
    public static void main(String[] args) {
        System.out.println(counter(18));
    }
    static int counter(int n){
        return helper(n,0);
    }
    static int helper(int n, int step){
        if (n ==0){
            return step;
        }
        if(n%2==0){
            return helper(n/2,step+1);
        }else{
            return helper(n-1,step+1);
        }
    }
}
