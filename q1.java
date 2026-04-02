

public class q1 {

   public static void main(String[] args) {
     int[] a={3,2,3};
    int t=6;
    int i=0,j=1;
    while(i<a.length){
        while(j < a.length) {
           if(a[i]+a[j]==t){
            break;
           } 
           j++;
            
        }
        if(a[i]+a[j]==t){
            break;
           } 
           i++;
    } 
    System.out.println(i + " " + j);
   }
}
