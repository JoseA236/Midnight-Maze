import java.util.Scanner;

class MidnightMaze {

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
    static final int PLAYER_INITIAL_ROW = 1;
    static final int PLAYER_INITIAL_COLUMN = 1;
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

        int[] playerPosition = { PLAYER_INITIAL_ROW, PLAYER_INITIAL_COLUMN };
        int[] ghostPosition = { GHOST_INITIAL_ROW, GHOST_INITIAL_COLUMN };
        boolean[] isPlaying = { true };

        int points = 0;
        int[] remainingLives = { INITIAL_LIVES };
        do {
            displayGameState(labyrinth, playerPosition, ghostPosition, points, remainingLives);
            points += playTurn(labyrinth, playerPosition, ghostPosition, isPlaying, scanner, remainingLives);
            hasPlayerWon(labyrinth, isPlaying);
        } while (isPlaying[0]);

        displayGameResult(labyrinth, playerPosition, ghostPosition, points, remainingLives);
        scanner.close();

    }

    static void printMap(int[][] labyrinth, int[] playerPosition, int[] ghostPosition) {
        final String[] SPRITES = { "   ", " # ", " . " };
        final String PLAYER = " C ";
        final String GHOST = " G ";
        final String COLLISION = " X ";
        int spriteToPrint;

        for (int row = 0; row < labyrinth.length; row++) {
            for (int column = 0; column < labyrinth[row].length; column++) {
                spriteToPrint = labyrinth[row][column];
                if (isCharacterPosition(playerPosition, row, column)
                        && isCharacterPosition(ghostPosition, row, column)) {
                    System.out.print(COLLISION);
                } else if (isCharacterPosition(ghostPosition, row, column)) {
                    System.out.print(GHOST);
                } else if (isCharacterPosition(playerPosition, row, column)) {
                    System.out.print(PLAYER);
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

    static boolean hasPlayerCollided(int[] playerPosition, int[] ghostPosition) {
        return ghostPosition[ROW] == playerPosition[ROW] && ghostPosition[COLUMN] == playerPosition[COLUMN];
    }

    static String userMovementInput(Scanner scanner) {

        System.out.println("WASD for movement. Q for exit");
        String userInput = scanner.nextLine();
        String playerMovement = NOTHING;

        if (userInput.equalsIgnoreCase("W")) {
            playerMovement = UP;
        } else if (userInput.equalsIgnoreCase("A")) {
            playerMovement = LEFT;
        } else if (userInput.equalsIgnoreCase("S")) {
            playerMovement = DOWN;
        } else if (userInput.equalsIgnoreCase("D")) {
            playerMovement = RIGHT;
        } else if (userInput.equalsIgnoreCase("Q")) {
            playerMovement = EXIT;
        }

        return playerMovement;
    }

    static boolean playerMovement(int[] characterPosition, int[][] labyrinth, boolean[] isPlaying, Scanner scanner) {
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

    static int eatPoint(int[] playerPosition, int[][] labyrinth) {
        final int COIN_VALUE = 10;
        if (labyrinth[playerPosition[ROW]][playerPosition[COLUMN]] == 2) {
            labyrinth[playerPosition[ROW]][playerPosition[COLUMN]] = 0;
            return COIN_VALUE;
        }

        return 0;
    }

    static void displayGameState(int[][] labyrinth, int[] playerPosition, int[] ghostPosition, int points,
            int[] remainingLives) {
        clearScreen();
        System.out.println("SCORE: " + points + "                            " + "LIVES: " + remainingLives[0]);
        System.out.println("REMAINING POINTS: " + countAvailableCoins(labyrinth));
        printMap(labyrinth, playerPosition, ghostPosition);
    }

    static int playTurn(int[][] labyrinth, int[] playerPosition, int[] ghostPosition, boolean[] isPlaying,
            Scanner scanner, int[] remainingLives) {
        boolean didPLAYERMove = playerMovement(playerPosition, labyrinth, isPlaying, scanner);
        if (!didPLAYERMove) {
            return 0;
        }
        if (hasPlayerCollided(playerPosition, ghostPosition)) {
            handleCollision(playerPosition, ghostPosition, remainingLives, isPlaying);
            return 0;
        }
        int points = eatPoint(playerPosition, labyrinth);
        ghostMovement(ghostPosition, labyrinth);
        if (hasPlayerCollided(playerPosition, ghostPosition)) {
            handleCollision(playerPosition, ghostPosition, remainingLives, isPlaying);
        }
        return points;

    }

    static void displayGameResult(int[][] labyrinth, int[] playerPosition, int[] ghostPosition, int points,
            int[] remainingLives) {
        displayGameState(labyrinth, playerPosition, ghostPosition, points, remainingLives);

        if (hasPlayerDied(remainingLives)) {
            System.out.println("GAME OVER");
        } else if (countAvailableCoins(labyrinth) == 0) {
            System.out.println("YOU WIN!");
        } else {
            System.out.println("GAME EXITED");
        }
    }

    static void handleCollision(int[] playerPosition, int[] ghostPosition, int[] remainingLives, boolean[] isPlaying) {
        remainingLives[0]--;
        if (!hasPlayerDied(remainingLives)) {
            resetCharacterPosition(playerPosition, PLAYER_INITIAL_ROW, PLAYER_INITIAL_COLUMN);
            resetCharacterPosition(ghostPosition, GHOST_INITIAL_ROW, GHOST_INITIAL_COLUMN);
        } else {
            isPlaying[0] = false;
        }
    }

    static boolean hasPlayerDied(int[] remainingLives) {
        return remainingLives[0] == 0;
    }

    static void resetCharacterPosition(int[] characterPosition, int initialRow, int initialColumn) {
        characterPosition[ROW] = initialRow;
        characterPosition[COLUMN] = initialColumn;
    }

    static int countAvailableCoins(int[][] labyrinth) {
        int availableCoins = 0;
        for (int row = 0; row < labyrinth.length; row++) {
            for (int column = 0; column < labyrinth[row].length; column++) {

                if (labyrinth[row][column] == 2) {
                    availableCoins++;
                }
            }
        }
        return availableCoins;
    }

    static void hasPlayerWon(int[][] labyrinth, boolean[] isPlaying) {
        if (countAvailableCoins(labyrinth)==0) {
            isPlaying[0] = false;
        }
    }
}
