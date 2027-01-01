module org.example {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires xstream;

    exports org.example;
    exports org.controllers;
    exports org.utils;
    exports org.models;

    opens org.controllers to javafx.fxml;
    opens org.example to javafx.fxml;
    opens org.utils;
}