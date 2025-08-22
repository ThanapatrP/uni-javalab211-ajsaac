package ku.cs.services;

import ku.cs.models.StudentList;

public class StudentHardCodeDatasource {
    public StudentList readData() {
        StudentList list = new StudentList();
        list.addNewStudent("6710400001", "BigMc");
        list.addNewStudent("6710400002", "DoubleCheese");
        list.addNewStudent("6710400003", "Samurai");
        list.addNewStudent("6710400004", "Fourth");
        return list;
    }
}