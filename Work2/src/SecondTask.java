import java.sql.SQLException;
import java.util.Scanner;

public class SecondTask extends Task{
    public void start(Scanner scanner) throws SQLException {
        taskNumber = 2;
        ExporterTable exporterTable = new ExporterTable(this);
        ArrayPI arrayPI = new ArrayPI(this);
        Matrix matrix = new Matrix(this);
        CreatorTable creatorTable = new CreatorTable(this);
        ShowTables showTables = new ShowTables(this);
        boolean loop = true;

        while (loop) {
            System.out.println("Выберите действие:");
            System.out.println("1. Вывести все таблицы\n"+
                    "2. Создать таблицу\n"+
                    "3. Ввести две матрицы\n"+
                    "4. Перемножить 2 последние введенные матрицы, сохранить перемноженную\n"+
                    "5. Сохранить все данные в Excel и вывести на экран\n"+
                    "0.Назад");
            String ans = scanner.nextLine();
            switch (ans){
                case "1":
                    showTables.show(scanner);
                    break;
                case "2":
                    creatorTable.createTableForTask2(scanner);
                    break;
                case "3":
                    arrayPI.getMatricesFromUser(scanner);
                    scanner.nextLine();
                    break;
                case "4":
                    matrix.multiplyMatrices();
                    break;
                case "5":
                    exporterTable.saveAndExportTask(scanner);
                    break;
                case "0":
                    loop = false;
                    break;
                default:
                    System.out.println("Ошибка ввода!");
                    break;
            }
        }
    }
}
