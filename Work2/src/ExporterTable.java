import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.sql.*;
import java.text.DecimalFormat;
import java.util.Scanner;

import java.io.FileOutputStream;
import java.sql.*;
import java.text.DecimalFormat;
import java.util.Scanner;

public class ExporterTable {
    private Task task;

    public ExporterTable(Task taskTemp) {
        task = taskTemp;
    }

    public void saveAndExportTask(Scanner scanner) throws SQLException {
        if (task.getTableName().isEmpty()) {
            System.out.println("Вы не выбрали/создали таблицу!");
            task.start(scanner);
        }
        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/Java", "postgres", "root")) {
            Statement stmt = conn.createStatement();
            String sql = "SELECT * FROM " + task.getTableName();
            ResultSet data = stmt.executeQuery(sql);
            try (Workbook workbook = new XSSFWorkbook()) {
                Sheet sheet = workbook.createSheet("ResultsTask" + task.taskNumber);
                Row header = sheet.createRow(0);

                header.createCell(0).setCellValue(task.getTableName());
                header.createCell(1).setCellValue("ID");

                if (task.taskNumber == 1) {
                    header.createCell(2).setCellValue("FirstString");
                    header.createCell(3).setCellValue("SecondString");
                    header.createCell(4).setCellValue("Result");
                } else if (task.taskNumber == 2){
                    header.createCell(2).setCellValue("Matrix");
                    header.createCell(3).setCellValue("Data");
                } else if (task.taskNumber == 3) {
                    header.createCell(2).setCellValue("Data");
                    header.createCell(3).setCellValue("Type");
                } else {
                    header.createCell(2).setCellValue("Name");
                    header.createCell(3).setCellValue("Age");
                    header.createCell(4).setCellValue("Salary");
                }

                int rowNum = 1;

                while (data.next()) {
                    Row row = sheet.createRow(rowNum++);
                    int id = data.getInt("id");
                    row.createCell(1).setCellValue(id);

                    if (task.taskNumber == 1) {
                        String str1 = data.getString("str1");
                        String str2 = data.getString("str2");
                        String result = data.getString("result");

                        row.createCell(2).setCellValue(str1);
                        row.createCell(3).setCellValue(str2);
                        row.createCell(4).setCellValue(result);

                        if (!result.isEmpty())
                            System.out.printf("Id: %d, String 1: %s, String 2: %s, Result: %s\n",
                                    id, str1, str2, result);
                        else
                            System.out.printf("Id: %d, String 1: %s, String 2: %s\n",
                                    id, str1, str2);
                    } else if (task.taskNumber == 2) {
                        String matrixName = data.getString("matrix_name");
                        String matrixData = data.getString("matrix_data");

                        row.createCell(2).setCellValue(matrixName);
                        row.createCell(3).setCellValue(matrixData);

                        System.out.printf("Id: %d, MatrixName: %s, MatrixData: %s\n", id, matrixName,matrixData);

                    } else if (task.taskNumber == 3) {
                        String numbers = data.getString("data");
                        String type = data.getString("type");
                        row.createCell(2).setCellValue(numbers);
                        row.createCell(3).setCellValue(type);

                        System.out.printf("Id: %d, Data: %s, Type: %s \n",id,numbers,type);
                    } else {
                        String name = data.getString("name");
                        int age = data.getInt("age");
                        int salary = data.getInt("salary");

                        row.createCell(2).setCellValue(name);
                        row.createCell(3).setCellValue(age);
                        row.createCell(4).setCellValue(salary);


                        System.out.printf("Id: %d, name: %s, age: %d, salary: %d\n",
                                id, name, age, salary);
                    }
                }

                saveFile(scanner, workbook, sheet, "Task" + task.taskNumber);
            } catch (Exception e) {
                System.out.println("Ошибка при работе: " + e);
            }
        }
    }

    private void saveFile(Scanner scanner, Workbook workbook, Sheet sheet, String name) {
        int counter = 0;
        boolean loop = true;
        while(loop) {
            System.out.println("\nВведите название файла.\n0.Оставить на " + name);
            String tempName = scanner.nextLine();
            loop = false;

            if (!tempName.equals("0")) {
                name = tempName;
                if (name.length() > 232) {
                    System.out.println("Название файла слишком длинное");
                    loop = true;
                }
                if (name.startsWith("\\")) {
                    System.out.println("Название файла не может начинаться на " + "\\");
                    loop = true;
                }
                if (name.trim().isEmpty()) {
                    System.out.println("Название файла не может быть пустым");
                    loop = true;
                }
                String[] reservedNames = {
                        "CON", "PRN", "AUX", "NUL",
                        "COM1", "COM2", "COM3", "COM4", "COM5", "COM6", "COM7", "COM8", "COM9",
                        "LPT1", "LPT2", "LPT3", "LPT4", "LPT5", "LPT6", "LPT7", "LPT8", "LPT9"
                };
                for (String reserved : reservedNames) {
                    if (name.equals(reserved)) {
                        System.out.println( "Файл не может быть назван: " + reserved);
                        loop = true;
                        break;
                    }
                }
            }
        }
        for (int i = 0; i < 5; i++) {
            sheet.autoSizeColumn(i);
        }

        while (true) {
            String filePath = "";

            if (counter == 0)
                filePath = name + ".xlsx";
            else
                filePath = String.format("%s (%d).xlsx", name, counter);

            try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
                workbook.write(fileOut);
                System.out.println("Файл сохранён в: " + filePath);
                break;
            } catch (Exception e) {
                //System.out.println("Ошибка при работе2: " + e);
                counter++;
            }
        }
    }
}
