public class pattern10 {
    public static void main(String[] args) {
        int n=5;
        for(int i =0;i<=n;i++){
            for(int j=0;j<=i;j++){
                System.out.print((i+j+1)%2);
                System.out.print(" ");
            }
            System.out.println("");
        }
        
    }
}

// 1  
// 0 1  
// 1 0 1  
// 0 1 0 1  
// 1 0 1 0 1  
// // 0 1 0 1 0 1  
