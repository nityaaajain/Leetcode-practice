public class q4 {
    public static void main(String[] args) {
        int a[]={2,4,6,7};
        int b[]={1,3,5};
        
        int n=4,m=3;
        int s=n+m;
        int[] c=new int[s];
        int k=0,l=0,i=0;
        while(k<n&&l<m){
            if(a[k]<b[l]){
                c[i++]=a[k++];
                //  k++;
            }
            else{
                c[i++]=b[l++];
                // l++;
            }

        }
        while(k<n){
            c[i++]=a[k++];
            // k++;
            // i++;
        }
        while(l<m){
            c[i++]=b[l++];
            // l++;
            // i++;
        }



        for(int j=0;j<c.length;j++){
            System.out.println(c[j]);
        }
        // System.out.println(c[s/2]);
    }
}