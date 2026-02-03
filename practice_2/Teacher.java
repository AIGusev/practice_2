package practice_2;

public class Teacher {

    String name;
    String subject;

    public Teacher(String someName, String someSubject){
        name = someName;
        subject = someSubject;
    }

    public String getName() {
        return name;
    }

    public String getSubject() {
        return subject;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void printInfo(){
        System.out.println("Имя учителя: " + getName());
        System.out.println("Предмет: " + getSubject());
    }
}
