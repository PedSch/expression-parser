import java.util.*;
import java.io.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Scanner;

class term 
	{
      
      private factor objF = new factor(); //INSTANCE OF CLASS FACTOR 

      private multiply objm = new multiply(); //INSTANCE OF CLASS multiply

      private divide objd = new divide();  // instance of class divide 
      
      private mulop objmulop = new mulop();  // instance of class mulop
      
     void term(/*LinkedList<Token> tokens*/)
      {	
       //begin
		objF.factor(); //Call to method FACTOR
      
      // Simulate parsing without requiring user input
      char operator = '*'; // Default to multiplication for testing
      
      System.out.println("Processing term with operator: " + operator);
      emitln ("MOVED0,-(SP)"); // -sp is a push
      
      switch (operator)
      {
         case '*':						
            objm.multiply(); //Call to method multiply						
            break;					
         case '/':
            objd.divide(); //Call to method divide						 
            break;
         default:
            System.out.println("Unknown operator");
            break;
      } //end switch
       
       //return tokens;
	} //end term 
     
  void emitln (String s)
   {
      System.out.println(s);     
   }
   
    void Expected()
  {  
    System.out.println ("Expected 'Mulop'");
    System.exit(0); 
  }
} // end term class
