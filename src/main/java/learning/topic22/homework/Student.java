package learning.topic22.homework;

public class Student {
    private StringBuilder name;
    private int course;
    private double grade;

    //get and set name
    public StringBuilder getName() {
        if(name == null){
            return null;
        }
        return new StringBuilder(name);
    }

    public void setName(StringBuilder name) {
        if(name != null && name.length()>2){
            this.name = new StringBuilder(name);
        }
    }

    //get and set course
    public int getCourse(){
        return course;
    }
    public void setCourse(int course){
        if(course>=1 && course<=4){
            this.course = course;
        }
    }

    //get and set grade
    public double getGrade(){
        return grade;
    }
    public void setGrade(double grade){
        if(grade>=1 && grade <= 10){
            this.grade = grade;
        }
    }

    public void showInfo() {
        // Вывод информации о студенте
        IO.println("Name: " + getName());
        IO.println("Course: " + getCourse());
        IO.println("Grade: " + getGrade());
    }
}

class TestStudent{
    public static void main(String[] args){
        Student s1 = new Student();
        s1.setName(new StringBuilder("Alex"));
        s1.setCourse(2);
        s1.setGrade(8.5);
        s1.showInfo();
    }
}