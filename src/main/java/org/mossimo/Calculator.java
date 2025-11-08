package org.mossimo;

import lombok.Getter;
import lombok.Setter;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Getter
@Setter
@EqualsAndHashCode
@ToString
public class Calculator {

    // Data Members
    private double num1;
    private double num2;
    private String operator;
    private double result;

    // Step 1
    public Calculator(double num1, double num2, String operator) {
        this.num1 = num1;
        this.num2 = num2;
        this.operator = operator;
        this.result = calcResult();
    }

    // Step 2
    @Override
    public String toString() {
        return num1 + " " + operator + " " + num2 + " = " + result;
    }

    // Step 3
    public void setNum1(double num1) {
        this.num1 = num1;
        this.result = calcResult();
    }
    public void setNum2(double num2) {
        this.num2 = num2;
        this.result = calcResult();
    }
    public void setOperator(String operator) {
        this.operator = operator;
        this.result = calcResult();
    }

    // Step 4
    public double calcResult() {
        switch (operator) { // no indentation for cleaner view
            case "+": return num1 + num2;
            case "-": return num1 - num2;
            case "*": return num1 * num2;
            case "/": return num2 != 0 ? num1 / num2 : Double.NaN;
            case "%": return num2 != 0 ? num1 % num2 : Double.NaN;
            default: return Double.NaN; // invalid
        }
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator(3.14, 2.0, "*");
        System.out.println(calc);

        calc.setOperator("^");
        System.out.println(calc);
    }
}