import java.util.*;

class Student{
    private String id, name;
    private int marks;

    public Student(String id, String name, int marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String getId(){
        return id;
    }

    public int getMarks(){
        return marks;
    }

    public String getRole(){
        return "Undergrad";
    }

    @Override
    public String toString(){
        return id + " - " + name + " - " + marks;
    }
}

class GraduateStudent extends Student{
    private String area;

    public GraduateStudent(String id, String name, int marks, String area){
        super(id, name, marks);
        this.area = area;
    }

    public String getRole(){
        return "Grad (" + area + ")";
    }

}

class HonorStudent extends Student{
    private int bonusMarks;

    public HonorStudent(String id, String name, int marks, int bonusMarks){
        super(id, name, marks);
        this.bonusMarks = bonusMarks;
    }
}

class Repository<T>
{
    private Map<String, T>data = new HashMap<>();
    public void save(String id, T obj) 
    {
        data.put(id, obj);
    }

    public T find(String id) 
    {
        return data.get(id);
    }

    public void delete(String id)
  {
        data.remove(id);
    }

    public Student getTopper(){
        Student topper = null;
        for(T obj : data.values()){
            Student student = (Student) obj;
            if(topper == null || student.getMarks() > topper.getMarks()){
                topper = student;
            }
        }
        return topper;
    }


}

public class Main{
    public static void main(String[] args){
        List<Student> list = new ArrayList<>();
        list.add(new Student("s1", "Brimstone", 75));
        list.add(new Student("s2", "Subham", 90));
        list.add(new Student("s3", "Phoenix", 82));
        list.add(new Student("s4", "Deadlock", 34));

        list.add(new GraduateStudent("G1", "Ansh", 54,"cs" ));

        Repository<Student> repo = new Repository<>();

        for(Student s: list) repo.save(s.getId(), s);
        System.out.println("All: ");
        list.forEach(System.out ::println);

        System.out.println("\nLOOKUP S2: ");
        Student student = repo.find("S2");
        System.out.println(student != null ? student: "not found" );

        Iterator<Student> iterator = list.iterator();

        while (iterator.hasNext()){
            Student student1 = iterator.next();

            if(student1.getMarks() < 80){
                iterator.remove();
                repo.delete(student1.getId());
            }
        }



        System.out.println("\nAFTER REMOVAL: ");
        list.forEach(System.out ::println);

        System.out.println("\nTOPPER:");
        Student topper = repo.getTopper();
        System.out.println(topper != null ? topper : "No students");

    }
}
