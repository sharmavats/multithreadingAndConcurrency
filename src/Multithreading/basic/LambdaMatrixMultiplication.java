package Multithreading.basic;
/*
Using Lambda with Runnable
With Java 8, lambdas introduced a new way to implement functional interfaces like Runnable.
This concise syntax reduces boilerplate and improves readability. Instead of defining an entire class or anonymous inner class,
you can pass a lambda expression directly to a Thread constructor. This is particularly beneficial when the task logic is short
and does not require a separate class.

Code Example: Matrix Multiplication Using Lambdas
 */
public class LambdaMatrixMultiplication {

    public static void main(String[] args){
        int[][] matrix1 = {{1,2}, {3,4}};
        int[][] matrix2 = {{5,6}, {7,8}};
        int[][] result = new int[matrix1.length][matrix2[0].length];

        Runnable r = ( ) -> {
            for(int i=0; i<matrix1.length; i++){
                for(int j=0; j<matrix2[0].length; j++){
                    for (int k=0; k<matrix2.length; k++){
                        result[i][j] += matrix1[i][k] * matrix2[k][j];
                    }
                }
            }
        };

        Thread t = new Thread(r);
        t.start();
        System.out.println("Main thread is free to perform other tasks.");
    }
}
/*
Using lambdas simplifies thread creation and keeps the focus on the task at hand.
 However, the readability advantage of lambdas diminishes when the logic becomes more complex.
 Lambdas are best suited for short, self-contained tasks, while more elaborate operations may still benefit from dedicated classes.
 */