public class pattern19 {
     public static void main(String[] args) {
        int n=5;
        for(int i=0;i<2*n;i++){
            for(int j=0;j<2*n;j++){
                if(j<n-i || i>j+4){
                    System.out.print("*");
                }
                else if(j<i+n){
                    System.out.print(" ");
                }
                else {
                    System.out.print("*");
                }
            }
            System.out.println("");
        }
        
    }
    
}
