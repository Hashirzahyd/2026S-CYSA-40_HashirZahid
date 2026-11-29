//JAVA OOP CEP PROJECT
//2026(S)-CYS-40


public class GameBoard {

    private char[][] grid;      // '#' = wall, ' ' = empty path
    private int rows;
    private int cols;

    private Pacman pacman;
    private Ghost[] ghosts;
    private Food[] foods;

    public GameBoard(String[] layout, Pacman pacman, Ghost[] ghosts, Food[] foods) {
        this.pacman = pacman;
        this.ghosts = ghosts;
        this.foods = foods;

        rows = layout.length;
        cols = layout[0].length();
        grid = new char[rows][cols];

        // copy the layout into the grid: only walls are kept, the rest is path
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (layout[r].charAt(c) == '#') {
                    grid[r][c] = '#';
                } else {
                    grid[r][c] = ' ';
                }
            }
        }
    }

    public boolean isWall(int row, int col) {
        return grid[row][col] == '#';
    }

    // Returns the food at this cell, or null if there is none
    public Food findFood(int row, int col) {
        for (int i = 0; i < foods.length; i++) {
            if (!foods[i].isEaten() && foods[i].getRow() == row && foods[i].getCol() == col) {
                return foods[i];
            }
        }
        return null;
    }

    // Returns the ghost standing on this cell, or null if there is none
    public Ghost getGhostAt(int row, int col) {
        for (int i = 0; i < ghosts.length; i++) {
            if (ghosts[i].getRow() == row && ghosts[i].getCol() == col) {
                return ghosts[i];
            }
        }
        return null;
    }

    public int countFoodLeft() {
        int count = 0;
        for (int i = 0; i < foods.length; i++) {
            if (!foods[i].isEaten()) {
                count++;
            }
        }
        return count;
    }

    // Prints the whole maze in the console
    public void display() {
        for (int r = 0; r < rows; r++) {
            String line = "";
            for (int c = 0; c < cols; c++) {
                char ch;

                if (pacman.getRow() == r && pacman.getCol() == c) {
                    ch = 'P';
                } else if (getGhostAt(r, c) != null) {
                    ch = 'G';
                } else if (grid[r][c] == '#') {
                    ch = '#';
                } else if (findFood(r, c) != null) {
                    ch = '.';
                } else {
                    ch = ' ';
                }

                line = line + ch + " ";   // extra space so the maze looks square
            }
            System.out.println(line);
        }
    }
}
