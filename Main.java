package java_mkr2;

public class Main {
    public static void main(String[] args) {
        // 1. Створення Арени (Медіатора)
        Arena arena = new Arena();

        // 2. Створення гравців та підписка на події (Спостерігач)
        Player player1 = new Player("Gamer123");
        Player player2 = new Player("ProKiller");

        arena.registerObserver(player1);
        arena.registerObserver(player2);

        System.out.println("--- Початок гри ---");

        // 3. Створення персонажів через Фабрику (Фабричний метод)
        CharacterFactory factory = new CharacterFactory();

        GameCharacter char1 = factory.createCharacter(CharacterType.WARRIOR, "Конан");
        GameCharacter char2 = factory.createCharacter(CharacterType.MAGE, "Гендальф");
        GameCharacter char3 = factory.createCharacter(CharacterType.ARCHER, "Леголас");

        // 4. Додавання персонажів на Арену (Спрацьовує Спостерігач)
        arena.addCharacter(char1);
        arena.addCharacter(char2);
        arena.addCharacter(char3);

        System.out.println("\n--- Ігровий процес (через Медіатора) ---");

        // 5. Взаємодія персонажів
        // Персонажі не викликають методи один одного напряму, все йде через Арену
        char1.move(10, 20); // Воїн рухається
        char2.attack(char1); // Маг атакує Воїна
        char3.attack(char2); // Лучник атакує Мага
        char1.attack(char2); // Воїн відповідає Магу

    }
}