class permutation {
public ststic void permut(String str,String permu){
   if(str.length()==0){
    System.out.println(permu);
    return;
   }
    for(int i=0;i< str.length();i++){
char curCahr=str.chatAt(i);
String newstr=str.substring(0,i)+substring(i+1);
permu(newstr,permu+curChar);
    }
}
public static void main String[] args) {
String str="abc";
permut(str,"");
}
}