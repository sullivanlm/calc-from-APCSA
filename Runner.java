
import java.rmi.server.ExportException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Runner {
    public static boolean balancedParen(String expression) {
        int parenBalance = 0;
        for (int x = 0; x < expression.length(); x++) {
            if (expression.charAt(x) == ('(')) {
                parenBalance++;
            } else if (expression.charAt(x) == ')') {
                parenBalance--;
            }
        }
        if (parenBalance == 0) {
            return true;
        }
        return false;
    }

    public static String runCalculator(String expression) {
        if (balancedParen(expression) == false) {
            return "Unbalanced Parentheses: Try again";
        } else {
            if (expression.contains("(") && expression.contains(")")) {
                int openParan = expression.lastIndexOf("(");
                int closeParan = expression.indexOf(")");
                String inner = expression.substring(openParan + 1, closeParan);
                String start = expression.substring(0, openParan);
                String end = expression.substring(closeParan + 1);
                String evaluted = runCalculator(inner);
                return runCalculator(start + evaluted + end);
            }

            return calculate(expression);
        }
    }

    public static String calculate(String expression) {
        ArrayList<String> exprArr = new ArrayList<String>();
        String temp = "";

        for (int x = 0; x < expression.length(); x++) {
            char element = expression.charAt(x);
            try {

                if (element == '-') {
                    if (x == 0 || !Character.isDigit(expression.charAt(x - 1))) {
                        // does nothing so that it skips to the temp concatination statement
                    } else {
                        Integer.parseInt((String.valueOf(element)));
                    }
                } else if (element != '.') {
                    Integer.parseInt((String.valueOf(element)));
                }
                temp += String.valueOf(element);

            } catch (NumberFormatException e) {
                if (!temp.equals("")) {
                    exprArr.add(temp);
                }

                exprArr.add(String.valueOf(element));
                temp = "";
            }
        }

        exprArr.add(temp);

        double result = 0;
        while (exprArr.contains("*") || exprArr.contains("/")) {
            for (int x = 0; x < exprArr.size(); x++) {
                String item = exprArr.get(x);
                if (item.equals("*") || item.equals("/")) {
                    switch (item) {
                        case "*":
                            result = Double.parseDouble(exprArr.get(x - 1))
                                    * Double.parseDouble(exprArr.get(x + 1));
                            break;
                        case "/":
                            result = Double.parseDouble(exprArr.get(x - 1))
                                    / Double.parseDouble(exprArr.get(x + 1));
                            break;
                    }
                    exprArr.set(x, Double.toString(result));
                    exprArr.remove(x + 1);
                    exprArr.remove(x - 1);
                }

            }
        }
        while (exprArr.contains("+") || exprArr.contains("-")) {
            for (int x = 0; x < exprArr.size(); x++) {
                String item = exprArr.get(x);
                if (item.equals("+") || item.equals("-")) {
                    switch (item) {
                        case "+":
                            result = Double.parseDouble(exprArr.get(x - 1))
                                    + Double.parseDouble(exprArr.get(x + 1));
                            break;
                        case "-":
                            result = Double.parseDouble(exprArr.get(x - 1))
                                    - Double.parseDouble(exprArr.get(x + 1));
                            break;
                    }
                    exprArr.set(x, Double.toString(result));
                    exprArr.remove(x + 1);
                    exprArr.remove(x - 1);
                }
                }

            }
            
            return exprArr.get(0);
        
    }

    public static void main(String[] args) {
        System.out.println("The result is: " + runCalculator("(((2-6)+5-3)*8)"));

    }
}