import java.sql.*;
import java.util.Scanner;

public class Worker extends Student{
    Task task;
    public Worker(Task taskTemp){
        task = taskTemp;
    }
    private int salary;

    public void saveInfoAboutStudent(Scanner scanner) {
        if(check()) {
            getDataFromUser(scanner);

            try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/Java", "postgres", "root")) {
                Statement stmt = conn.createStatement();
                try {
                    String sql = String.format("INSERT INTO %s (name, age, salary) VALUES (?,  ?, ?)", (task.getTableName()));
                    PreparedStatement pstmt = conn.prepareStatement(sql);
                    pstmt.setString(1, getName());
                    pstmt.setInt(2, getAge());
                    pstmt.setInt(3, salary);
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
    }

    private void getDataFromUser(Scanner scanner){
        while(true){
            try {
                System.out.println("Введите имя: ");
                setName(scanner.nextLine());
                System.out.println("Введите возраст: ");
                setAge(scanner.nextInt());
                System.out.println("Введите зарплату: ");
                salary = scanner.nextInt();
                break;
            }catch (Exception e){
                System.out.println("Ошибка ввода! Пробуйте снова!");
            }
        }
    }

    private void getInfo(Statement stmt) throws SQLException {
        String sqlString = String.format("SELECT id, name, age, salary FROM %s", task.getTableName());
        ResultSet data = stmt.executeQuery(sqlString);

        while (data.next()) {
            if (data.isLast()) {
                int id = data.getInt("id");
                String name = data.getString("name");
                int age = data.getInt("age");
                int salary = data.getInt("salary");

                System.out.printf("Id: %d, name: %s, age: %d, salary: %d\n",
                        id, name, age, salary);
            }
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

abstract class Student{
    private String name;
    private int age;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}
