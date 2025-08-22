package ku.cs.controllers;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.control.Label;
import ku.cs.models.Student;
import ku.cs.models.StudentList;
import ku.cs.services.Datasource;
import ku.cs.services.StudentHardCodeDatasource;
import ku.cs.services.StudentListFileDatasource;
import ku.cs.services.StudentListHardCodeDatasource;

public class StudentListController {
    @FXML private ListView<Student> studentListView; //ชื่อตาม fxid เลย
    @FXML private Label idLabel;
    @FXML private Label nameLabel;
    @FXML private Label scoreLabel;
    @FXML private Label gradeLabel;

    @FXML private TextField giveScoreTextField;
    @FXML private Button giveScoreOkButton;
    @FXML private Label errorLabel;

    private StudentList studentList;
    private Student selectedStudent;

    private Datasource<StudentList> datasource;

    @FXML
    public void initialize(){
        datasource = new StudentListFileDatasource("data", "student-list.csv");
        studentList = datasource.readData(); // เกิด Polymorphism

        showList(studentList);

        studentListView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Student>() {
            @Override
            public void changed(ObservableValue<? extends Student> observable, Student oldValue, Student newValue) {
                if (newValue == null) {
                    clearStudentInfo();
                    selectedStudent = null;
                } else {
                    showStudentInfo(newValue);
                    selectedStudent = newValue;
                }
            }
        });
    }

    private void showList(StudentList studentList){
        studentListView.getItems().clear();
        studentListView.getItems().addAll((studentList.getStudents()));
    }

    private void clearStudentInfo(){
        idLabel.setText("");
        nameLabel.setText("");
        scoreLabel.setText("");
        gradeLabel.setText("");
    }

    private void showStudentInfo(Student student){
        idLabel.setText(student.getId());
        nameLabel.setText(student.getName());
        scoreLabel.setText(String.format("%.2f", student.getScore()));
        gradeLabel.setText(student.getGrade());
    }

    @FXML
    public void onGiveScoreButtonClick() {
        if (selectedStudent != null){

            String scoreText = giveScoreTextField.getText();
            String errorMessage = "";

            try{
                double score = Double.parseDouble(scoreText);
                selectedStudent.addScore(score);
                showStudentInfo(selectedStudent);
                datasource.writeData(studentList);
            }catch (NumberFormatException e){
                errorMessage = "Please enter a number";
            }finally { //ทำงานทุกครั้ง ไม่ว่าจะเกิด try หรือ catch
                if (errorMessage.equals("")){
                    errorLabel.setText("");
                    giveScoreTextField.clear();
                }else{
                    errorLabel.setText(errorMessage);
                }
            }
        }else{
            errorLabel.setText("Please select a student");
        }
    }
}
