//JAVA OOP CEP PROJECT
//2026(S)-CYS-40


public class Ghost {

    private String name;
    private int row;
    private int col;
    private int startRow;
    private int startCol;

    public Ghost(String name, int row, int col) {
        this.name = name;
        this.row = row;
        this.col = col;
        this.startRow = row;
        this.startCol = col;
    }

    public String getName() {
        return name;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public void resetPosition() {
        row = startRow;
        col = startCol;
    }

    // Moves the ghost one step. It needs the board (for walls)
    // and Pacman (to know where to chase).
    public void move(GameBoard board, Pacman pacman) {
        // direction 0 = up, 1 = down, 2 = left, 3 = right
        int[] dRows = {-1, 1, 0, 0};
        int[] dCols = {0, 0, -1, 1};

        int dir;

        if (Math.random() < 0.6) {
            // 60% of the time: go towards Pacman
            int rowDiff = pacman.getRow() - row;
            int colDiff = pacman.getCol() - col;

            if (Math.abs(rowDiff) > Math.abs(colDiff)) {
                if (rowDiff < 0) {
                    dir = 0;
                } else {
                    dir = 1;
                }
            } else {
                if (colDiff < 0) {
                    dir = 2;
                } else {
                    dir = 3;
                }
            }
        } else {
            // otherwise pick any direction
            dir = (int) (Math.random() * 4);
        }

        int newRow = row + dRows[dir];
        int newCol = col + dCols[dir];

        if (!board.isWall(newRow, newCol)) {
            row = newRow;
            col = newCol;
        } else {
            // hit a wall, try one random direction instead
            dir = (int) (Math.random() * 4);
            newRow = row + dRows[dir];
            newCol = col + dCols[dir];
            if (!board.isWall(newRow, newCol)) {
                row = newRow;
                col = newCol;
            }
        }
    }

    public String toString() {
        return name + " at (" + row + ", " + col + ")";
    }
}
