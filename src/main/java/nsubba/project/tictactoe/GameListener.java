package nsubba.project.tictactoe;

public interface GameListener {
    void onWin(String winner);

    void onDraw();
}
