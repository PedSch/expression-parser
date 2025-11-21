import java.util.*;
import java.io.*;
import java.util.regex.Pattern;

class factor 
	{
   private static int num = 0; //global variable
   public void factor(/*LinkedList<Token> tokens*/)
   {
     
      //begin
      int f1;
      f1 = GetNum(); 
      System.out.printf(" MOVE #%d,D0", f1);
		emitln("factor processed"); //  where EmitLn is *
		//end 
	}
   public static int GetNum()
	{
		return num;
	}
   void emitln (String s)
   {
      System.out.println(s);     
   }
   
} //end factor class  