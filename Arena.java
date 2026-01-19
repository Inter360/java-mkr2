package java_mkr2;

import java.util.ArrayList;
import java.util.List;

class Arena implements GameMediator {
    private List<GameCharacter> characters = new ArrayList<>();
    private List<Observer> players = new ArrayList<>(); // Список підписників (гравців)

    // Методи для патерну Спостерігач
    public void registerObserver(Observer o) {
        players.add(o);
    }

    public void removeObserver(Observer o) {
        players.remove(o);
    }

    public void notifyObservers(String message) {
        for (Observer player : players) {
            player.update(message);
        }
    }

    // Методи патерну Медіатор
    @Override
    public void addCharacter(GameCharacter character) {
        characters.add(character);
        character.setMediator(this); // Прив'язуємо персонажа до арени
        System.out.println("Арена: На поле вийшов " + character.getName() + " (" + character.getClass().getSimpleName() + ")");

        // Сповіщаємо гравців (Спостерігачів) про нову подію
        notifyObservers("Увага! На арені з'явився новий персонаж: " + character.getName());
    }

    @Override
    public void sendAttack(GameCharacter attacker, GameCharacter target) {
        if (characters.contains(attacker) && characters.contains(target)) {
            System.out.println("Арена: " + attacker.getName() + " атакує " + target.getName() + "!");
            target.receiveDamage(attacker.getAttackPower());
        } else {
            System.out.println("Арена: Помилка взаємодії. Персонажі не на арені.");
        }
    }

    @Override
    public void moveCharacter(GameCharacter character, int newX, int newY) {
        System.out.println("Арена: " + character.getName() + " переміщується з ("
                + character.getX() + "," + character.getY() + ") в (" + newX + "," + newY + ").");
    }
}