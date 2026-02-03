package practice_2;

public class StudentGroup {

    String groupName;
    int studentCount;

    public StudentGroup(String someGroupName, int someStudentCount){
        groupName = someGroupName;
        studentCount = someStudentCount;
    }

    public String getGroupName() {
        return groupName;
    }

    public int getStudentCount() {
        return studentCount;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
    }

    public void printInfo(){
        System.out.println("Инфо о группе: " + getGroupName());
        System.out.println("Количество студентов: " + getStudentCount());
    }
}
