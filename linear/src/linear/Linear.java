/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package linear;
import java.util.Scanner;
import static linear.student.linearSearch;
/**
 *
 * @author USER
 */
public class Linear {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

      
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int[] studentIDs = new int[n];

        
        System.out.println("Enter student IDs:");
        for (int i = 0; i < n; i++) {
            studentIDs[i] = sc.nextInt();
        }
   
     
        System.out.print("Enter ID to search: ");
        int target = sc.nextInt();

       
        int position = linearSearch(studentIDs, target);

        
        if (position == -1) {
            System.out.println("Not Found");
        } else {
            System.out.println("ID found at position: " + (position + 1)); 
        }
       do{ 
        System.out.println("WOULD YOU LIKE TO SEARCH AGAIN YES/NO");
        String nn=sc.next();
        
        if(nn.equalsIgnoreCase("yes")){
       
             System.out.print("Enter ID to search: ");
         target = sc.nextInt();

        
         position = linearSearch(studentIDs, target);

        
        if (position == -1) {
            System.out.println("Not Found");
        } else {
            System.out.println("ID found at position: " + (position + 1)); 
        }
         
        
        }if(nn.equalsIgnoreCase("no")){
            System.out.println("THANK YOU");
       break;
           
   }
    }while(true);
       
       
        
    }
}
    
    

