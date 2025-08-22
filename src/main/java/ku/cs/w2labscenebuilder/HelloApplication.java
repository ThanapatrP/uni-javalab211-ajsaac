package ku.cs.w2labscenebuilder;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ku.cs.services.FXComponent;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override //override method "start" from "Application" class
    public void start(Stage stage) throws IOException {
        configRoutes();
        registerComponents();

        FXRouter.bind(this, stage, "Hello 01418211 SWCon");
        FXRouter.goTo("student-grid"); // ตาม routeLabel ใน configRoutes
    }

    private void configRoutes(){
        String viewPath = "ku/cs/views/";
        FXRouter.when("hello", viewPath + "hello-view.fxml");
        FXRouter.when("student-profile", viewPath + "student.fxml");
        FXRouter.when("student-list", viewPath + "student-list.fxml");
        FXRouter.when("student-table", viewPath + "student-table.fxml");
        FXRouter.when("student-score", viewPath + "student-score.fxml");
        FXRouter.when("student-grid", viewPath + "student-grid-view.fxml");
    }

    private void registerComponents(){
        String componentPath = "ku/cs/components/";
        FXComponent.register("student-component", componentPath + "student-component.fxml");
    }

    public static void main(String[] args) {
        launch();
    }
}