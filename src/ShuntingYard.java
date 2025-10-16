import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

import java.util.*;


/**
 * Implementation of Dijkstra's Shunting Yard Algorithm
 * Converts infix expressions to postfix (Reverse Polish Notation)
 *
 * Example: "3 + 4 * 2" becomes "3 4 2 * +"
 *
 * Algorithm Overview:
 * 1. Read tokens from left to right
 * 2. If operand (number), add to output
 * 3. If operator, pop operators from stack based on precedence rules
 * 4. If '(', push to stack
 * 5. If ')', pop until matching '(' is found
 * 6. At end, pop remaining operators to output
 */
public class ShuntingYard {


    /**
     * Converts an infix expression to postfix notation
     *
     * @param infix The infix expression as a string (e.g., "3 + 4 * 2")
     * @return The postfix expression as a string (e.g., "3 4 2 * +")
     *
     * Hint: Use a Stack for operators and a Queue or List for output
     * Consider how to handle:
     * - Operands (numbers)
     * - Operators (+, -, *, /)
     * - Parentheses
     */

    Queue<String> myQueue = new LinkedList<>();
    Stack<String> myStack = new Stack();
    ArrayList<String> myList = new ArrayList<>();
    List<String> newList = new ArrayList<>();
    private int prec = 0;
    String help;
    Stack<String> newStack = new Stack();
    Queue<String> newQueue = new LinkedList<>();
    List<String> newerList = new ArrayList<>();



    public String infixToPostfix(String infix) {
        // TODO: Implement the shunting yard algorithm
        // You'll need:
        // - A stack to hold operators temporarily
        // - An output queue or list for the result
        // - Logic to tokenize the input string
        // - Logic to handle operator precedence
        newList = tokenize(infix);

        System.out.println("Postfix 1: "+myQueue);
//      1-2*3*5-2+1
        for(int i=0; i<newList.size(); i++){
            System.out.println("break check");
            help =  newList.get(i);

            if(isNumber(help)==true){myQueue.add(help);
            }




            else if(isOperator(help)== true){



                if(help.equals("(")) {
                    while (!help.equals(")")) {
                        //Opening parenthesis - you keep adding upcoming items like normal (aka using their precedence)
                        //in parentheses

                        if (getPrecedence(help) > getPrecedence(myStack.getFirst())) { //check if stack empty
                            myStack.add(help);
                        }
                        if (getPrecedence(help) == getPrecedence(myStack.getFirst())){
                            myQueue.add(myStack.pop());
                            myStack.add(help);
                        }
                        if (getPrecedence(help) < getPrecedence(myStack.getFirst())) {
                            for(int j = 0; j< myStack.size(); j++)
                                myQueue.add(myStack.pop());
                        }
                        System.out.println("Adding " + help + " to stack");
                        myStack.add(help);

                    }
                    if(help.equals(")")) {
                        //myQueue.add(myStack.pop());
                        while(!myStack.peek().equals("(")){
                            myQueue.add(myStack.pop());
                        }
                    }
                }
            }

            else if(!help.equals("(") && !help.equals(")")) {
                //while help has >= prec of the peek result AND peek is not null
//
//
//                while(getPrecedence(help) >= getPrecedence(myStack.peek()) && !(myStack.peek().equals(null)) ){
//                    myQueue.add(myStack.pop());
//                }




                if (myStack.isEmpty() == false) {
                    boolean donePopping = false;
                    while (!myStack.isEmpty() && donePopping == false) {
                        if (getPrecedence(help) > getPrecedence(myStack.peek())) { //check if stack empty
                            System.out.println("first if");
//                            myStack.add(help);
                            donePopping = true;
                        } else if (getPrecedence(help) == getPrecedence(myStack.peek())) {
                            System.out.println("second if");
                            myQueue.add(myStack.pop());
//                            myStack.add(help);
                        } else if (getPrecedence(help) < getPrecedence(myStack.peek())) {
                            System.out.println("third if");
                            for (int j = 0; j < myStack.size(); j++) {
                                myQueue.add(myStack.pop());
                            }
                        }
                    }
                    myStack.add(help);
                }
                if(myStack.isEmpty() == true){
                    if(help.equals("1")) {
                        System.out.println("B true");
                    }
                    myStack.add(help);
                }

            }
        }
        //What: empties out anything left on stack
        while(!myStack.isEmpty()){
            myQueue.add(myStack.pop());
        }
        System.out.println("Postfix 2: "+ myQueue);
        return "";
    }


    /**
     * Determines the precedence of an operator
     * Higher number = higher precedence
     *
     * @param operator The operator character
     * @return The precedence level (higher is more important)
     *
     * Hint: Multiplication and division have higher precedence than addition and subtraction
     * Standard precedence: *, / = 2; +, - = 1
     */


    private int getPrecedence(String operator) {
        // TODO: Return appropriate precedence values


        if(operator.equals("+")){
            prec = 1;
        }
        if(operator.equals("-")){
            prec = 1;
        }
        if(operator.equals("*")){ //multiplication
            prec = 2;
        }
        if(operator.equals("/")){ //division
            prec = 2;
        }
        if(operator.equals("^")){
            prec = 3;
        }
        if(operator.equals("(")){
            prec = 4;
        }
        if(operator.equals(")")){
            prec = 4;
        }
        //  if(operator.)

        return prec;
    }


