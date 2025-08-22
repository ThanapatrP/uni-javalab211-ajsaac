package ku.cs.controllers;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.beans.value.ObservableValueBase;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import ku.cs.models.Student;
import ku.cs.models.StudentList;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.StudentListFileDatasource;

import java.io.IOException;

public class StudentTableController {
    @FXML private TableView<Student> studentsTableView;

    private Datasource<StudentList> datasource;
    private StudentList studentList;

    @FXML
    public void initialize(){
        datasource = new StudentListFileDatasource("data", "student-list.csv");
        studentList = datasource.readData();

        showTable(studentList);

        studentsTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Student>() {
            @Override
            public void changed(ObservableValue observable, Student oldValue, Student newValue) {
                if (newValue != null) {
                    try {
                        // FXRouter.goTo สามารถส่งข้อมูลไปยังหน้าที่ต้องการได้ โดยกำหนดเป็น parameter ที่สอง
                        FXRouter.goTo("student-score", newValue.getId());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });
    }

    private void showTable(StudentList studentList){
        TableColumn<Student, String> idColumn = new TableColumn<>("รหัสนิสิต");
        TableColumn<Student, String> nameColumn = new TableColumn<>("ชื่อ");
        TableColumn<Student, Double> scoreColumn = new TableColumn<>("คะแนนสะสม");
        TableColumn<Student, Double> gradeColumn = new TableColumn<>("เกรด");

        studentsTableView.getColumns().clear();
        studentsTableView.getColumns().add(idColumn);
        studentsTableView.getColumns().add(nameColumn);
        studentsTableView.getColumns().add(scoreColumn);
        studentsTableView.getColumns().add(gradeColumn);

        idColumn.setCellValueFactory(new PropertyValueFactory<>("id")); //Student.getId();
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name")); //Student.getName();
        scoreColumn.setCellValueFactory(new PropertyValueFactory<>("score")); //Student.score();
        gradeColumn.setCellValueFactory(new PropertyValueFactory<>("grade")); //Student.getGrade();

        // add each data value
        studentsTableView.getItems().clear();
        studentsTableView.getItems().addAll(studentList.getStudents());
    }
}
