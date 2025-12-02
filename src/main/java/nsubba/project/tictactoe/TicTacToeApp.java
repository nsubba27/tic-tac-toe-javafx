package nsubba.project.tictactoe;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.IOException;

public class TicTacToeApp extends Application {
    private int xWins = 0;
    private int oWins = 0;

    @Override
    public void start(Stage stage) throws IOException {


        GameBoard gameBoard = new GameBoard();
        Label winnerLabel = new Label();

        Button xScore = new Button("X: 0");
        Button oScore = new Button("O: 0");

        xScore.setDisable(true);
        oScore.setDisable(true);

        String scoreBtnStyle =
                "-fx-background-color: #5058ec;" +
                "-fx-padding: 10px 20px;" +
                "-fx-font-size: 30px;" +
                "-fx-text-fill: white;";

        xScore.setStyle(
                scoreBtnStyle
        );

        oScore.setStyle(
                scoreBtnStyle
        );

        winnerLabel.setStyle(
                "-fx-font-size: 20px;" +
                        "-fx-font-weight: bold;"
        );

        Button playAgain = new Button("Play Again");
        playAgain.setVisible(false); // hide until game is over
        gameBoard.setGameListener(new GameListener() {
            @Override
            public void onWin(String winner) {
                if (winner.equals("X")) {
                    xWins++;
                } else {
                    oWins++;
                }

                xScore.setText("X: " + xWins);
                oScore.setText("O: " + oWins);

                playAgain.setOnAction(e -> {
                    gameBoard.reset();
                    winnerLabel.setText(" ");
                    playAgain.setVisible(false);
                });

                winnerLabel.setText("Winner: " + winner);
                playAgain.setVisible(true);
            }

            @Override
            public void onDraw() {
                winnerLabel.setText("Draw");
                playAgain.setVisible(true);

                playAgain.setOnAction(e -> {
                    gameBoard.reset();
                    winnerLabel.setText(" ");
                    playAgain.setVisible(false);
                });
            }
        });

        Button reset = new Button("Reset");

        reset.setOnAction(e -> {
            xWins = 0;
            oWins = 0;

            xScore.setText("X: " + 0);
            oScore.setText("O: " + 0);
            gameBoard.reset();
            playAgain.setVisible(false);
        });

        // TOP SECTION

        // right aligned reset button
        HBox resetBar = new HBox(
                reset
        );
        resetBar.setStyle("-fx-padding: 20px 20px;");
        resetBar.setAlignment(Pos.CENTER_RIGHT);

        // center aligned
        HBox scoreBar = new HBox(
                10,
                xScore,
                oScore
        );
        scoreBar.setAlignment(Pos.CENTER);

        // stack vertically inside top region
        VBox topSection = new VBox(5, resetBar, scoreBar);
        topSection.setAlignment(Pos.CENTER);

        // BOTTOM SECTION
        VBox bottomSection = new VBox(10, winnerLabel, playAgain);
        bottomSection.setAlignment(Pos.CENTER);
        bottomSection.setStyle("-fx-padding: 10px;");

        // MAIN LAYOUT

        BorderPane root = new BorderPane();
        root.setTop(topSection);
        root.setCenter(gameBoard);
        root.setBottom(bottomSection);
        root.setStyle(
                "-fx-background-color: aqua;"
        );

        // root.setAlignment(Pos.CENTER);
        Scene scene = new Scene(root, 600, 600);
        stage.setTitle("Tio Tac Toe");
        stage.setScene(scene);
        scene.setFill(Color.AQUA);
        stage.show();

    }
}
