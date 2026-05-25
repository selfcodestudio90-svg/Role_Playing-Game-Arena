import java.util.Scanner;
public class RPGArena {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // --- ARRAYS & VARIABLES ---
        int[] playerStats = {100, 15, 3}; // Index 0 = HP, Index 1 = Attack, Index 2 = Potions
        int enemyHP = 80;

        System.out.println("=== WELCOME TO THE RPG ARENA ===");

        // --- GAME LOOP ---
        while (playerStats[0] > 0 && enemyHP > 0) {
            
            System.out.println("\n--- NEW TURN ---");
            System.out.println("Your HP: " + playerStats[0] + " | Enemy HP: " + enemyHP);
            System.out.println("1. Attack\n2. Heal (Potions Left: " + playerStats[2] + ")\n3. Run away\n4. How to Play (Game Guide)");
            
            System.out.print("Choose your action: ");
            int choice = input.nextInt();

            // --- SWITCH-CASE CONTROL FLOW ---
            switch (choice) {
                case 1:
                    System.out.println("-> You slash the enemy!");
                    enemyHP -= playerStats[1]; 
                    break;

                case 2:
                    if (playerStats[2] > 0) {
                        System.out.println("-> You drink a potion! +30 HP.");
                        playerStats[0] += 30; 
                        playerStats[2]--;     
                    } else {
                        System.out.println("-> No potions left! You wasted your turn looking.");
                    }
                    break;

                case 3:
                    System.out.println("-> You fled like a coward! Game Over.");
                    return; 

                case 4:
                    System.out.println("\n================= GAME GUIDE =================");
                    System.out.println("* Attack (1): Deals 15 damage to the enemy.");
                    System.out.println("* Heal (2): Restores 30 HP but costs 1 potion.");
                    System.out.println("* Enemy Turn: After your turn, enemy hits for 12 damage.");
                    System.out.println("* Goal: Reduce enemy HP to 0 before your HP hits 0!");
                    System.out.println("==============================================");
                    continue; 

                default:
                    System.out.println("-> Invalid choice! You stumbled and missed your turn.");
                    break;
            }

            // --- ENEMY TURN ---
            if (enemyHP > 0) {
                int enemyDamage = 12; 
                System.out.println("-> The enemy strikes back for " + enemyDamage + " damage!");
                playerStats[0] -= enemyDamage;
            }
        } 

        // --- FINAL OUTCOME ---
        System.out.println("\n=== BATTLE OVER ===");
        if (playerStats[0] > 0) {
            System.out.println("Victory! You defeated the enemy.");
        } else {
            System.out.println("Defeat! You perished in battle.");
        }
        
        input.close();
    }
}