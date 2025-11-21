import java.util.*;
import java.io.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Scanner;
import java.util.LinkedList ;

class parser 
{
     void symbolTable() 
    {
        LinkedList<Token> tokens = new LinkedList<Token>();
    }
    
     void  makeLinkedList(LinkedList<Token>tokens) 
    {
         
        try 
        {
            File lexOutput = new File("lexOutput.txt");
            Scanner reader = new Scanner(lexOutput);
            while(reader.hasNext()) 
            {
                String data = reader.nextLine();
                String[] dataSplit = data.split("\\t+"); //Change lexer output to tabs
                Token token = new Token();
                token.setLexeme(dataSplit[0]);
                token.setToken(dataSplit[1]);

                tokens.add(token);
            } //end while 
            reader.close();
        }// end try 
         catch (FileNotFoundException e) 
         {
            System.out.println("Lexer file not found.");
            e.printStackTrace();
            
         } //end catch
      
    //  return tokens;
    } //end make linked list
    
}//end parser
