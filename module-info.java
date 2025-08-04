module com.mean2b.meant2b {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.mean2b.meant2b to javafx.fxml;
    exports com.mean2b.meant2b;
}
