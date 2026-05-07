public class pattern13 {
       public static void main(String[] args) { 
        int n=5;
        int k = 65;
     
        for(int i=0;i<=n;i++){
            for(int j=0;j<i+1;j++){
                System.out.print((char)(k +j));

            }
            
            System.out.println("");
        }}
    
}

// A
// AB
// ABC
// ABCD
// ABCDE
// ABCDEF
