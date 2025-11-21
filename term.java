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
      Scanner reader = new Scanner (System.in);
		char operator = reader.next().charAt(0);
      String mulop = "[ '∗' ,  ' / ' ]";
      Pattern p = Pattern.compile("term");   // the pattern to search for
		Matcher match = p.matcher(mulop); // "[ '∗' ,  ' / ' ]"
     
		   while (match.find())
			 {				
			   if (match.find())
             {
					//begin 
					emitln ("MOVED0,−(SP)"); // -sp is a push //emitln() adds specified content 
					switch (operator)
               {
					case '*':						
					objm.multiply(); //Call to method multipy						
					break;					
					case '/':
				   objd.divide(); //Call to method multiply						 
					break;
               default:
				   } //end switch
            } //end if 
			  else
			   {
				 Expected();
				} //end else 
       } //end while 
       reader.close();
       //return tokens;
	} //end term 
     
  void emitln (String s)
   {
      emitln (s);     
   }
   
    void Expected()
  {  
    System.out.println ("Expected 'Mulop'");
    System.exit(0); 
  }
} // end term class
