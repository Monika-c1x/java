public class pattern17 {
     public static void main(String[] args) {
        int n=5;
        int ch =64;
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print((char)(ch+(n-i+j)));
               
            }
           
            System.out.println("");
        }
       
    }
    
}

// E
// DE
// CDE
// BCDE
// ABCDE
