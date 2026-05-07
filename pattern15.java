public class pattern15 {
    public static void main(String[] args) {
        int n=5;
        int k = 65;
     
        for(int i=0;i<=n;i++){
            for(int j=0;j<=i;j++){
                System.out.print((char)(k +i));

            }
            
            System.out.println("");
        }
    }

    
}

// A
// BB
// CCC
// DDDD
// EEEEE
// FFFFFF
