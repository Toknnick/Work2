import java.sql.*;
import java.util.Scanner;

public class StringActions {
    private StringBuffer firstString = new StringBuffer();
    private StringBuffer secondString = new StringBuffer();
    private StringBuffer result;
    private StringBuffer tempString;
    private final Task task;

    public StringActions(Task taskTemp) {
        task = taskTemp;
    }

    public void reverseString(Scanner scanner) {
        chooseString(scanner, "");
        if (!tempString.toString().isEmpty()) {
            result = tempString.reverse();
            insertData();
        }
    }

    public void insertIntoString(Scanner scanner) {
        chooseString(scanner, ", в которую необходимо добавить другю строку");
        if (!tempString.toString().isEmpty()) {
            boolean loop = true;
            int start = 0;

            while (loop) {
                try {
                    System.out.println("Введите индекс, куда вставить одну строку в другую");
                    start = scanner.nextInt();
                    result = new StringBuffer(tempString);

                    if (result.compareTo(firstString) == 0) {
                        result.insert(start, secondString);
                    } else {
                        result.insert(start, firstString);
                    }

                    loop = false;
                    insertData();
                } catch (Exception e) {
                    System.out.println("Ошибка ввода!");
                    System.out.println("Нажмите Enter для продолжения\n0.Назад");
                    scanner.nextLine();
                    String tempStr = scanner.nextLine();
                    if (tempStr.contains("0")) {
                        loop = false;
                    }
                }
            }
        }
    }

    public void getStrings(Scanner scanner, boolean isAction) {
        if (task.getTableName().isEmpty()) {
            System.out.println("Вы не выбрали/создали таблицу!");
        } else {
            result = new StringBuffer();
            System.out.println("Введите первую строку");
            firstString = new StringBuffer(scanner.nextLine());
            System.out.println("Введите вторую строку");
            secondString = new StringBuffer(scanner.nextLine());
            tempString = new StringBuffer();

            if (isAction)
                insertData();
        }
    }

    private void insertData() {
        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/Java", "postgres", "root")) {
            Statement stmt = conn.createStatement();
            try {
                String sql = String.format("INSERT INTO %s (str1, str2, result) VALUES (?,  ?, ?)", (task.getTableName()));
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, firstString.toString());
                pstmt.setString(2, secondString.toString());
                pstmt.setString(3, result.toString());
                pstmt.executeUpdate();
                System.out.println("Данные успешно сохранены");
                getInfo(stmt);
            } catch (Exception e) {
                System.out.println("Ошибка в запросе: " + e);
            }

        } catch (Exception e) {
            System.out.println("Ошибка при работе: " + e);
        }
    }

    private void getInfo(Statement stmt) throws SQLException {
        String sqlString = String.format("SELECT id, str1, str2, result FROM %s", task.getTableName());
        ResultSet data = stmt.executeQuery(sqlString);

        while (data.next()) {
            if (data.isLast()) {
                int id = data.getInt("id");
                String string1 = data.getString("str1");
                String string2 = data.getString("str2");
                String result = data.getString("result");

                System.out.printf("Id: %d, String 1: %s, String 2: %s, Result: %s\n",
                        id, string1, string2, result);
            }
        }
    }

    private void chooseString(Scanner scanner, String text) {
        if (check(scanner)) {
            boolean loop = true;
            while (loop) {
                System.out.printf("Введите номер строки%s:\n0.Назад\n", text);
                int ans = scanner.nextInt();

                switch (ans) {
                    case 1:
                        tempString = new StringBuffer(firstString);
                        loop = false;
                        break;
                    case 2:
                        tempString = new StringBuffer(secondString);
                        loop = false;
                        break;
                    case 0:
                        tempString = new StringBuffer();
                        loop = false;
                        break;
                    default:
                        System.out.println("Ошибка Ввода!");
                }
            }
        }
    }

    private boolean check(Scanner scanner) {
        if (task.getTableName().isEmpty()) {
            System.out.println("Вы не выбрали/создали таблицу!");
            return false;
        }
        if (firstString.isEmpty() || secondString.isEmpty()) {
            System.out.println("Нет строк! Введите новые!");
            getStrings(scanner, false);
            return true;
        }

        return true;
    }
}
