import java.util.Scanner;

class PacMan {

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

        int[] pacManPosition = { 1, 1 };
        int[] ghostPosition = { 5, 7 };
        boolean[] isPlaying = { true };
        int points = 0;
        do {
            clearScreen();
            System.out.println("SCORE: " + points);
            printMap(labyrinth, pacManPosition, ghostPosition);
            points = points + pacManMovement(pacManPosition, labyrinth, isPlaying, scanner);
        } while (isPlaying[0]);

        System.out.println(points);
        scanner.close();

    }

    static void printMap(int[][] labyrinth, int[] pacManPosition, int[] ghostPosition) {
        final String[] SPRITES = { "   ", " # ", " . " };
        final String PACMAN = " C ";
        final String GHOST = " G ";
        int spriteToPrint;

        for (int row = 0; row < labyrinth.length; row++) {
            for (int column = 0; column < labyrinth[row].length; column++) {
                spriteToPrint = labyrinth[row][column];
                if (isGhostPosition(ghostPosition, row, column)) {
                    System.out.print(GHOST);
                } else if (isPacManPosition(pacManPosition, row, column)) {
                    System.out.print(PACMAN);
                } else {
                    System.out.print(SPRITES[spriteToPrint]);
                }
            }
            System.out.println();
        }
    }

    static final int ROW = 0;
    static final int COLUMN = 1;

    static boolean isPacManPosition(int[] pacManPosition, int row, int column) {
        return pacManPosition[ROW] == row && pacManPosition[COLUMN] == column;
    }

    static boolean isGhostPosition(int[] ghostPosition, int row, int column) {
        return ghostPosition[ROW] == row && ghostPosition[COLUMN] == column;
    }

    static boolean collisionPacManAndGhost(int[] ghostPosition, int[] pacManPosition) {
        return ghostPosition[ROW] == pacManPosition[ROW] && ghostPosition[COLUMN] == pacManPosition[COLUMN];
    }

    static final String UP = "Up";
    static final String LEFT = "Left";
    static final String DOWN = "Down";
    static final String RIGHT = "Right";
    static final String EXIT = "Exit";
    static final String NO_MOVEMENT = "Nothing";

    static int pacManMovement(int[] pacManPosition, int[][] labyrinth, boolean[] isPlaying, Scanner scanner) {
        int previousRowPosition = pacManPosition[ROW];
        int previousColumnPosition = pacManPosition[COLUMN];
        String movement = userMovementInput(scanner);

        if (movement.equals(UP)) {
            pacManPosition[ROW]--;
        } else if (movement.equals(LEFT)) {
            pacManPosition[COLUMN]--;
        } else if (movement.equals(DOWN)) {
            pacManPosition[ROW]++;
        } else if (movement.equals(RIGHT)) {
            pacManPosition[COLUMN]++;
        } else if (movement.equals(EXIT)) {
            isPlaying[0] = false;
        }

        if (labyrinth[pacManPosition[ROW]][pacManPosition[COLUMN]] == 1) {
            pacManPosition[ROW] = previousRowPosition;
            pacManPosition[COLUMN] = previousColumnPosition;
        } else if (pacManPosition[ROW] != previousRowPosition || pacManPosition[COLUMN] != previousColumnPosition) {
            return eatPoint(pacManPosition, labyrinth);
        }

        return 0;
    }

    static String userMovementInput(Scanner scanner) {

        System.out.println("WASD for movement. Q for exit");
        String userInput = scanner.nextLine();
        String pacManMovement = NO_MOVEMENT;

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

    static void clearScreen() {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
    }

    static int eatPoint(int[] pacManPosition, int[][] labyrinth) {
        final int COIN_VALUE = 10;
        int points;
        if (labyrinth[pacManPosition[ROW]][pacManPosition[COLUMN]] == 2) {
            labyrinth[pacManPosition[ROW]][pacManPosition[COLUMN]] = 0;
            points = COIN_VALUE;
        } else {
            points = 0;
        }

        return points;
    }

}
