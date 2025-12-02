module nsubba.project.mariokartgame.tictactoe {
    requires javafx.controls;
    requires javafx.fxml;


    opens nsubba.project.tictactoe to javafx.fxml;
    exports nsubba.project.tictactoe;
}