public class q3 {
    public static void main(String[] args) {
        String s="aabbccba";



        int[] a = new int[128];
        int l = 0;
        int max = 0;

        for(int r = 0; r < s.length(); r++) {

            char ch = s.charAt(r);
            a[ch]++;

            while(a[ch] > 1) {
                a[s.charAt(l)]--;
                l++;
            }
            max = Math.max(max, r - l + 1);
        }

        System.out.println(max);
        // int c=0;
        // int t;
        // for(t=2;t<s.length()|| c!=1;t++){
        //     for (int i = 0; i < s.length(); i++) {
        //   for (int j = i+1; j <= t; j++){
        //     if (s.charAt(i)==s.charAt(j)) {
        //         c=1;
        //         break;
        //     }
        //     else{
        //         c=0;
        //         break;

        //     }
        //   }   
        // }
        

        // }
        // int ans=t-1;
        // System.out.println(ans);





        // String s="aabbcca";
    //     int[] a=new int[128];
    //    int count=0;
    //     for(int i=0;i<s.length();i++){
    //         char ch = s.charAt(i);
    //         a[ch]=+1;


    //     }
    //     for (int i = 0; i < a.length ; i++) {
    //         if(a[i]>0){
    //             count++;
    //         }
    //     }
    //     System.err.println(count);
    }
}
