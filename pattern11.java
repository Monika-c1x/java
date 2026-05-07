public class pattern11 {
        public static void main(String[] args) {
        int n = 5;
        // for(int i=0;i<n;i++){
            // for(int j=0;j<=i;j++){
            //     System.out.print(j+1);
            // }
            // for(int j=0;j<n-i-1;j++){
            //     System.out.print(" ");
            // }
            // for(int j=0;j<n-i-1;j++){
            //     System.out.print(" ");
            // }
            //  for(int j=0;j<i+1;j++){
            //     System.out.print(i-j+1);
            //  }

            for(int i=0;i<n;i++){
            for(int j=0;j<=2*n;j++){
                if(j<i+1){
                    System.out.print(j+1);
                }else if(j<=2*n-i-1) {
                    System.out.print(" ");
                }
                else{
                    System.out.print(2*n-j+1);
                }
            }
            
            System.out.println("");
        }
    }
    
}

// 1        1
// 12      21
// 123    321
// 1234  4321
// 1234554321
