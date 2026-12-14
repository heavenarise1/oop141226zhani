public class Arena {

    public static void main(String[] args) {
        Mob zombie = new Mob();
        zombie.name = "Zombie";
        zombie.hp = 20;
        zombie.power = 3;

        Mob knight = new Mob();
        knight.name = "Knight";
        knight.hp = 15;
        knight.power = 4;

        System.out.println("Fight: " + zombie.info() + " vs " + knight.info());

        int round = 1;
        while (zombie.isAlive() && knight.isAlive() && round <= 20) {
            knight.attack(zombie);
            zombie.attack(knight);
            System.out.println("Round " + round + ": " + bar(zombie) + "   " + bar(knight));
            round++;
        }

        Mob winner = null;
        if (knight.isAlive() && !zombie.isAlive()) {
            winner = knight;
            System.out.println("Winner: " + knight.name);
        } else if (zombie.isAlive() && !knight.isAlive()) {
            winner = zombie;
            System.out.println("Winner: " + zombie.name);
        } else {
            System.out.println("No winner yet: finish the TODOs in Mob.java");
        }

        if (winner != null) {
            Mob archer = new Mob();
            archer.name = "Archer";
            archer.hp = 16;
            archer.power = 3;

            winner.heal(5);
            System.out.println("Bonus fight: " + winner.info() + " vs " + archer.info());

            int bonusRound = 1;
            while (winner.isAlive() && archer.isAlive() && bonusRound <= 20) {
                winner.attack(archer);
                archer.attack(winner);
                System.out.println("Bonus round " + bonusRound + ": " + bar(winner) + "   " + bar(archer));
                bonusRound++;
            }

            if (winner.isAlive() && !archer.isAlive()) {
                System.out.println("Bonus winner: " + winner.name);
            } else if (archer.isAlive() && !winner.isAlive()) {
                System.out.println("Bonus winner: " + archer.name);
            } else {
                System.out.println("Bonus draw");
            }
        }

        Checks.run();
    }

    static String bar(Mob m) {
        String s = m.name + " ";
        for (int i = 0; i < 20; i++) {
            s = s + (i < m.hp ? "#" : ".");
        }
        return s + " " + m.hp;
    }
}

class Checks {

    static int passed = 0;
    static int failed = 0;

    static void check(String name, boolean ok, String hint) {
        if (ok) {
            passed++;
            System.out.println("  [OK]   " + name);
        } else {
            failed++;
            System.out.println("  [FAIL] " + name + "  ->  " + hint);
        }
    }

    static Mob mob(String name, int hp, int power) {
        Mob m = new Mob();
        m.name = name;
        m.hp = hp;
        m.power = power;
        return m;
    }

    static void run() {
        System.out.println();
        System.out.println("Checks");
        try {
            Mob a = mob("A", 5, 1);
            Mob dead = mob("B", 0, 1);
            check("isAlive", a.isAlive() && !dead.isAlive(), "return hp > 0;");

            Mob t = mob("T", 10, 1);
            t.takeDamage(4);
            check("takeDamage lowers hp", t.hp == 6, "hp = hp - amount;");

            t.takeDamage(50);
            check("hp never goes below 0", t.hp == 0, "if (hp < 0) hp = 0;");

            Mob hitter = mob("H", 10, 3);
            Mob target = mob("T", 10, 1);
            hitter.attack(target);
            check("attack: the target loses the attacker's power", target.hp == 7 && hitter.hp == 10,
                    "target.takeDamage(power);");

            Mob ghost = mob("G", 0, 5);
            Mob victim = mob("V", 10, 1);
            ghost.attack(victim);
            Mob alive = mob("L", 3, 2);
            Mob other = mob("O", 10, 1);
            alive.attack(other);
            check("a dead mob cannot attack, a living one can", victim.hp == 10 && other.hp == 8,
                    "if (isAlive()) { target.takeDamage(power); }");

            check("info", "Zombie (hp 12)".equals(mob("Zombie", 12, 1).info()),
                    "return name + \" (hp \" + hp + \")\";");
        } catch (Exception e) {
            failed++;
            System.out.println("  [FAIL] Mob.java crashed: " + e);
        }
        System.out.println(passed + " passed, " + failed + " failed");
    }
}