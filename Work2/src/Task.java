import java.sql.SQLException;
import java.util.Scanner;

public class Task {
    private String tableName = "";
    protected int taskNumber;
    protected int[] sharedArray;

    public void start(Scanner scanner)  throws SQLException {}

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public int getTaskNumber() {
        return taskNumber;
    }

    public void setTaskNumber(int taskNumber) {
        this.taskNumber = taskNumber;
    }

    public int[] getSharedArray(){
        return sharedArray;
    }

    public void setSharedArray(int[] array){
        sharedArray = array;
    }

}
