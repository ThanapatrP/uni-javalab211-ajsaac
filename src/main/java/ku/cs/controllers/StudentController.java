package ku.cs.controllers;

//ku.cs.controllers.StudentController

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label; //ต้อง import เลือก javafx
import ku.cs.models.Student;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class StudentController {
    @FXML
    private Label nameLabel; //private <ชื่อคลาสใน scene> <id>

    @FXML
    private Label idLabel;

    @FXML
    private Label scoreLabel;

    @FXML
    public void initialize() {
        Student student = new Student("6710999999","Mark");
        student.addScore(89.234); //ในส่วนนี้โปรเจคจริง คือการโหลดจาก file

        showStudent(student);
    }

    private void showStudent(Student student){
        nameLabel.setText(student.getName());
        idLabel.setText(student.getId());
        scoreLabel.setText(
                String.format("%.2f", student.getScore())
        );
    }

    @FXML
    protected void onBackButtonClick() {
        try {
            FXRouter.goTo("hello");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
