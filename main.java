import java.util.*;
import java.io.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Scanner;
import java.util.LinkedList ;

class main
{
    public static void main(String[] args) 
    {
      System.out.println("Expression Parser Starting...");
      LinkedList<Token> tokens = new LinkedList<Token>();
 
      parser symbol = new parser();    //create symbol object
      symbol.symbolTable();            // call symbol table method
      
      System.out.println("Testing Factor...");
      //factor
      factor fac = new factor();       //create factor object
      fac.factor();                    // call factor
      
      System.out.println("Testing Multiply Operation...");
      //mulop
      mulop mul = new mulop();         //call mulop object
      mul.multiply();                  //call multiply
      
      System.out.println("Testing Divide Operation...");
      mul.divide();
      
      System.out.println("Testing Addition...");
      //addop
      addop ad = new addop();          //call addop object
      ad.add();
      
      System.out.println("Testing Subtraction...");
      ad.subtract();
      
      System.out.println("Testing Term...");
      term ter = new term();
      ter.term();
      
      System.out.println("Testing Expression...");
      expression expr = new expression();
      expr.expression();
      
      System.out.println("Expression Parser Test Complete!");
      System.out.println("Token list: " + tokens);
    }
}
