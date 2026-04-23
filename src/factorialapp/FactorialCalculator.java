
package factorialapp;

/**
 *
 * @author lab_services_student
 */
public class FactorialCalculator {
    
    public static long calcFactorial(int number){
        if (number < 0){
            throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        }
        
        long result = 1;
        
        for (int i = 1; i <= number; i++){
           result*=i; 
        }
        return result;
    }
}
