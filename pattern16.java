public class pattern16 {
    public static void main(String[] args) {
        int n=4;
    
        for(int i=0;i<n;i++){
            int ch =65;
            for(int j=0;j<n-i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<2*i+1;j++){
                if(j>(2*i+1)/2){
                    ch--;
                }
                else{
                    ch++;
                }
                System.out.print((char)(ch-1));
            }
            
            System.out.println("");
        }
     

    }
    
}

//     A
//    ABA
//   ABCBA
//  ABCDCBA
