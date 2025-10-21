import java.sql.*;

public final class Matrix {
    private final Task task;

    public Matrix(Task tempTask) {
        task = tempTask;
    }

    public void multiplyMatrices() {
        if (check()) {
            try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/Java", "postgres", "root")) {
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM " + task.getTableName());
                int[][] m1 = null, m2 = null;
                int count = 0;
                while (rs.next()) {
                    String name = rs.getString("matrix_name");
                    if (!name.equals("ResultMatrix")) {
                        String data = rs.getString("matrix_data");
                        int[][] matrix = parseMatrix(data);
                        if (count == 0) {
                            count++;
                            m1 = matrix;
                        } else {
                            count = 0;
                            m2 = matrix;
                        }
                    }
                }

                if (m1[0].length != m2.length) {
                    System.out.println("Невозможно перемножить матрицы (не совпадают размеры).");
                    return;
                }

                int[][] result = new int[m1.length][m2[0].length];
                for (int i = 0; i < m1.length; i++)
                    for (int j = 0; j < m2[0].length; j++)
                        for (int k = 0; k < m1[0].length; k++)
                            result[i][j] += m1[i][k] * m2[k][j];

                saveMatrix(conn, "ResultMatrix", result);
                System.out.println("Результат умножения матриц:");
                printMatrix(result);

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    private int[][] parseMatrix(String data) {
        String[] rows = data.split(";");
        int[][] matrix = new int[rows.length][];
        for (int i = 0; i < rows.length; i++) {
            String[] vals = rows[i].split(",");
            matrix[i] = new int[vals.length];
            for (int j = 0; j < vals.length; j++)
                matrix[i][j] = Integer.parseInt(vals[j]);
        }
        return matrix;
    }

    private void saveMatrix(Connection conn, String name, int[][] matrix) throws SQLException {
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

    private void printMatrix(int[][] matrix) {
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
