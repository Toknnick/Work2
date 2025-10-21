import java.sql.SQLException;
import java.util.Scanner;

public class FirstTask extends Task{
    public void start(Scanner scanner) throws SQLException {
        taskNumber = 1;
        StringActions stringActions = new StringActions(this);
        ExporterTable exporterTable = new ExporterTable(this);
        CreatorTable creatorTable = new CreatorTable(this);
        ShowTables showTables = new ShowTables(this);
        boolean loop = true;

        while (loop) {
            System.out.println("Выберите действие:");
            System.out.println("1. Вывести все таблицы\n"+
                        "2. Создать таблицу\n"+
                        "3. Ввести 2 строки\n"+
                        "4. Изменить порядок символов строки на обратный\n"+
                        "5. Добавить одну строку в другую\n"+
                        "6. Сохранить все данные в Excel и вывести на экран\n"+
                        "0.Назад");
            String ans = scanner.nextLine();
            switch (ans){
                case "1":
                    showTables.show(scanner);
                    break;
                case "2":
                    creatorTable.createTableForTask1(scanner);
                    break;
                case "3":
                    stringActions.getStrings(scanner ,false);
                    break;
                case "4":
                    stringActions.reverseString(scanner);
                    scanner.nextLine();
                    break;
                case "5":
                    stringActions.insertIntoString(scanner);
                    scanner.nextLine();
                    break;
                case "6":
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
