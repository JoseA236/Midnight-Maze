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
        boolean[] isPlaying = { true };
        do {
            clearScreen();
            printMap(labyrinth, pacManPosition);
            pacManMovement(pacManPosition, labyrinth, isPlaying, scanner);
        } while (isPlaying[0]);

        scanner.close();

    }

    static void printMap(int[][] labyrinth, int[] pacManPosition) {
        final String[] SPRITES = { "   ", " # ", " . " };
        final String PACMAN = " C ";
        int spriteToPrint;

        for (int row = 0; row < labyrinth.length; row++) {
            for (int column = 0; column < labyrinth[row].length; column++) {
                spriteToPrint = labyrinth[row][column];
                if (isPacManPosition(pacManPosition, row, column)) {
                    System.out.print(PACMAN);
                } else {
                    System.out.print(SPRITES[spriteToPrint]);
                }
            }
            System.out.println();
        }
    }

    static boolean isPacManPosition(int[] pacManPosition, int row, int column) {
        return pacManPosition[0] == row && pacManPosition[1] == column;
    }

    static final String UP = "Up";
    static final String LEFT = "Left";
    static final String DOWN = "Down";
    static final String RIGHT = "Right";
    static final String EXIT = "Exit";
    static final String NO_MOVEMENT = "Nothing";

    static void pacManMovement(int[] pacManPosition, int[][] labyrinth, boolean[] isPlaying, Scanner scanner) {
        int previousRowPosition = pacManPosition[0];
        int previousColumnPosition = pacManPosition[1];
        String movement = userMovementInput(scanner);

        if (movement.equals(UP)) {
            pacManPosition[0]--;
        } else if (movement.equals(LEFT)) {
            pacManPosition[1]--;
        } else if (movement.equals(DOWN)) {
            pacManPosition[0]++;
        } else if (movement.equals(RIGHT)) {
            pacManPosition[1]++;
        } else if (movement.equals(EXIT)) {
            isPlaying[0] = false;
        }

        if (labyrinth[pacManPosition[0]][pacManPosition[1]] == 1) {
            pacManPosition[0] = previousRowPosition;
            pacManPosition[1] = previousColumnPosition;
        } else if (pacManPosition[0] != previousRowPosition || pacManPosition[1] != previousColumnPosition) {
            eatPoint(pacManPosition, labyrinth);
        }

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

    static void eatPoint(int[] pacManPosition, int[][] labyrinth) {
        if (labyrinth[pacManPosition[0]][pacManPosition[1]] == 2) {
            labyrinth[pacManPosition[0]][pacManPosition[1]] = 0;
        }
    }

}
