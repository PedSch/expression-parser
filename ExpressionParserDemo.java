import java.util.*;

class ExpressionParserDemo
{
    public static void main(String[] args) 
    {
        System.out.println("=== Expression Parser Demonstration ===");
        System.out.println();
        
        // Test 1: Basic Factor
        System.out.println("Test 1: Processing a number (factor)");
        factor fac = new factor();
        fac.factor();
        System.out.println();
        
        // Test 2: Multiplication operation
        System.out.println("Test 2: Multiplication Operation");
        mulop mulOp = new mulop();
        mulOp.multiply();
        System.out.println();
        
        // Test 3: Division operation  
        System.out.println("Test 3: Division Operation");
        mulOp.divide();
        System.out.println();
        
        // Test 4: Addition operation
        System.out.println("Test 4: Addition Operation");
        addop addOp = new addop();
        addOp.add();
        System.out.println();
        
        // Test 5: Subtraction operation
        System.out.println("Test 5: Subtraction Operation");
        addOp.subtract();
        System.out.println();
        
        // Test 6: Complete term parsing (factor * factor)
        System.out.println("Test 6: Complete Term Parsing (handles * and /)");
        term ter = new term();
        ter.term();
        System.out.println();
        
        // Test 7: Complete expression parsing (term + term)
        System.out.println("Test 7: Complete Expression Parsing (handles + and -)");
        expression expr = new expression();
        expr.expression();
        System.out.println();
        
        System.out.println("=== Parser Component Tests Complete ===");
        System.out.println();
        System.out.println("Generated Assembly-like Code Summary:");
        System.out.println("- MOVE #n,D0    : Load number into register D0");
        System.out.println("- MOVE D0,-(SP) : Push D0 onto stack");
        System.out.println("- ADD (SP)+,D0  : Pop from stack and add to D0");
        System.out.println("- SUB (SP)+,D0  : Pop from stack and subtract from D0");  
        System.out.println("- MULS (SP)+,D0 : Pop from stack and multiply with D0");
        System.out.println("- MOVE (SP)+,D1 : Pop from stack to D1");
        System.out.println("- DIVS D1,D0    : Divide D0 by D1");
        System.out.println();
        System.out.println("The parser successfully demonstrates recursive descent parsing");
        System.out.println("for arithmetic expressions with proper operator precedence!");
    }
}