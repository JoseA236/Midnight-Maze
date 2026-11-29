import java.util.Scanner;

class PacMan {

    static final String NOTHING = "Nothing";
    static final String UP = "Up";
    static final String DOWN = "Down";
    static final String LEFT = "Left";
    static final String RIGHT = "Right";
    static final String EXIT = "Exit";
    static final String[] DIRECTIONS = { UP, DOWN, LEFT, RIGHT };
    static final int ROW = 0;
    static final int COLUMN = 1;
    static final int INITIAL_LIVES = 3;
    static final int PACMAN_INITIAL_ROW = 1;
    static final int PACMAN_INITIAL_COLUMN = 1;
    static final int GHOST_INITIAL_ROW = 5;
    static final int GHOST_INITIAL_COLUMN = 7;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] labyrinth = {
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 },
                { 1, 0, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1 },
                { 1, 2, 1, 1, 1, 2, 1, 1, 1, 2, 1, 1, 1, 2, 1 },
                { 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1 },
                { 1, 2, 1, 1, 1, 2, 1, 2, 1, 2, 1, 1, 1, 2, 1 },
                { 1, 2, 2, 2, 2, 2, 1, 0, 1, 2, 2, 2, 2, 2, 1 },
                { 1, 2, 1, 1, 1, 2, 1, 2, 1, 2, 1, 1, 1, 2, 1 },
                { 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1 },
                { 1, 2, 1, 1, 1, 2, 1, 1, 1, 2, 1, 1, 1, 2, 1 },
                { 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1 },
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }
        };

        int[] pacManPosition = { PACMAN_INITIAL_ROW, PACMAN_INITIAL_COLUMN };
        int[] ghostPosition = { GHOST_INITIAL_ROW, GHOST_INITIAL_COLUMN };
        boolean[] isPlaying = { true };

        int points = 0;
        int[] remainingLives = { INITIAL_LIVES };
        do {
            displayGameState(labyrinth, pacManPosition, ghostPosition, points, remainingLives);
            points += playTurn(labyrinth, pacManPosition, ghostPosition, isPlaying, scanner, remainingLives);
        } while (isPlaying[0]);

        displayGameResult(labyrinth, pacManPosition, ghostPosition, points, remainingLives);
        scanner.close();

    }

    static void printMap(int[][] labyrinth, int[] pacManPosition, int[] ghostPosition) {
        final String[] SPRITES = { "   ", " # ", " . " };
        final String PACMAN = " C ";
        final String GHOST = " G ";
        final String COLLISION = " X ";
        int spriteToPrint;

        for (int row = 0; row < labyrinth.length; row++) {
            for (int column = 0; column < labyrinth[row].length; column++) {
                spriteToPrint = labyrinth[row][column];
                if (isCharacterPosition(pacManPosition, row, column)
                        && isCharacterPosition(ghostPosition, row, column)) {
                    System.out.print(COLLISION);
                } else if (isCharacterPosition(ghostPosition, row, column)) {
                    System.out.print(GHOST);
                } else if (isCharacterPosition(pacManPosition, row, column)) {
                    System.out.print(PACMAN);
                } else {
                    System.out.print(SPRITES[spriteToPrint]);
                }
            }
            System.out.println();
        }
    }

    static boolean isCharacterPosition(int[] characterPosition, int row, int column) {
        return characterPosition[ROW] == row && characterPosition[COLUMN] == column;
    }

    static boolean hasPacManCollided(int[] pacManPosition, int[] ghostPosition) {
        return ghostPosition[ROW] == pacManPosition[ROW] && ghostPosition[COLUMN] == pacManPosition[COLUMN];
    }

    static String userMovementInput(Scanner scanner) {

        System.out.println("WASD for movement. Q for exit");
        String userInput = scanner.nextLine();
        String pacManMovement = NOTHING;

        if (userInput.equalsIgnoreCase("W")) {
            pacManMovement = UP;
        } else if (userInput.equalsIgnoreCase("A")) {
            pacManMovement = LEFT;
        } else if (userInput.equalsIgnoreCase("S")) {
            pacManMovement = DOWN;
        } else if (userInput.equalsIgnoreCase("D")) {
            pacManMovement = RIGHT;
        } else if (userInput.equalsIgnoreCase("Q")) {
            pacManMovement = EXIT;
        }

        return pacManMovement;
    }

    static boolean pacManMovement(int[] characterPosition, int[][] labyrinth, boolean[] isPlaying, Scanner scanner) {
        String movement = userMovementInput(scanner);
        if (moveCharacter(characterPosition, labyrinth, movement)) {
            return true;
        } else if (movement.equals(EXIT)) {
            isPlaying[0] = false;
        }
        return false;
    }

    static boolean moveCharacter(int[] characterPosition, int[][] labyrinth, String movement) {
        int previousRowPosition = characterPosition[ROW];
        int previousColumnPosition = characterPosition[COLUMN];

        if (movement.equals(UP)) {
            characterPosition[ROW]--;
        } else if (movement.equals(LEFT)) {
            characterPosition[COLUMN]--;
        } else if (movement.equals(DOWN)) {
            characterPosition[ROW]++;
        } else if (movement.equals(RIGHT)) {
            characterPosition[COLUMN]++;
        }

        if (labyrinth[characterPosition[ROW]][characterPosition[COLUMN]] == 1) {
            characterPosition[ROW] = previousRowPosition;
            characterPosition[COLUMN] = previousColumnPosition;
        } else if (characterPosition[ROW] != previousRowPosition
                || characterPosition[COLUMN] != previousColumnPosition) {
            return true;
        }

        return false;
    }

    static void ghostMovement(int[] ghostPosition, int[][] labyrinth) {

        int randomIndex = (int) (Math.random() * DIRECTIONS.length);

        String movement = DIRECTIONS[randomIndex];

        moveCharacter(ghostPosition, labyrinth, movement);
    }

    static void clearScreen() {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
    }

    static int eatPoint(int[] pacManPosition, int[][] labyrinth) {
        final int COIN_VALUE = 10;
        if (labyrinth[pacManPosition[ROW]][pacManPosition[COLUMN]] == 2) {
            labyrinth[pacManPosition[ROW]][pacManPosition[COLUMN]] = 0;
            return COIN_VALUE;
        }

        return 0;
    }

    static void displayGameState(int[][] labyrinth, int[] pacManPosition, int[] ghostPosition, int points,
            int[] remainingLives) {
        clearScreen();
        System.out.println("SCORE: " + points + "                            " + "LIVES: " + remainingLives[0]);
        printMap(labyrinth, pacManPosition, ghostPosition);
    }

    static int playTurn(int[][] labyrinth, int[] pacManPosition, int[] ghostPosition, boolean[] isPlaying,
            Scanner scanner, int[] remainingLives) {
        boolean didPacManMove = pacManMovement(pacManPosition, labyrinth, isPlaying, scanner);
        if (!didPacManMove) {
            return 0;
        }
        if (hasPacManCollided(pacManPosition, ghostPosition)) {
            collisionLogic(pacManPosition, ghostPosition, remainingLives, isPlaying);
            return 0;
        }
        int points = eatPoint(pacManPosition, labyrinth);
        ghostMovement(ghostPosition, labyrinth);
        if (hasPacManCollided(pacManPosition, ghostPosition)) {
            collisionLogic(pacManPosition, ghostPosition, remainingLives, isPlaying);
        }
        return points;

    }

    static void displayGameResult(int[][] labyrinth, int[] pacManPosition, int[] ghostPosition, int points,
            int[] remainingLives) {
        displayGameState(labyrinth, pacManPosition, ghostPosition, points, remainingLives);
        if (hasPacManCollided(pacManPosition, ghostPosition)) {
            System.out.println("GAME OVER");
        } else {
            System.out.println("GAME EXITED");
        }
    }

    static void collisionLogic(int[] pacManPosition, int[] ghostPosition, int[] remainingLives, boolean[] isPlaying) {
        remainingLives[0]--;
        if (!hasPlayerDied(remainingLives)) {
            resetCharacterPosition(pacManPosition, PACMAN_INITIAL_ROW, PACMAN_INITIAL_COLUMN);
            resetCharacterPosition(ghostPosition, GHOST_INITIAL_ROW, GHOST_INITIAL_COLUMN);
        } else {
            isPlaying[0] = false;
        }
    }
    static boolean hasPlayerDied(int[] remainingLives) {
        if (remainingLives[0] == 0) {
            return true;
        }
        return false;
    }

    static void resetCharacterPosition(int[] characterPosition, int initialRow, int initialColumn) {
        characterPosition[0] = initialRow;
        characterPosition[1] = initialColumn;
    }




}
