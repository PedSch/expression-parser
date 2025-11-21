# Expression Parser

A Java-based recursive descent parser for arithmetic expressions. This project implements parsing and code generation for mathematical expressions with proper operator precedence.

## Features

- Recursive descent parsing
- Support for addition, subtraction, multiplication, and division
- Operator precedence handling
- Code generation for assembly-like output
- Factor, term, and expression recognition

## Project Structure

- `main.java` - Main program driver
- `parser.java` - Parser and token management
- `Token.java` - Token class
- `factor.java` - Factor parsing
- `term.java` - Term parsing (handles *, /)
- `expression.java` - Expression parsing (handles +, -)
- `mulop.java` - Multiplication/division operator handling
- `addop.java` - Addition/subtraction operator handling
- `add.java` - Addition implementation
- `subtract.java` - Subtraction implementation
- `multipy.java` (multiply.java) - Multiplication implementation
- `divide.java` - Division implementation

## Grammar

The parser implements the following grammar:
```
<expression> ::= <term> { <addop> <term> }
<term> ::= <factor> { <mulop> <factor> }
<factor> ::= <number> | '(' <expression> ')'
<addop> ::= '+' | '-'
<mulop> ::= '*' | '/'
```

## How to Build

```bash
javac *.java
```

## How to Run

```bash
java main
```

The program will prompt for operator inputs during execution.

## Output

The parser generates assembly-like code for the parsed expressions:
- `MOVE #n,D0` - Move number to register
- `ADD(SP)+,D0` - Add from stack
- `SUB(SP)+,D0` - Subtract from stack
- `MULS(SP)+,D0` - Multiply
- `DIVSD1,D0` - Divide

## Author

Pedro Schmidt - CSCI 465 (Principles of Translation)
