public class zigzag {
    public static void main(String[] args){
        String s="PAYPALISHIRING";
        int gap=3;
        int col=0;
        while (col<gap) { 
           for (int i = 0; i < 10; i++) {
            if(i%2==0 ){
                System.out.print("*") ;
            }
            else if(col%2==1 ){
                System.out.print("*") ;
            }
            else{
                System.out.print(" ") ;
            }

        }  
        System.out.print("\n") ;
        col++;
        }
       

    }
}
