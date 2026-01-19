package java_mkr2;

abstract class GameCharacter {
    protected String name;
    protected int health;
    protected int attackPower;
    protected int x, y;
    protected GameMediator mediator;

    public GameCharacter(String name, int health, int attackPower) {
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
        this.x = 0;
        this.y = 0;
    }

    public void setMediator(GameMediator mediator) {
        this.mediator = mediator;
    }

    // Взаємодія через медіатора
    public void attack(GameCharacter target) {
        if (mediator != null) {
            mediator.sendAttack(this, target);
        }
    }

    public void move(int x, int y) {
        if (mediator != null) {
            mediator.moveCharacter(this, x, y);
        }
        this.x = x;
        this.y = y;
    }

    public void receiveDamage(int dmg) {
        this.health -= dmg;
        System.out.println("-> " + this.name + " отримав " + dmg + " шкоди. Залишилось здоров'я: " + this.health);
        if (this.health <= 0) {
            System.out.println("-> " + this.name + " загинув.");
        }
    }

    // Геттери
    public String getName() { return name; }
    public int getAttackPower() { return attackPower; }
    public int getX() { return x; }
    public int getY() { return y; }
}