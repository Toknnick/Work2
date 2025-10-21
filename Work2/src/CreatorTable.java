import java.sql.*;
import java.util.Scanner;

public class CreatorTable {
    private Task task;

    public CreatorTable(Task taskTemp) {
        task = taskTemp;
    }

    public void createTableForTask1(Scanner scanner) {
        System.out.println("Введите название таблицы:");
        task.setTableName(scanner.nextLine().trim().toLowerCase());

        //Запрос для создания таблицы
        String sqlString = "CREATE TABLE IF NOT EXISTS " + task.getTableName() + " (" +
                "id SERIAL PRIMARY KEY, " +
                "str1 TEXT, " +
                "str2 TEXT, " +
                "result TEXT);";

        createTable(sqlString, scanner);
    }

    public void createTableForTask2(Scanner scanner) {
        System.out.println("Введите название таблицы:");
        task.setTableName(scanner.nextLine().trim().toLowerCase());

        //Запрос для создания таблицы
        String sqlString = "CREATE TABLE IF NOT EXISTS " + task.getTableName() + " (" +
                "id SERIAL PRIMARY KEY, " +
                "matrix_name VARCHAR(50), " +
                "matrix_data TEXT)";

        createTable(sqlString, scanner);
    }

    public void createTableForTask3(Scanner scanner) {
        System.out.println("Введите название таблицы:");
        task.setTableName(scanner.nextLine().trim().toLowerCase());

        String sql = String.format(
                "CREATE TABLE IF NOT EXISTS %s " +
                        "(id SERIAL PRIMARY KEY, " +
                        "data TEXT, " +
                        "type VARCHAR(10))",
                task.getTableName());

        createTable(sql, scanner);
    }

    public void createTableForTask4(Scanner scanner) {
        System.out.println("Введите название таблицы:");
        task.setTableName(scanner.nextLine().trim().toLowerCase());

        //Запрос для создания таблицы
        String sqlString = "CREATE TABLE IF NOT EXISTS " + task.getTableName() + " (" +
                "id SERIAL PRIMARY KEY, " +
                "name TEXT, " +
                "age INT," +
                "salary INT);";

        createTable(sqlString, scanner);
    }

    private void createTable(String sqlString, Scanner scanner) {
        if (checkName())
            try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/Java", "postgres", "root")) {
                String[] tables = getTables(conn);
                for (String table : tables) {
                    if (task.getTableName().equals(table)) {
                        System.out.println("Такая таблица уже существует.");

                        while (true) {
                            System.out.print("1.Создать новую\n0.Назад\n");
                            String ans = scanner.nextLine();

                            if (ans.contains("1")) {
                                task.setTableName("");
                                if (task.getTaskNumber() == 1) {
                                    createTableForTask1(scanner);
                                    break;
                                }
                                if (task.getTaskNumber() == 2) {
                                    createTableForTask2(scanner);
                                    break;
                                }
                                if (task.getTaskNumber() == 3) {
                                    createTableForTask3(scanner);
                                    break;
                                } else {
                                    createTableForTask4(scanner);
                                    break;
                                }
                            } else if (ans.contains("0")) {
                                task.setTableName("");
                                return;
                            } else {
                                System.out.println("Ошибка ввода!");
                            }
                        }
                    }
                }

                Statement stmt = conn.createStatement();
                stmt.executeUpdate(sqlString);
                System.out.println("Таблица '" + task.getTableName() + "' создана.");
                task.start(scanner);
            } catch (Exception e) {
                System.out.println("Неверный ввод названия таблицы");
            }
    }

    private String[] getTables(Connection conn) throws SQLException {
        String sql = "SELECT table_name " +
                "FROM information_schema.tables " +
                "WHERE table_schema='public' " +
                "ORDER BY table_name;";

        String[] names = new String[100];
        int counter = 0;
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            String name = rs.getString("table_name");
            names[counter] = name;
            counter++;
        }

        return names;
    }

    private boolean checkName() {
        if (task.getTableName() == null || task.getTableName().trim().isEmpty()) {
            System.out.println("Название не может быть пустым");
            return false;
        }


        if (task.getTableName().length() > 63) {
            System.out.println("Макс 63 символа!");
            return false;
        }

        for (int i = 0; i < task.getTableName().length(); i++) {
            char c = task.getTableName().charAt(i);
            if (!isValidTableNameChar(c)) {
                System.out.println("Недопустимый символ " + c);
                return false;
            }
        }

        String[] banWords = {"DROP", "DELETE", "INSERT", "UPDATE", "SELECT"};

        for (String word : banWords) {

            if (task.getTableName().toUpperCase().contains(word)) {
                System.out.println("Название таблицы содержит SQL-команды!");
                return false;
            }

        }
        return true;
    }

    private boolean isValidTableNameChar(char c) {
        return Character.isLetterOrDigit(c) | c == '_';
    }
}
