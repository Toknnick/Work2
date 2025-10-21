import java.sql.*;
import java.util.Scanner;

public class FourthTask extends Task {
    public void start(Scanner scanner) throws SQLException {
        setTaskNumber(4);
        ExporterTable exporterTable = new ExporterTable(this);
        CreatorTable creatorTable = new CreatorTable(this);
        ShowTables showTables = new ShowTables(this);
        Worker worker = new Worker(this);

        boolean loop = true;
        while (loop) {
            System.out.println("1. Вывести все таблицы из базы данных PostgreSQL.\n" +
                    "2. Создать таблицу в базе данных PostgreSQL.\n" +
                    "3. Ввести данные о студенте.\n" +
                    "4. Вывести всю таблицу.\n" +
                    "5. Сохранить результаты в Excel.\n" +
                    "0. Выход");
            String ans = scanner.nextLine();
            switch (ans) {
                case "1":
                    showTables.show(scanner);
                    break;
                case "2":
                    creatorTable.createTableForTask4(scanner);
                    break;
                case "3":
                    worker.saveInfoAboutStudent(scanner);
                    scanner.nextLine();
                    break;
                case "4":
                    getInfo();
                    break;
                case "5":
                    exporterTable.saveAndExportTask(scanner);
                    break;
                case "0":
                    loop = false;
                    break;
                default:
                    System.out.println("Ошибка!");
                    break;
            }
        }
    }

    private void getInfo() {
        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/Java", "postgres", "root")) {
            Statement stmt = conn.createStatement();
            String sqlString = String.format("SELECT id, name, age, salary FROM %s", getTableName());
            ResultSet data = stmt.executeQuery(sqlString);

            while (data.next()) {
                int id = data.getInt("id");
                String name = data.getString("name");
                int age = data.getInt("age");
                int salary = data.getInt("salary");

                System.out.printf("Id: %d, name: %s, age: %d, salary: %d\n",
                        id, name, age, salary);
            }
        } catch (Exception e) {
            System.out.println("Ошибка при работе: " + e);
        }
    }
}