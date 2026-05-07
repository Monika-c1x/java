

import java.util.Scanner;

public class IO{
    public static void main(String[] args){
        System.out.println("====Required details====");
        try(Scanner sc = new Scanner(System.in)){
        System.out.print("Enter pin: ");
        int pin = sc.nextInt();
        System.out.print("Enter User name: ");
        String name = sc.next();
        // sc.nextLine();
        System.out.print("Enter Bio details: ");
        String bio = sc.nextLine();
        System.out.print("Enter user height: ");
        float height = sc.nextFloat();
        // sc.nextLine();
        System.out.print("Enter terms and conditions: ");
        Boolean terms = sc.nextBoolean();
        
        System.out.println("");
        System.out.println("===User details===");
        System.out.println("user pin :" +pin);
        System.out.println("user name :" +name);
        System.out.println("user bio :" +bio);
        System.out.println("user height :" +height+ "m");
        System.out.println("user terms :" +terms);
        
        
        }
        catch(Exception e){
        System.out.println(e);
    }
    
        
    }
   
    
}
