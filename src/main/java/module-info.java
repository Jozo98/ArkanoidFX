module ArkanoidFX {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires com.fasterxml.jackson.databind;
    requires java.desktop;

    opens main to javafx.fxml;
    exports main;
    exports audio;
    opens audio to javafx.fxml;
    exports utility;
    opens utility to javafx.fxml;
    exports entity;
    opens entity to javafx.fxml;
    exports input;
    opens input to javafx.fxml;
}