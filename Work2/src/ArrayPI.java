import java.sql.*;
import java.util.Scanner;

public class ArrayPI {
    private final Task task;

    public ArrayPI(Task tempTask) {
        task = tempTask;
    }

    public void getArray(Scanner scanner) throws SQLException{
        if (check()) {
            System.out.print("Введите массив чисел через пробел: ");
            String line = scanner.nextLine();
            String[] parts = line.trim().split("\\s+");
            int[] arr = new int[parts.length];

            try {
                for (int i = 0; i < parts.length; i++) {
                    arr[i] = Integer.parseInt(parts[i]);
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введены некорректные числа.");
                return;
            }

            try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/Java", "postgres", "root")) {
                {
                    // Вставляем значения массива
                    String sql = "INSERT INTO " + task.getTableName() + " (data,type) VALUES (?,?)";
                    StringBuilder data = new StringBuilder();
                    for (int val : arr){
                        data.append(val).append(" ");
                    }
                    PreparedStatement pstmt = conn.prepareStatement(sql);
                    pstmt.setString(1, data.toString());
                    pstmt.setString(2,"UnSorted");
                    pstmt.executeUpdate();
                    task.setSharedArray(arr);

                    System.out.println("Массив сохранён в таблицу " + task.getTableName() + ". Элементы: ");
                    System.out.print(data);
                }
            }
        }
    }

    public void getMatricesFromUser(Scanner scanner) {
        if (check()) {
            try {
                System.out.println("Введите размеры первой матрицы (строки столбцы): ");
                int rows1 = scanner.nextInt();
                int cols1 = scanner.nextInt();
                int[][] matrix1 = new int[rows1][cols1];
                System.out.println("Введите элементы первой матрицы:");
                for (int i = 0; i < rows1; i++)
                    for (int j = 0; j < cols1; j++)
                        matrix1[i][j] = scanner.nextInt();

                System.out.println("Введите размеры второй матрицы (строки столбцы): ");
                int rows2 = scanner.nextInt();
                int cols2 = scanner.nextInt();
                int[][] matrix2 = new int[rows2][cols2];
                System.out.println("Введите элементы второй матрицы:");
                for (int i = 0; i < rows2; i++)
                    for (int j = 0; j < cols2; j++)
                        matrix2[i][j] = scanner.nextInt();

                saveMatrix("Matrix1", matrix1);
                saveMatrix("Matrix2", matrix2);

                System.out.println("Матрицы сохранены в базе данных:");
                printMatrix(matrix1);
                printMatrix(matrix2);
            } catch (Exception e) {
                System.out.println("Ошибка ввода!");
            }
        }
    }

    private void saveMatrix(String name, int[][] matrix) throws SQLException {
        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/Java", "postgres", "root")) {
            {
                StringBuilder sb = new StringBuilder();
                for (int[] row : matrix) {
                    for (int val : row) sb.append(val).append(",");
                    sb.deleteCharAt(sb.length() - 1);
                    sb.append(";");
                }
                String sql = "INSERT INTO " + task.getTableName() + " (matrix_name, matrix_data) VALUES (?, ?)";
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, name);
                pstmt.setString(2, sb.toString());
                pstmt.executeUpdate();
            }
        }
    }

    private void printMatrix(int[][] matrix) {
        System.out.println("Матрица:");
        for (int[] row : matrix) {
            for (int val : row) System.out.print(val + " ");
            System.out.println();
        }
    }


    private boolean check() {
        if (task.getTableName().isEmpty()) {
            System.out.println("Вы не выбрали/создали таблицу!");
            return false;
        }
        return true;
    }
}
