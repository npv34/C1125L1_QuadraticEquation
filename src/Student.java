package src;

public class Student {
    public int id;
    public String name;
    public String email;
    public String group;

    public Student(){}

    public Student(int id, String name,
                   String email,
                   String group){
        this.id = id;
        this.name = name;
        this.email = email;
        this.group = group;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getInfo() {
        return "ID: " + id + "\n" +
               "Name: " + name + "\n" +
               "Email: " + email + "\n" +
               "Group: " + group;
    }

    public double getAverageScore(double mathScore,
                                  double physicsScore,
                                  double chemistryScore) {
        double average = (mathScore + physicsScore + chemistryScore) / 3;
        return average;
    }
}
