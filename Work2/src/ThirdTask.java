import java.sql.SQLException;
import java.util.Scanner;

public class ThirdTask extends Task{
    public void start(Scanner scanner) throws SQLException {
        taskNumber = 3;
        ExporterTable exporterTable = new ExporterTable(this);
        ArrayPI arrayPI = new ArrayPI(this);
        Sorter sorter = new Sorter(this);
        CreatorTable creatorTable = new CreatorTable(this);
        ShowTables showTables = new ShowTables(this);
        boolean loop = true;

        while (loop) {
            System.out.println("Выберите действие:");
            System.out.println("1. Вывести все таблицы\n"+
                    "2. Создать таблицу\n"+
                    "3. Ввести массив\n"+
                    "4. Отсортировать массив\n"+
                    "5. Сохранить все данные в Excel и вывести на экран\n"+
                    "0.Назад");
            String ans = scanner.nextLine();
            switch (ans){
                case "1":
                    showTables.show(scanner);
                    break;
                case "2":
                    creatorTable.createTableForTask3(scanner);
                    break;
                case "3":
                    arrayPI.getArray(scanner);
                    break;
                case "4":
                    sorter.sortArray();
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