    /**
     * Checks if a character is an operator
     *
     * @param c The character to check
     * @return true if the character is an operator (+, -, *, /)
     *
     * Hint: Compare against the four basic operators
     */
    private boolean isOperator(String c) {
        // TODO: Check if c is one of: +, -, *, /, ^3
        if (c == "+" || c == "-"|| c == "*" || c == "/" || c == "^") {
            return true;
        } else {
            return false;
        }

    }
    /**
     * Checks if a string is a number (operand)
     *
     * @param token The string to check
     * @return true if the string represents a valid number
     *
     * Hint: You can use try-catch with parsing, or check character by character
     */
    private boolean isNumber(String token) {
        // TODO: Determine if the token is a valid number
        // Consider: integers, decimals, negative numbers

        if (token.contains("1") || token.contains("2") || token.contains("3") || token.contains("4") ||
                token.contains("5") || token.contains("6") || token.contains("7") || token.contains("8") ||
                token.contains("9") || token.contains("0")) {

            return true;
        } else {

            return false;
        }
    }


    /**
     * Evaluates a postfix expression and returns the result
     *
     * @param postfix The postfix expression to evaluate
     * @return The numerical result of the expression
     *
     * Hint: Use a stack to store operands
     * When you encounter an operator:
     * 1. Pop two operands
     * 2. Apply the operator
     * 3. Push the result back
     */
//
//String helper = "";
//String pop1 = "";
//String pop2 = "";
//double newNumber = 0.0;
//double pop11 = 0.0;
//double pop22 = 0.0;
//String newerNumber = "";
//    public double evaluatePostfix(String postfix) {
//        // TODO: Implement postfix evaluation
//        // Algorithm:
//        // - For each token:
//        //   - If number: push to stack
//        //   - If operator: pop two values, compute, push result
//        // - Final stack value is the answer
//        newerList = tokenize(postfix);
//        for (int i = 0; i < newerList.size(); i++) {
//            System.out.println("asdf");
//            helper = newerList.get(i);
//
//
//            if (isNumber(helper) == true) {
//                newStack.add(helper);
//            }
//            if (isOperator(helper) == true) {
//                if (helper == "+") {
//                    pop1 = newStack.pop();
//                    pop2 = newStack.pop();
//
//                    pop11 = Double.parseDouble(pop1);
//                    pop22 =Double.parseDouble(pop2);
//                    newNumber = pop11 + pop22;
//                    newerNumber = "" + newNumber;
//                    newStack.add(newerNumber);
//                }
//            }
//            if (isOperator(helper) == true) {
//                if (helper == "-") {
//                    pop1 = newStack.pop();
//                    pop2 = newStack.pop();
//
//                    pop11 = Double.parseDouble(pop1);
//                    pop22 =Double.parseDouble(pop2);
//                    newNumber = pop11 - pop22;
//                    newerNumber = "" + newNumber;
//                    newStack.add(newerNumber);
//                }
//            }
//                System.out.println("multiplyer~!" + "");
//                if (helper.equals("*")) {
//                    System.out.println("Multiply!");
//                    pop1 = newStack.pop();
//                    pop2 = newStack.pop();
//
//                    pop11 = Double.valueOf(pop1);
//                    pop22 = Double.valueOf(pop2);
//                    newNumber = pop11 * pop22;
//                    newerNumber = "" + newNumber;
//                    newStack.add(newerNumber);
//                }
//
//            if (isOperator(helper) == true) {
//                if (helper == "/") {
//                    pop1 = newStack.pop();
//                    pop2 = newStack.pop();
//
//                    pop11 = Double.parseDouble(pop1);
//                    pop22 = Double.parseDouble(pop2);
//                    newNumber = pop11 / pop22;
//                    newerNumber = "" + newNumber;
//                    newStack.add(newerNumber);
//                }
//            }
//            if (isOperator(helper) == true) {
//                if (helper == "^") {
//                    pop1 = newStack.pop();
//                    pop2 = newStack.pop();
//
//                    pop11 =Double.parseDouble(pop1);
//                    pop22 =Double.parseDouble(pop2);
//                    newNumber = Math.pow(pop11,pop22);
//                    newerNumber = "" + newNumber;
//                    newStack.add(newerNumber);
//                }
//            }
//
//
//
//        }
//
//        Double ender = 0.0;
//        ender = Double.parseDouble(newStack.pop());
//        String end = newStack.pop();
//        System.out.print(end);
//        return ender;
//    }


                    /**
                     * Tokenizes an expression string into individual tokens
                     *
                     * @param expression The expression to tokenize
                     * @return A list of tokens (numbers and operators)
                     *
                     * Hint: Split by spaces, or iterate character by character
                     * Consider multi-digit numbers
                     */

    String temp = "";
    private List<String> tokenize(String expression) {
        // TODO: Break the expression into tokens
        // Example: "3 + 4 * 2" -> ["3", "+", "4", "*", "2"]


        for(int i=0; i<expression.length(); i++){
            temp  = expression.substring(i, i+1);
            System.out.println("Temp is: " + temp);
            if(!temp.equals(" ")){
                newList.add(temp);
            }


        }
        System.out.println(newList);
        return newList;
    }


}




// the operators stopped being passed through ->
// for the video i have a pemade copy of the code i am going to paste back in that sort of worked cause i thought i might break it and i did here