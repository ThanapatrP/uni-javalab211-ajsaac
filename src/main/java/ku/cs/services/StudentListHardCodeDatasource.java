package ku.cs.services;

import ku.cs.models.StudentList;

public class StudentListHardCodeDatasource implements Datasource<StudentList>{

    @Override //ต้องใส่ @Override
    public StudentList readData() {
        StudentList list = new StudentList();
        list.addNewStudent("6710450001", "Mark");
        list.addNewStudent("6710450002", "Jordan");
        list.addNewStudent("6710450003", "Gabriel");
        list.addNewStudent("6710450004", "Michael");
        list.addNewStudent("6710450005", "Dum");
        list.addNewStudent("6710450006", "First");
        list.addNewStudent("6710450007", "Det");
        list.addNewStudent("6710450008", "DUY");
        list.addNewStudent("6710450009", "Paul");
        list.addNewStudent("6710450010", "Pop Siam");
        list.addNewStudent("6710450011", "Adolf Jumpajeen");
        list.addNewStudent("6710450012", "JJ MEga");
        return list;
    }

    @Override
    public void writeData(StudentList data) {

    }
}
