module com.cgvsu.rasterizationfxapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.dupaRecords.rasterizationfxapp to javafx.fxml;
    exports org.dupaRecords.rasterizationfxapp;
}