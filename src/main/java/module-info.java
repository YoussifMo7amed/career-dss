module com.cdss {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.swing;
    requires java.sql;
    requires mysql.connector.j;

    opens com.cdss.p0 to javafx.graphics, javafx.fxml;
    opens com.cdss.p1 to javafx.base;
    opens com.cdss.p2 to java.sql;
    opens com.cdss.p3 to javafx.base;
    opens com.cdss.p4 to javafx.fxml, javafx.controls, javafx.graphics;
    opens com.cdss.p5 to javafx.fxml, javafx.base, javafx.graphics;

    exports com.cdss.p0;
    exports com.cdss.p1;
    exports com.cdss.p2;
    exports com.cdss.p3;
    exports com.cdss.p4;
    exports com.cdss.p5;
}
