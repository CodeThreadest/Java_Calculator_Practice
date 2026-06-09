

/**
 * Week 2 Exercise — Calculator with static methods and overloads.
 *
 * Division by zero strategy (TODO — choose and implement):
 *   Option A: print error message and return Double.NaN
 *   Option B: return 0.0 and document why (not ideal for production)
 *
 * Compile: javac Calculator.java
 * Run:     java Calculator
 */
public class Calculator {

    public static double add(double a, double b) {
        // TODO
        return(a+b);
        
    }

    /** Sum of three doubles — overloads add(a,b). */
    public static double add(double a, double b, double c) {
        // TODO: should call add twice or sum directly
        return(a + b + c);
        
    }

    public static double subtract(double a, double b) {
        throw new UnsupportedOperationException("Implement subtract");
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {

        if (b == 0.0){
            System.err.println("Zero Divition error.");
            return Double.NaN;

        }else{
            return a / b;
        }
        
    }

    public static void main(String[] args) {
        // TODO: demonstrate all methods including overload and divide-by-zero
        Calculator calc = new Calculator();
        Double sum = calc.add(3.0, 4.0);
        Double sumThree = calc.add(4.0, 2.3, 4.9);
        Double product = calc.multiply(1.1, 4.0);
        Double divResult = calc.multiply(4.0, 2.0);
        Double divResultZero = calc.divide(5.0, 0);

        System.out.println("Sum: " + sum);
        System.out.println("sum3: " + sumThree);
        System.out.println("product: " + product);
        System.out.println("divide: " + divResult);
        System.out.println("divide error: " + divResultZero);
        
    }
}
