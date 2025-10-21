import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Sorter {
    private Task task;

    public Sorter(Task tempTask){
        task = tempTask;
    }

    public void sortArray() throws SQLException {
        int[] arr = task.getSharedArray();

        if (arr == null || task.getTableName() == null) {
            System.out.println("Массив не введён или таблица не выбрана. Сначала введите массив с помощью соответствующего пункта меню.");
            return;
        }

        System.out.print("Исходный массив: ");
        printArray(arr);

        bubbleSortAscending(arr);

        System.out.print("Отсортированный массив: ");
        printArray(arr);

        // Обновляем данные в БД
        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/Java", "postgres", "root")) {
            {
                String sql = "INSERT INTO " + task.getTableName() + " (data,type) VALUES (?,?)";
                StringBuilder data = new StringBuilder();

                for (int val : arr){
                    data.append(val).append(" ");
                }

                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, data.toString());
                pstmt.setString(2,"Sorted");
                pstmt.executeUpdate();
            }
        }

        System.out.println("Отсортированный массив сохранён в таблицу " + task.getTableName() + ".");
    }

    private void bubbleSortAscending(int[] arr) {
        int n = arr.length;
        boolean swapped;
        for (int i = 0; i < n -1; i++) {
            swapped = false;
            for (int j = 0; j < n - i -1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int tmp = arr[j];
                    arr[j] = arr[j +1];
                    arr[j +1] = tmp;
                    swapped = true;
                }
            }
            if (!swapped)
                break;
        }
    }

    private void printArray(int[] arr) {
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }
}
