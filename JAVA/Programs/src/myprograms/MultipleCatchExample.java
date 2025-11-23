package myprograms;
public class MultipleCatchExample {
    public static void main(String[] args) {
        try {
            int a = 10, b = 0;
            int result = a / b; // may throw ArithmeticException
            int[] arr = {1, 2, 3};
            System.out.println(arr[9]); // may throw ArrayIndexOutOfBoundsException
        } 
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception: Division by zero not allowed.");
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out of Bounds Exception occurred.");
        } 
        catch (Exception e) {
            System.out.println("General Exception: " + e.getMessage());
        }
        System.out.println("Program continues after exception handling.");
    }
}
