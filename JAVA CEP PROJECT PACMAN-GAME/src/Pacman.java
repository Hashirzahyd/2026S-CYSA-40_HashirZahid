//JAVA OOP CEP PROJECT
//2026(S)-CYS-40



public class Pacman {

    // every food gives the same points, so it is final and static
    public static final int FOOD_POINTS = 10;

    private int row;
    private int col;
    private int startRow;    // remembered so we can go back after losing a life
    private int startCol;
    private int score;
    private int lives;

    public Pacman(int row, int col) {
        this.row = row;
        this.col = col;
        this.startRow = row;
        this.startCol = col;
        this.score = 0;
        this.lives = 3;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public int getScore() {
        return score;
    }

    public int getLives() {
        return lives;
    }

    // Move Pacman to a new cell (the game checks for walls before calling this)
    public void moveTo(int newRow, int newCol) {
        row = newRow;
        col = newCol;
    }

    public void addScore(int points) {
        score = score + points;
    }

    public void loseLife() {
        lives--;
    }

    // Put Pacman back at the starting cell
    public void resetPosition() {
        row = startRow;
        col = startCol;
    }

    public String toString() {
        return "Score: " + score + " | Lives: " + lives;
    }
}
