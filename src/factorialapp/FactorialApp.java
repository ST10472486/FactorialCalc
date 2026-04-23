
package factorialapp;

import javax.swing.*;

/**
 *
 * @author lab_services_student
 */
public class FactorialApp {


    public static void main(String[] args) {
        
    int option;

    do{
        
        try{
            String input = JOptionPane.showInputDialog("Enter an integer");
            
            if(input == null){
                break;
            }
            int number = Integer.parseInt(input);
            
            long result = FactorialCalculator.calcFactorial(number);
            
            JOptionPane.showMessageDialog(null,"Factorial of" + number + " is " + result);
            
            
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null,"Invalid input, please enter a valid integer");
            
        } catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
        option = JOptionPane.showConfirmDialog(null,"Do you want to calculate another? \nContinue?"+ JOptionPane.YES_NO_OPTION);
        
        
    } while(option == JOptionPane.YES_NO_OPTION);
    
    JOptionPane.showMessageDialog(null, "Program ended");
        
    }
    
}
