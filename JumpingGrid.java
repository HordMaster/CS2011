import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class JumpingGrid {
    private static boolean walkthru;
    private static int recursionDepth;
    private static Scanner input;

    public static void main(String[] args) {
        input = new Scanner(System.in);

        System.out.println("J U M P I N  G R I D\n");

        System.out.print("Enter grid size between 1 and 10: ");
        int gridSize = input.nextInt();
        if(1 > gridSize || gridSize > 10) {
            System.out.println("Too big! Bye.");
            System.exit(1);
        }

        System.out.print("Enter min and max values from 1 to 9 for filling the grid: ");
        int minValue = input.nextInt();
        int maxValue = input.nextInt();
        if(maxValue < minValue) {
            System.out.println("You're impossible! Bye.");
            System.exit(2);
        } else if (1 > minValue || maxValue > 9){
            System.out.println("Really? Bye.");
            System.exit(3);
        }

        System.out.println("\nHere is your grid:");
        JGrid grid = new JGrid(gridSize, minValue, maxValue);
        grid.display();

        System.out.print("\nEnter the maximum number of jumps: ");
        int maxJumps = input.nextInt();
        if (maxJumps < 1) {
            System.out.println("I'm not even going to try that! Bye.");
            System.exit(4);
        }

        System.out.println("\n---starting search for paths\n");
        findAllPaths(grid, maxJumps);
        System.out.println("\n--- finished searching");

        System.out.print("\nWould you like step-by-step explanations of this result? (Y/N): ");
        char answer = input.next().toUpperCase().charAt(0);
        if (answer == 'Y') {
            walkthru = true;
            System.out.println("\nOK, after every reported step hit ENTER to advance to the next one.");
            System.out.println("If you get tired of recursing, enter any character.");
            input.nextLine();
            input.nextLine();

            findAllPaths(grid, maxJumps);

            System.out.println("\n THE END");

        } else {
            System.out.println("\nSee ya!");
        }

        input.close();
    }


    public static void findAllPaths(JGrid grid, int maxJumps) {
        findPathsAt(grid, new JGCell(0, 0), new ArrayList<JGCell>(), maxJumps);
    }

    private static void findPathsAt(JGrid grid, JGCell cell, List<JGCell> path, int maxJumps) {

        recursionDepth++;

        int r = cell.r;
        int c = cell.c;

        if (walkthru) explainAndWait("exploring " + cell.toString() + "...");

        if (grid.isOutside(cell)) {

            if (walkthru) explainAndWait("<= :o oh no, I'm off the grid!");
            recursionDepth--;
            return;
        }
        if (path.contains(cell)) {
            if (walkthru) explainAndWait("<= & ugh, I've cycled back");
            recursionDepth--;
            return;
        }

        path.add(cell);
        if (walkthru) explainAndWait(";) let me work it: " + pathToString(path));

        if (cell.isEnd(grid.getSize())) {

            if (walkthru) explainAndWait("***oh wow HOME RUN!!! mmm microchips***");
            else displayPath(path);

        } else if (path.size() > maxJumps) {

            if (walkthru) explainAndWait(":( no more jumps left");

        } else {

            int jump = grid.getValueAt(r, c);


            if(walkthru) explainAndWait("^ going up by " + jump
                    + " from " + cell.toString());
            findPathsAt(grid, new JGCell(r - jump, c), path, maxJumps);

            if(walkthru) explainAndWait("> going right by " + jump
                    + " from " + cell.toString());
            findPathsAt(grid, new JGCell(r, c + jump), path, maxJumps);

            if(walkthru) explainAndWait("v going down by " + jump
                    + " from " + cell.toString());
            findPathsAt(grid, new JGCell(r + jump, c), path, maxJumps);

            if(walkthru) explainAndWait("< going left by " + jump
                    + " from " + cell.toString());
            findPathsAt(grid, new JGCell(r, c - jump), path, maxJumps);
        }

        if(walkthru) explainAndWait("<= removing " + cell.toString()
                + " from path and backtracking");
        path.remove(path.size() - 1);

        recursionDepth--;
    }

    private static String pathToString(List<JGCell> path) {

        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (; i < path.size() - 1; i++) {
            sb.append(path.get(i));
            sb.append("-->");
        }
        sb.append(path.get(i));
        return sb.toString();
    }

    private static void displayPath(List<JGCell> path) {

        System.out.println(pathToString(path));
    }

    private static void explainAndWait(String whatIsGoingOn) {

        for (int i=0; i<recursionDepth; i++) {
            System.out.print("   ");
        }
        System.out.print(whatIsGoingOn);

        String command = input.nextLine();

        if (!command.isBlank()) {
            System.out.println("\nYeah, I know: sometimes recursion is slow.");
            System.out.println("(You'll learn more about that in CS 3112)");
            System.out.println("\nGoodbye!");
            System.exit(0);
        }
    }
}
