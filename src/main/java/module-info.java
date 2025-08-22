module ku.cs {
    requires javafx.controls;
    requires javafx.fxml;


    opens ku.cs.w2labscenebuilder to javafx.fxml;
    exports ku.cs.w2labscenebuilder;
    exports ku.cs.controllers;
    opens ku.cs.controllers to javafx.fxml;

    exports ku.cs.controllers.components;
    opens ku.cs.controllers.components to javafx.fxml;

    exports ku.cs.models;
    opens ku.cs.models to javafx.base;
}