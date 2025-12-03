import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
public class gitPractice {
    public static void main(String[] args) {
        System.out.println("Class Record:------->");
        StudentManagement.classStudents();
    }
}
class StudentManagement{
    private String name;
    private Integer marks;
    StudentManagement(String name, Integer marks){
        this.name = name; this.marks = marks;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Marks: " + marks;
    }

    public static void classStudents(){
        Map<String, StudentManagement> classList = new HashMap<>();
        classList.put("Akash", new StudentManagement("Akash", 47));
        classList.put("Varsha", new StudentManagement("Varsha", 77));
        classList.put("Pratham", new StudentManagement("Pratham", 85));
        classList.put("Binay", new StudentManagement("Binay", 93));
        classList.put("Harshal", new StudentManagement("Harshal", 23));
        classList.put("Kartik", new StudentManagement("Kartik", 88));
        classList.put("Vaishnavi", new StudentManagement("Vaishnavi", 82));
        classList.put("Ravi", new StudentManagement("Ravi", 90));
        Set<Map.Entry<String, StudentManagement>> entries = classList.entrySet();
        for (Map.Entry<String,StudentManagement> entry: entries){
            System.out.println(entry.getValue());
        }
    }
}