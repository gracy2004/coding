public class Recursiontower {
    public static void towerofhanoi(int n,String src,String help,String dest){
      if(n==1)
      {
                System.out.println("transfer disk " +n+ " from " +src+ " to " +dest);
return;
      }
        towerofhanoi(n-1,src,dest,help);
        System.out.println("transfer disk " +n+ " from " +src+ " to " +dest);
                towerofhanoi(n-1,help,src,dest);
    }
    public static void main(String[] args){
int n=2 ;
        towerofhanoi(n,"S","D","H");

    }
}