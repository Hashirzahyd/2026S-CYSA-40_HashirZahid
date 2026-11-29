//JAVA OOP CEP PROJECT
//2026(S)-CYS-40


import java.util.Scanner;

public class sPacmanGame {

    // "Clears" the screen by printing empty lines (works on every terminal)
    public static void clearScreen() {
        for (int i = 0; i < 30; i++) {
            System.out.println();
        }
    }

    // Food goes on every open cell except where Pacman or a ghost starts
    public static boolean isFoodSpot(String[] layout, int r, int c, Pacman pacman, Ghost[] ghosts) {
        if (layout[r].charAt(c) == '#') {
            return false;
        }
        if (pacman.getRow() == r && pacman.getCol() == c) {
            return false;
        }
        for (int i = 0; i < ghosts.length; i++) {
            if (ghosts[i].getRow() == r && ghosts[i].getCol() == c) {
                return false;
            }
        }
        return true;
    }

    // A ghost touched Pacman: lose a life and send everyone back to the start
    public static String handleCatch(Pacman pacman, Ghost[] ghosts, Ghost caughtBy) {
        pacman.loseLife();
        pacman.resetPosition();
        for (int i = 0; i < ghosts.length; i++) {
            ghosts[i].resetPosition();
        }
        return caughtBy.getName() + " caught you! You lost a life.";
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // The maze. # = wall, . = open path
        String[] layout = {
            "###################",
            "#........#........#",
            "#.##.###.#.###.##.#",
            "#.................#",
            "#.##.#.#####.#.##.#",
            "#....#...#...#....#",
            "#.##.#.#####.#.##.#",
            "#.................#",
            "#.##.###.#.###.##.#",
            "#........#........#",
            "###################"
        };

        // Create Pacman and the ghosts
        Pacman pacman = new Pacman(7, 9);
        Ghost[] ghosts = new Ghost[2];
        ghosts[0] = new Ghost("Blinky", 1, 1);
        ghosts[1] = new Ghost("Inky", 9, 17);

        // First count how much food we need, then create the Food objects
        int foodCount = 0;
        for (int r = 0; r < layout.length; r++) {
            for (int c = 0; c < layout[r].length(); c++) {
                if (isFoodSpot(layout, r, c, pacman, ghosts)) {
                    foodCount++;
                }
            }
        }

        Food[] foods = new Food[foodCount];
        int index = 0;
        for (int r = 0; r < layout.length; r++) {
            for (int c = 0; c < layout[r].length(); c++) {
                if (isFoodSpot(layout, r, c, pacman, ghosts)) {
                    foods[index] = new Food(r, c);
                    index++;
                }
            }
        }

        GameBoard board = new GameBoard(layout, pacman, ghosts, foods);

        String state = "RUNNING";
        String message = "Eat all the food and avoid the ghosts!";

        // ---------- game loop ----------
        while (state.equals("RUNNING")) {

            clearScreen();
            System.out.println("===== PACMAN =====");
            board.display();
            System.out.println();
            System.out.println(pacman);
            System.out.println("Food left: " + board.countFoodLeft() + " | State: " + state);
            System.out.println(message);
            message = "";

            System.out.print("Move (W/A/S/D) or Q to quit: ");
            String command = input.nextLine().trim().toUpperCase();

            if (command.equals("Q")) {
                state = "GAME OVER";
                message = "You quit the game.";
                break;
            }

            // work out which way Pacman wants to go
            int dRow = 0;
            int dCol = 0;
            if (command.equals("W")) {
                dRow = -1;
            } else if (command.equals("S")) {
                dRow = 1;
            } else if (command.equals("A")) {
                dCol = -1;
            } else if (command.equals("D")) {
                dCol = 1;
            } else {
                message = "Invalid input! Use W, A, S, D or Q.";
                continue;
            }

            int newRow = pacman.getRow() + dRow;
            int newCol = pacman.getCol() + dCol;

            if (board.isWall(newRow, newCol)) {
                message = "Ouch! That is a wall.";
                continue;
            }

            // move Pacman and eat food if there is any
            pacman.moveTo(newRow, newCol);
            Food food = board.findFood(newRow, newCol);
            if (food != null) {
                food.eat();
                pacman.addScore(Pacman.FOOD_POINTS);
            }

            // did Pacman walk into a ghost?
            Ghost caught = board.getGhostAt(pacman.getRow(), pacman.getCol());
            if (caught != null) {
                message = handleCatch(pacman, ghosts, caught);
            }

            // all food eaten = win
            if (board.countFoodLeft() == 0) {
                state = "WON";
                break;
            }
            if (pacman.getLives() == 0) {
                state = "GAME OVER";
                break;
            }

            // now the ghosts move
            for (int i = 0; i < ghosts.length; i++) {
                ghosts[i].move(board, pacman);
            }

            // did a ghost walk into Pacman?
            caught = board.getGhostAt(pacman.getRow(), pacman.getCol());
            if (caught != null) {
                message = handleCatch(pacman, ghosts, caught);
                if (pacman.getLives() == 0) {
                    state = "GAME OVER";
                }
            }
        }

        // ---------- end of game ----------
        clearScreen();
        System.out.println("===== PACMAN =====");
        board.display();
        System.out.println();
        System.out.println(pacman);
        System.out.println("State: " + state);

        if (state.equals("WON")) {
            System.out.println("Congratulations! You ate all the food!");
        } else {
            if (!message.equals("")) {
                System.out.println(message);
            }
            System.out.println("Game over. Better luck next time!");
        }
        System.out.println("Final score: " + pacman.getScore());

        input.close();
    }
}
