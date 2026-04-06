void main() {
    Scanner scanner = new Scanner(System.in);
    int choice = -1;

    IO.println("Welcome to the Matrix Calculator!");

    while (choice != 0) {
        IO.println("\n--- Main Menu ---");
        IO.println("1. Matrix Addition");
        IO.println("2. Matrix Subtraction");
        IO.println("3. Matrix Multiplication");
        IO.println("4. Matrix Transpose");
        IO.println("5. 3D Tensor Addition");
        IO.println("0. Exit");
        IO.print("Choose an option: ");

        if (!scanner.hasNextInt()) {
            IO.println("Invalid input. Please enter a number.");
            scanner.next();
            continue;
        }
        choice = scanner.nextInt();

        switch (choice) {
            case 1:
                IO.println("\n--- Matrix Addition ---");
                double[][] addA = inputMatrix(scanner, "A");
                double[][] addB = inputMatrix(scanner, "B");
                if (addA.length != addB.length || addA[0].length != addB[0].length) {
                    IO.println("Error: Matrices must have the exact same dimensions for addition.");
                } else {
                    double[][] sum = addMatrices(addA, addB);
                    IO.println("Resulting Matrix:");
                    printMatrix(sum);
                }
                break;

            case 2:
                IO.println("\n--- Matrix Subtraction ---");
                double[][] subA = inputMatrix(scanner, "A");
                double[][] subB = inputMatrix(scanner, "B");
                if (subA.length != subB.length || subA[0].length != subB[0].length) {
                    IO.println("Error: Matrices must have the exact same dimensions for subtraction.");
                } else {
                    double[][] diff = subtractMatrices(subA, subB);
                    IO.println("Resulting Matrix:");
                    printMatrix(diff);
                }
                break;

            case 3:
                IO.println("\n--- Matrix Multiplication ---");
                double[][] mulA = inputMatrix(scanner, "A");
                double[][] mulB = inputMatrix(scanner, "B");
                if (mulA[0].length != mulB.length) {
                    IO.println("Error: Columns of Matrix A must equal Rows of Matrix B for multiplication.");
                } else {
                    double[][] product = multiplyMatrices(mulA, mulB);
                    IO.println("Resulting Matrix:");
                    printMatrix(product);
                }
                break;

            case 4:
                IO.println("\n--- Matrix Transpose ---");
                double[][] transA = inputMatrix(scanner, "to Transpose");
                double[][] transposed = transposeMatrix(transA);
                IO.println("Transposed Matrix:");
                printMatrix(transposed);
                break;

            case 5:
                IO.println("\n--- [Bonus] 3D Tensor Addition ---");
                IO.println("A 3D Tensor has Depth, Rows, and Columns.");
                IO.print("Enter Depth (number of matrices): ");
                int depth = scanner.nextInt();
                IO.print("Enter Rows: ");
                int rows = scanner.nextInt();
                IO.print("Enter Columns: ");
                int cols = scanner.nextInt();

                IO.println("\nEntering values for 3D Tensor A:");
                double[][][] tensorA = inputTensor3D(scanner, depth, rows, cols);
                IO.println("\nEntering values for 3D Tensor B:");
                double[][][] tensorB = inputTensor3D(scanner, depth, rows, cols);

                double[][][] tensorSum = addTensors3D(tensorA, tensorB);
                IO.println("\nResulting 3D Tensor:");
                printTensor3D(tensorSum);
                break;

            case 0:
                IO.println("Exiting... Have a great day!");
                break;

            default:
                IO.println("Invalid option. Please choose a number between 0 and 5.");
        }
    }
    scanner.close();
}

private static double[][] addMatrices(double[][] a, double[][] b) {
    int rows = a.length;
    int cols = a[0].length;
    double[][] result = new double[rows][cols];
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            result[i][j] = a[i][j] + b[i][j];
        }
    }
    return result;
}

private static double[][] subtractMatrices(double[][] a, double[][] b) {
    int rows = a.length;
    int cols = a[0].length;
    double[][] result = new double[rows][cols];
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            result[i][j] = a[i][j] - b[i][j];
        }
    }
    return result;
}

private static double[][] multiplyMatrices(double[][] a, double[][] b) {
    int rowsA = a.length;
    int colsA = a[0].length;
    int colsB = b[0].length;
    double[][] result = new double[rowsA][colsB];

    for (int i = 0; i < rowsA; i++) {
        for (int j = 0; j < colsB; j++) {
            for (int k = 0; k < colsA; k++) {
                result[i][j] += a[i][k] * b[k][j];
            }
        }
    }
    return result;
}

private static double[][] transposeMatrix(double[][] matrix) {
    int rows = matrix.length;
    int cols = matrix[0].length;
    double[][] result = new double[cols][rows];

    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            result[j][i] = matrix[i][j];
        }
    }
    return result;
}

private static double[][][] addTensors3D(double[][][] a, double[][][] b) {
    int depth = a.length;
    int rows = a[0].length;
    int cols = a[0][0].length;
    double[][][] result = new double[depth][rows][cols];

    for (int d = 0; d < depth; d++) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[d][i][j] = a[d][i][j] + b[d][i][j];
            }
        }
    }
    return result;
}

private static double[][] inputMatrix(Scanner scanner, String name) {
    IO.println("Defining Matrix " + name + ":");
    IO.print("Enter number of rows: ");
    int rows = scanner.nextInt();
    IO.print("Enter number of columns: ");
    int cols = scanner.nextInt();

    double[][] matrix = new double[rows][cols];
    IO.println("Enter the elements for a " + rows + "x" + cols + " matrix (row by row):");
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            matrix[i][j] = scanner.nextDouble();
        }
    }
    return matrix;
}

private static double[][][] inputTensor3D(Scanner scanner, int depth, int rows, int cols) {
    double[][][] tensor = new double[depth][rows][cols];
    for (int d = 0; d < depth; d++) {
        IO.println("Enter values for depth slice " + (d + 1) + ":");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                tensor[d][i][j] = scanner.nextDouble();
            }
        }
    }
    return tensor;
}

private static void printMatrix(double[][] matrix) {
    for (int i = 0; i < matrix.length; i++) {
        IO.print("[ ");
        for (int j = 0; j < matrix[i].length; j++) {
            System.out.printf("%8.2f ", matrix[i][j]);
        }
        IO.println("]");
    }
}

private static void printTensor3D(double[][][] tensor) {
    for (int d = 0; d < tensor.length; d++) {
        IO.println("Depth slice " + (d + 1) + ":");
        printMatrix(tensor[d]);
        if (d < tensor.length - 1) {
            IO.println("  ---");
        }
    }
}