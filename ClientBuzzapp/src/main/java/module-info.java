module buzztube {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires java.persistence;
    requires org.hibernate.orm.core;
    requires java.naming;
    requires java.sql;
    requires fontawesomefx;

    opens buzztube to javafx.fxml;
    exports buzztube;
  
}
