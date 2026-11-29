//JAVA OOP CEP PROJECT
//2026(S)-CYS-40


public class Food {

    private int row;
    private int col;
    private boolean eaten;   // false = still on the board

    public Food(int row, int col) {
        this.row = row;
        this.col = col;
        this.eaten = false;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public boolean isEaten() {
        return eaten;
    }

    // Called when Pacman steps on this food
    public void eat() {
        eaten = true;
    }

    public String toString() {
        return "Food at (" + row + ", " + col + ") eaten = " + eaten;
    }
}
