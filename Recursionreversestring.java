public class Recursionreversestring{
    public static void printrev(String str,int ind){
        if(ind==0){
            System.out.print(str.charAt(ind));
            return;
        }
            System.out.print(str.charAt(ind));
            printrev(str,ind-1);
        }
    public static void main(String[] agrs){
String str="abcd";
printrev(str,str.length()-1);
    }
}