import java.util.regex.*;
import java.util.*;
import java.io.*;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class expression
{
   void expression(/*LinkedList<Token> tokens*/)
   {  
   // Simulate parsing without requiring user input
   char operator = '+'; // Default to addition for testing
   
   System.out.println("Processing expression with operator: " + operator);
   emitln("MOVED0,-(SP)"); // -sp is a push
   
   switch (operator)
   {
      case '+':
         System.out.println("Addition operation");					
         break;
      
      case '-':
         System.out.println("Subtraction operation");					 
         break;
      default:
         System.out.println("Unknown operator");
         break;
   } //end switch
       //return tokens; 
	} //end expr
   
  void emitln (String s)
   {
      System.out.println(s);     
   }
 
 void Expected ()
  {  
    System.out.println ("Expected 'addop'");
    System.exit(0); 
  }

} //end class expression