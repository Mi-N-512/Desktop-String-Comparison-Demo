/* Contributor 26/01/21 string minpulation
 
.charAt ()


 */
package stringminpulation;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Stringminpulation {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      String word1 = "Hello";
      String word2 = "World";
      String word3str = "";
      String word4str = "";
      int num1 = 4;
      int num2 =55;
      int ans = 0;
      int len = 0;
      String concat ="";
      String concatuc = "";
      char let = ' ';
      concat = word1 + " " + word2;
      ans = num1 + num2;
        System.out.println(ans);
        System.out.println(concat);
        concatuc = concat.toUpperCase();
        System.out.println(concatuc);
        if (word1.equalsIgnoreCase(word2)) //replace word2 with hello after running the code
        {
            System.out.println("the words are the same.");   
        }else{
            System.out.println("No NO the words are diffrent.");
        }
        
        
       let = word2.charAt(4);
        
        System.out.println(let);
        
        System.out.println(len);
        
        
        word3str = JOptionPane.showInputDialog("Enter word 1");
        word4str = JOptionPane.showInputDialog("Enter second word.");
         word3str.compareTo(word4str);
        //Using the .comareto method an interger value is returned ,namely
        // 0, a negative number , positive number
        // Eg: word3str contains jhon and word 4str contains dan 
        // the compare to method will stream through the variables and compare
        // the chracters one at a nime to determine what the value is yhat must be
        // returned. so for this eg ,it compares J to J and science they are
        // equal, so far , the value being returend will be 0. Now we compare
        // the seconde chracter namely the o and a . Now according to the ascii table 
        // the a is 97 and the o will be returned as a negative number.
        
        // no let us look at this example
        // word3str= "Silo"   word4str ="Paul"
        // if we now use the same compare to command as above when we compare the
        //first character in word 3 str S and word 4 str P we see that the ascii
        //we see that 83 and 80 respectively , so a positive number will be returned
        int num;
        num = word3str.compareTo(word4str);
        
        if ( word3str.compareTo(word4str)<0) {
            System.out.println("The first alphabetically");
        }else{
            if (num == 0) {
                System.out.println("The words are identical");
            } else {
                System.out.println("The second word comes first alphabetically");
            }
            
        }
        
        //.contains()
        //.replace()
        
        
        
        
        
        
        
        
       // concat.compareTo(concatuc)
      
        
      
        
        
        
    }
    
}
