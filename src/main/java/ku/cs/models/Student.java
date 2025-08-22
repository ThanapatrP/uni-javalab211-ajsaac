package ku.cs.models;

public class Student {
    private String id;
    private String name;
    private double score;
    private String grade;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        score = 0;
        grade = calGrade();
    }

    public Student(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
        this.grade = calGrade();
    }

    public void changeName(String name) {
        if (!name.trim().equals("")) {
            this.name = name.trim();
        }
    }

    public void addScore(double score) {
        if (score > 0) {
            this.score += score;
            this.grade = calGrade();
        }
    }

    // TODO: design grading system for Student
    public String calGrade()
    {
        if (score >= 80){
            return "A";
        }else if (score >= 70){
            return "B";
        }else if (score >= 60){
            return "C";
        }else if (score >= 50){
            return "D";
        }

        return "F";
    }

    public boolean isId(String id) {
        return this.id.equals(id); // '.equal(...)' -> for Object/Reference Type comparison
                                    // interface - Comparable, Comparator ต้องไปเรียน (ใกล้ๆช่วง final)

        // '==' -> for Primitive Type comparison
        // null เปรียบเทียบด้วย '=='
    }

    public boolean isIdContains(String id){
        return this.id.contains(id);
    }

    public boolean isNameContains(String name){
        return this.name.toLowerCase().contains(name.toLowerCase());
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }

    public String getGrade(){ return grade; }

    @Override
    public String toString() {
        return "{" +
                "id: '" + id + '\'' +
                ", name: '" + name + '\'' +
                ", score: " + score +
                '}';
    }
}