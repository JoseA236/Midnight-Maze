import java.util.Scanner;

class PacMan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] labyrinth = {
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 },
                { 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1 },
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
        } while (isPlaying[0] == true);

    }

    static void printMap(int[][] labyrinth, int[] pacManPosition) {
        final String[] SPRITES = { "   ", " # ", " . " };
        final String PACMAN = " C ";
        int spriteToPrint;

        for (int row = 0; row < labyrinth.length; row++) {
            for (int column = 0; column < labyrinth[row].length; column++) {
                spriteToPrint = labyrinth[row][column];
                if (isValidPrintingSpace(pacManPosition, row, column)) {
                    System.out.print(PACMAN);
                } else {

                    System.out.print(SPRITES[spriteToPrint]);
                }
            }
            System.out.println();
        }
    }

    static boolean isValidPrintingSpace(int[] pacManPosition, int row, int column) {
        return pacManPosition[0] == row && pacManPosition[1] == column;
    }

    static void pacManMovement(int[] pacManPosition, int[][] labyrinth, boolean[] isPlaying, Scanner scanner) {
        int previousRowPosition = pacManPosition[0];
        int previousColumnPosition = pacManPosition[1];
        int movement = userMovementInput(scanner);

        if (movement == 0) {
            pacManPosition[0]--;
        } else if (movement == 1) {
            pacManPosition[1]--;
        } else if (movement == 2) {
            pacManPosition[0]++;
        } else if (movement == 3) {
            pacManPosition[1]++;
        } else if (movement == 4) {
            isPlaying[0] = false;
        }

        if (labyrinth[pacManPosition[0]][pacManPosition[1]] == 1){
            pacManPosition[0] = previousRowPosition;
            pacManPosition[1] = previousColumnPosition;
        }

        eatPoint(pacManPosition, labyrinth);
    }

    static int userMovementInput(Scanner scanner) {

        System.out.println("WASD for movement. Q for exit");
        String userInput = scanner.nextLine();
        int pacManMovement = 10;

        if (userInput.equalsIgnoreCase("W")) {
            pacManMovement = 0;
        } else if (userInput.equalsIgnoreCase("A")) {
            pacManMovement = 1;
        } else if (userInput.equalsIgnoreCase("S")) {
            pacManMovement = 2;
        } else if (userInput.equalsIgnoreCase("D")) {
            pacManMovement = 3;
        } else if (userInput.equalsIgnoreCase("Q")) {
            pacManMovement = 4;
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
