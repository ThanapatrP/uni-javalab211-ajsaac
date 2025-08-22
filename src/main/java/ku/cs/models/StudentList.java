package ku.cs.models;

import java.util.ArrayList;
// java.lang ไม่ได้เป็น default import

public class StudentList {
    private ArrayList<Student> students;//ตั้งได้หลายแบบ <collectTypeName><TypeOfList> ex. studentArrayList
                                // <collectTypeName with s> ex. students
    public StudentList(){
        students = new ArrayList<Student>();
    }

    public void addNewStudent(String id, String name){
        //Data cleaning process
        id = id.trim();
        name = name.trim();

        if (!id.equals("") && !name.equals("")){
            Student exist = findStudentById(id);
            if(exist == null){
                students.add(new Student(id, name));
            }
        }
    }

    public void addNewStudent(String id, String name, double score){
        //Data cleaning process
        id = id.trim();
        name = name.trim();

        if (!id.equals("") && !name.equals("")){
            Student exist = findStudentById(id);
            if(exist == null){
                students.add(new Student(id, name, score));
            }
        }
    }

    public Student findStudentById(String id){
        for (Student s : students){ //for i in ...
            if (s.isId(id)){ // if (student.getId().equal(id)) {...} ->>> เหมือนกัน แต่ไม่ได้คะแนน !!!
                return s;
            }
        }

        return null;
    }

    public void giveScoreToId(String id, double score){
        Student exist = findStudentById(id);
        if (exist != null){
            exist.addScore(score); //exist.setScore(exist.getScore() + score) ->>> ไม่เหมือนกัน + ไม่ได้คะแนน !!!
        }
    }

    public String viewGradeOfId(String id) {
        Student exist = findStudentById(id);
        if (exist != null) {
            return exist.getGrade();
            // return exist.getScore >= 90 ? "A" : exist.getScore() >= 80 ? ...... ->>> ไม่ได้คะแนน !!!
        }
        return null;
    }

    public StudentList filterById(String id){
        StudentList filteredList = new StudentList();

        for(Student s : students){
            if (s.isIdContains(id)){
                filteredList.students.add(s);
            }
        }

        return filteredList;
    }

    public StudentList filterByName(String name){
        StudentList filteredList = new StudentList();

        for(Student s : students){
            if (s.isNameContains(name)){
                filteredList.students.add(s);
            }
        }

        return filteredList;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }
}
