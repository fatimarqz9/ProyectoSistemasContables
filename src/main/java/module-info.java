module org.example.proyectosistemascontables {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jbcrypt;
    requires javafx.media;


    opens org.example.proyectosistemascontables.modelos to javafx.base;
    opens org.example.proyectosistemascontables to javafx.fxml;
    exports org.example.proyectosistemascontables;
}