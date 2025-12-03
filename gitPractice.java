import java.util.*;
import java.util.stream.Collectors;

public class gitPractice {
    public static void main(String[] args) {
        System.out.println("Class Record:------->");
        StudentManagement.classStudents();
        System.out.println();
        System.out.println("Toppers Students:-------->");
        StudentManagement.topperStudents();
        System.out.println();
        System.out.println("Cultural Participants List:-------->");
        StudentManagement.cultActiveStudents();
        System.out.println();
        System.out.println("Cultural Activity Selection List:------->");
        StudentManagement.cultSelectedStudents();
        System.out.println();
        System.out.println("Cultural Reward List:------>");
        StudentsFinance.StudentsReward();
        System.out.println();
        System.out.println("Studen-Finance meth--StudentsFeespaid()");
    }
}
class StudentManagement{
    private String name;
    private Integer marks;

    public String getName() { return name; }
    public Integer getMarks() { return marks; }

    private static   Map<String, StudentManagement> classList = new HashMap<>();
    StudentManagement(String name, Integer marks){
        this.name = name; this.marks = marks;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Marks: " + marks;
    }

    public static void classStudents(){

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
    public static void topperStudents(){
        classList.values().stream().filter(x -> x.marks > 80).map(StudentManagement::getName)
                .forEach(System.out::println);
    }

    public static ArrayList<String> culturalList = new ArrayList<>();

    public static void cultActiveStudents(){
        culturalList.add("Ravi");
        culturalList.add("Aastha");
        culturalList.add("Pratiksha");
        culturalList.add("Arav");
        culturalList.add("Vinay");
        culturalList.add("Abhimanyu");
        culturalList.add("Ayushi");
        culturalList.add("Ramakant");
        culturalList.add("Dharmaveer");
        culturalList.add("Arambh");
        culturalList.add("Akshita");
        for (String list: culturalList){
            System.out.println(list);
        }
    }
    public static List<String> getSelectedCulturalStudents() {
        return culturalList.stream()
                .filter(x -> x.startsWith("A"))
                .collect(Collectors.toList());
    }
    public static void cultSelectedStudents(){
        culturalList.stream().filter(x -> x.startsWith("A")).collect(Collectors.toList())
                .forEach(System.out::println);
    }
}

class StudentsFinance{
    public static void StudentsReward(){
        List<String> selected = StudentManagement.getSelectedCulturalStudents();
        Map<String,Integer> rewardAmount = new HashMap<>();
        Random r = new Random();
        for (String name: selected){
            rewardAmount.put(name, r.nextInt(1000) + 3000);
        }
        rewardAmount.forEach((k,v) -> System.out.println(k + " :- " + v));
    }
}