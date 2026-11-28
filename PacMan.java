class PacMan {
    public static void main(String[] args) {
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
        printMap(labyrinth, pacManPosition);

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
}
