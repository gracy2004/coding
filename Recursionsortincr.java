public class Recursionsortincr {
    public static boolean issort(int arr[],int idx){
      if(idx==arr.length-1){
        return true;
      }
        if(arr[idx]<arr[idx+1]){
           return issort(arr,idx+1);
        } else{
            return false;
        }
    }
public static void main (String[] args){
int arr[]={1,3,5};
System.out.println(issort(arr,0));
}
}