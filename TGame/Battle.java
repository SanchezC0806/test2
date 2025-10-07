package TGame;

import java.util.Scanner;

public class Battle {
    private Characters player1;
    private Characters player2;
    private Scanner scan = new Scanner(System.in);
    private Layout layout = new Layout();
    private int round = 1;

    private String lastAction1 = "";
    private String lastAction2 = "";

    public Battle(Characters p1, Characters p2) {
        this.player1 = p1;
        this.player2 = p2;
    }

    private void displayRoundBanner() {
        System.out.println("*********************************");
        System.out.println("*                               *");
        System.out.println("*                               *");
        System.out.printf ("*           Round %d            *\n", round);
        System.out.println("*                               *");
        System.out.println("*                               *");
        System.out.println("*********************************");
        System.out.println();
    }

    private void displayHealth() {
    System.out.println(player1.getName() + "'s Health: " + player1.getHealth() + "      Shield: " + player1.getShield());
    System.out.println(player2.getName() + "'s Health: " + player2.getHealth() + "      Shield: " + player2.getShield());
    System.out.println("____________________________________________________________________________________________________\n");

    // show last round summary here
    if (round == 1) {
        System.out.println("No actions yet.\n");
    } else {
        if (!lastAction1.isEmpty()) System.out.println(lastAction1);
        if (!lastAction2.isEmpty()) System.out.println(lastAction2);
        System.out.println();
    }
}
    

    private void displaySkills(Characters p1, Characters p2) {
        System.out.println(p1.getName() + "'s Skills:\t\t\t\t" + p2.getName() + "'s Skills:");
        String[] s1 = p1.getSkillNames();
        String[] s2 = p2.getSkillNames();

        for (int i = 0; i < s1.length; i++) {
            String cd1 = (p1.getCooldown(i+1) > 0) ? " (on cooldown " + p1.getCooldown(i+1) + " turn/s)" : "";
            String cd2 = (p2.getCooldown(i+1) > 0) ? " (on cooldown " + p2.getCooldown(i+1) + " turn/s)" : "";

            String left = "[" + (i+1) + "] " + s1[i] + cd1;
            while (left.length() < 60) left += " "; // spacing for alignment
            String right = "[" + (i+1) + "] " + s2[i] + cd2;

            System.out.println(left + right);
        }
        System.out.println("____________________________________________________________________________________________________\n");
    }

    private String executeAction(Characters attacker, Characters defender, int skillNum) {
    if (skillNum == 0) {
        System.out.println("\n" + attacker.getName() + " has exited the battle.");
        System.exit(0);
    }

    attacker.useSkill(skillNum, defender);

    String skillName = attacker.getSkillNames()[skillNum - 1];
    return "used " + skillName + "!";
}



    public void start() {
        System.out.println("\n=== Battle Start! ===");

        while (player1.isAlive() && player2.isAlive()) {
            layout.clearScreen();
            displayRoundBanner();
            displayHealth();
            displaySkills(player1, player2);

            // --- Player 1 turn ---
            System.out.print(player1.getName() + "'s turn. Choose skill (1-4): ");
            int choice1 = scan.nextInt();
            String action1 = executeAction(player1, player2, choice1);

            if (!player2.isAlive()) {
                lastAction1 = player1.getName() + " " + action1;
                break;
            }

            // --- Player 2 turn ---
            String action2;
            if (player2.getName().equals("Computer")) {
                int choice2 = (int)(Math.random() * 4) + 1;
                action2 = executeAction(player2, player1, choice2);
            } else {
                System.out.print(player2.getName() + "'s turn. Choose skill (1-4): ");
                int choice2 = scan.nextInt();
                action2 = executeAction(player2, player1, choice2);
            }

            // store results for next round
            lastAction1 = player1.getName() + " " + action1;
            lastAction2 = player2.getName() + " " + action2;

            round++;
        }

        System.out.println("\n=== Battle Over! ===");
        if (player1.isAlive()) System.out.println(player1.getName() + " wins!");
        else if (player2.isAlive()) System.out.println(player2.getName() + " wins!");
        else System.out.println("Both fighters fell!");
    }
}
