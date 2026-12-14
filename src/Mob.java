public class Mob {
    String name;
    int hp;
    int power;

    public boolean isAlive() {
        return hp > 0;
    }

    public void takeDamage(int amount) {
        hp = hp - amount;
        if (hp < 0) {
            hp = 0;
        }
    }

    public void attack(Mob target) {
        if (isAlive() && target != null) {
            target.takeDamage(power);
        }
    }

    public void heal(int amount) {
        if (amount > 0) {
            hp = hp + amount;
            if (hp > 20) {
                hp = 20;
            }
        }
    }

    public String info() {
        return name + " (hp " + hp + ")";
    }
}