class Student{
    private String name;
    private int age;


//getter
public String getName(){
    return name;
}

//setter
public void setName(String name){
    this.name = name;
}

public int getAge(){
    return age;
}
public void setAge(int age){
     if (age > 0 ) {
        this.age = age;
     }
 }
}    

public class Main{
 public static void main (String []args){
    Student s = new Student();
    s.setName("Divya");
    s.setAge(22);
    System.out.println(s.getName() + " " + s.getAge());
 }
}
