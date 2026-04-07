module dk.sea.d25lazy {
    requires javafx.controls;
    requires javafx.fxml;


    opens dk.sea.d25lazy to javafx.fxml;
    exports dk.sea.d25lazy;
}