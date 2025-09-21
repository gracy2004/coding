public class recursion {
    public static void printnumb(int n) {
        if(n==6) //base
        return;
        System.out.println(n);
        printnumb(n+1);
    }
public static void main(String[] args) {
    int n=1;
    printnumb(n);
}
}
