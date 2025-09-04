/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package whileloops;

import java.util.Scanner;
import javax.swing.JOptionPane;


/**
 *
 * @author RC_Student_lab
 */
public class WhileLoops {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option = 0; // option to determine state of program/priming
        while(option !=3)
            Menu();
        option = scanner.nextInt();
        scanner.nextLine();
        
        
        switch(option){ // switch the input from user
            case 1 :
                JOptionPane.showMessageDialog( null, "Register selected");
           
            case 2 :
                JOptionPane.showMessageDialog( null, "Login selected");
                
            case 3 :
                JOptionPane.showMessageDialog( null, "Exit selected, Goodbye");
                break;
        }// end of switch 
    }// end of while 
public static void Menu(){
    System.out.println("1.Register\n2 : Login\n3 : Exit");
}
    
    }


