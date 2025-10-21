import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ShowTables {
    private Task task;

    public ShowTables(Task taskTemp) {
        task = taskTemp;
    }

    public void show(Scanner scanner) {
        String sql = "SELECT table_name " + "FROM information_schema.tables " + "WHERE table_schema='public' " + "ORDER BY table_name;";


        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/Java", "postgres", "root")) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            ArrayList<String> namesTask1 = new ArrayList<>();
            ArrayList<String> namesTask2 = new ArrayList<>();
            ArrayList<String> namesTask3 = new ArrayList<>();
            ArrayList<String> namesTask4 = new ArrayList<>();

            while (rs.next()) {
                String name = rs.getString("table_name");

                boolean hasStr1 = hasColumn(conn, name, "str1");
                boolean hasMatrix_name = hasColumn(conn, name, "matrix_name");
                boolean hasType = hasColumn(conn, name, "type");

                if (hasStr1) {
                    namesTask1.add(name);
                } else if (hasMatrix_name) {
                    namesTask2.add(name);
                } else if (hasType) {
                    namesTask3.add(name);
                } else {
                    namesTask4.add(name);
                }

            }
            boolean loop = true;

            if (task.getTaskNumber() == 1) {
                if (namesTask1.isEmpty()) {
                    System.out.println("\nТаблиц для данной части нет!\n");
                    return;
                }
                System.out.println("Список таблиц, доступных для данной части работы:");
                for (int i = 0; i < namesTask1.size(); i++) {
                    System.out.println((i + 1) + ". " + namesTask1.get(i));
                }
            } else if (task.taskNumber == 2) {
                if (namesTask2.isEmpty()) {
                    System.out.println("\nТаблиц для данной части нет!\n");
                    return;
                } else {
                    System.out.println("Список таблиц, доступных для данной части работы:");
                    for (int i = 0; i < namesTask2.size(); i++) {
                        System.out.println((i + 1) + ". " + namesTask2.get(i));
                    }
                }
            } else if (task.taskNumber == 3) {
                if (namesTask3.isEmpty()) {
                    System.out.println("\nТаблиц для данной части нет!\n");
                    return;
                } else {
                    System.out.println("Список таблиц, доступных для данной части работы:");
                    for (int i = 0; i < namesTask3.size(); i++) {
                        System.out.println((i + 1) + ". " + namesTask3.get(i));
                    }
                }
            } else if (task.taskNumber == 4) {
                if (namesTask4.isEmpty()) {
                    System.out.println("\nТаблиц для данной части нет!\n");
                    return;
                } else {
                    System.out.println("Список таблиц, доступных для данной части работы:");
                    for (int i = 0; i < namesTask4.size(); i++) {
                        System.out.println((i + 1) + ". " + namesTask4.get(i));
                    }
                }
            }
            while (loop) {
                loop = choose(scanner, namesTask1, namesTask2, namesTask3, namesTask4);
                scanner.nextLine();
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private boolean choose(Scanner scanner, ArrayList<String> names1, ArrayList<String> names2, ArrayList<String> names3, ArrayList<String> names4) {
        System.out.println("Чтобы выбрать таблицу, введите ее номер\n0.Назад");
        try {
            int ans = scanner.nextInt();

            if (ans == 0) {
                return false;
            }

            ans--;
            if (task.getTaskNumber() == 1) {
                if (ans < names1.size()) {
                    task.setTableName(names1.get(ans));
                } else {
                    System.out.println("Неверный индекс таблицы");
                    return ans > names1.size();
                }
            } else if (task.getTaskNumber() == 2) {
                if (ans < names2.size()) {
                    task.setTableName(names2.get(ans));
                } else {
                    System.out.println("Неверный индекс таблицы");
                    return ans > names2.size();
                }
            } else if (task.getTaskNumber() == 3) {
                if (ans < names3.size()) {
                    task.setTableName(names3.get(ans));
                } else {
                    System.out.println("Неверный индекс таблицы");
                    return ans > names3.size();
                }
            } else {
                if (ans < names4.size()) {
                    task.setTableName(names4.get(ans));
                } else {
                    System.out.println("Неверный индекс таблицы");
                    return ans > names4.size();
                }
            }

            return false;
        } catch (Exception e) {
            System.out.println("Ошибка ввода!");
            return true;
        }
    }

    // Метод для проверки наличия колонки (без try-catch для нормального случая)
    private static boolean hasColumn(Connection conn, String tableName, String columnName) {
        String checkSql = "SELECT COUNT(*) FROM information_schema.columns " + "WHERE table_schema = 'public' AND table_name = ? AND column_name = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(checkSql)) {
            pstmt.setString(1, tableName.toLowerCase()); // PostgreSQL имена в нижнем регистре по умолчанию
            pstmt.setString(2, columnName.toLowerCase());

            try (ResultSet rsCheck = pstmt.executeQuery()) {
                if (rsCheck.next()) {
                    return rsCheck.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("Ошибка проверки колонки '" + columnName + "' в '" + tableName + "': " + e.getMessage());
            // Не прерываем цикл — возвращаем false
        }
        return false;
    }
}
