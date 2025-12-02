package nsubba.project.tictactoe;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

public class GameBoard extends GridPane {
    private final Button[][] cells = new Button[3][3];
    private boolean xTurn = true;
    private boolean isGameOver = false;
    private GameListener gameListener;


    public GameBoard() {
        setAlignment(Pos.CENTER);
        setHgap(10);
        setVgap(10);

        initBoard();
    }

    public void setGameListener(GameListener gameListener) {
        this.gameListener = gameListener;
    }

    private void initBoard() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Button btn = new Button(" ");
                btn.setMinSize(80, 80);
                btn.setStyle("-fx-background-color: #e87979; -fx-font-size: 20px");

                int row = r;
                int col = c;

                btn.setOnAction(e -> {
                    markCell(row, col);
                });


                cells[r][c] = btn;
                add(btn, c, r);
            }
        }
    }

    private void disableBoard() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                cells[r][c].setDisable(true);
            }
        }
    }

    private void markCell(int r, int c) {
        if (isGameOver) {
            System.out.println("Game over, cannot make a move");
            return;
        }


        // get the current button
        Button btn = cells[r][c];

        // that button field is already marked
        if (!btn.getText().equals(" ")) {
            return;
        }

        if (xTurn) {
            btn.setText("X");
            btn.setStyle(
                    "-fx-background-color: #e87979;" +
                            "-fx-font-size: 40px;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-family: 'Courier New';" +
                            "-fx-font-weight: bold;"
            );
        } else {
            btn.setText("O");
            btn.setStyle(
                    "-fx-background-color: #e87979;" +
                            "-fx-font-size: 40px;" +
                            "-fx-text-fill: green;" +
                            "-fx-font-family: 'Courier New';" +
                            "-fx-font-weight: bold;"
            );
        }

        checkWinner();
        xTurn = !xTurn;


    }

    private boolean checkLine(String a, String b, String c) {
        return !a.equals(" ") && a.equals(b) && b.equals(c);
    }

    public void reset() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Button btn = cells[r][c];
                btn.setText(" ");
                btn.setDisable(false);
                btn.setStyle("-fx-background-color: #e87979; -fx-font-size: 20px");
            }
        }

        isGameOver = false;
        xTurn = true;
    }

    private boolean isBoxFilled() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (cells[r][c].getText().equals(" ")) {
                    return false;
                }
            }
        }

        return true;
    }

    private void checkWinner() {
        // check rows
        if (checkLine(cells[0][0].getText(), cells[0][1].getText(), cells[0][2].getText())) {
            isGameOver = true;
        }

        if (checkLine(cells[1][0].getText(), cells[1][1].getText(), cells[1][2].getText())) {
            isGameOver = true;
        }

        if (checkLine(cells[2][0].getText(), cells[2][1].getText(), cells[2][2].getText())) {
            isGameOver = true;
        }

        // cols

        if (checkLine(cells[0][0].getText(), cells[1][0].getText(), cells[2][0].getText())) {
            isGameOver = true;
        }

        if (checkLine(cells[0][1].getText(), cells[1][1].getText(), cells[2][1].getText())) {
            isGameOver = true;
        }

        if (checkLine(cells[0][2].getText(), cells[1][2].getText(), cells[2][2].getText())) {
            isGameOver = true;
        }

        // diagonal

        if (checkLine(cells[0][0].getText(), cells[1][1].getText(), cells[2][2].getText())) {
            isGameOver = true;
        }

        if (checkLine(cells[0][2].getText(), cells[1][1].getText(), cells[2][0].getText())) {
            isGameOver = true;
        }


        if (isGameOver) {
            disableBoard();
            String winner = xTurn ? "X" : "O";

            if (gameListener != null) {
                gameListener.onWin(winner);
            }
            return;
        }

        if (isBoxFilled()) {
            isGameOver = true;
            disableBoard();
            if (gameListener != null) {
                gameListener.onDraw();
            }
        }

    }

}
