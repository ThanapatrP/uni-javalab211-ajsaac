package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML private ImageView sampleImageView;

    @FXML
    public void initialize(){
        Image image = new Image(
//                getClass().getResource("/images/rabbit2.png").toString() // แบบที่ 1
                getClass().getResourceAsStream("/images/rabbit2.png") // แบบที่ 2 - แปลงให้เรีบยร้อย
        );
        sampleImageView.setImage(image);
    }

    @FXML
    protected void onHelloButtonClick() {
        try {
            FXRouter.goTo("student-profile");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}