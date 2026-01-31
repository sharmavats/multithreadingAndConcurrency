package Multithreading.basic;

/*
Using Runnable (Without Lambda)

Extending the Thread class and overriding its run() method provides a direct way to create threads.
This method, while straightforward for small tasks, tightly couples the task logic with the thread itself.
For example, if you need to perform matrix multiplication in a separate thread, extending Thread can make
the implementation self-contained and simple.
 */
public class MatrixMultiplicationThread extends Thread {
    private int[][] matrix1;
    private int[][] matrix2;
    private int[][] result;

    public MatrixMultiplicationThread(int[][] matrix1, int[][] matrix2){
        this.matrix1 = matrix1;
        this.matrix2 = matrix2;
        this.result = new int[matrix1.length][matrix2[0].length];
    }

    @Override
    public void run(){
        for(int i=0; i<matrix1.length; i++){
            for(int j=0; j<matrix2[0].length; j++){
                for (int k=0; k< matrix2.length; k++){
                    result[i][j] += matrix1[i][k] * matrix2[k][j];
                }
            }
        }
        System.out.println("Matriculation multiplication completed.");
        printArray(result);
    }

    public static void main(String[] nargs){
        int[][] matrixA = {{1, 2}, {3, 4}};
        int[][] matrixB = {{5, 6}, {7, 8}};

        MatrixMultiplicationThread matrixMultiplicationThread = new MatrixMultiplicationThread(matrixA, matrixB);
        matrixMultiplicationThread.start();

        System.out.println("Main thread is free to perform other tasks.");


    }

    private void printArray(int[][] array){
        for(int i=0; i< array.length; i++){
            for(int j=0; j<array[0].length; j++){
                System.out.println(array[i][j]);
            }
        }
    }
}

/*
While this approach is simple for encapsulating thread-specific tasks, it comes with limitations.
Because the Thread class is already being extended, your class cannot inherit from any other class.
This restricts its reusability and flexibility. Furthermore, mixing the thread lifecycle management and
task logic can make your design less modular, leading to challenges in maintaining and testing the code.
 */
