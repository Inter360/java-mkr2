package java_mkr2;

class CharacterFactory {
    public GameCharacter createCharacter(CharacterType type, String name) {
        switch (type) {
            case WARRIOR:
                return new Warrior(name);
            case MAGE:
                return new Mage(name);
            case ARCHER:
                return new Archer(name);
            default:
                throw new IllegalArgumentException("Невідомий тип персонажа");
        }
    }
}