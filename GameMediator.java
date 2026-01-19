package java_mkr2;

interface GameMediator {
    void sendAttack(GameCharacter attacker, GameCharacter target);
    void moveCharacter(GameCharacter character, int newX, int newY);
    void addCharacter(GameCharacter character);
}