package java_mkr2;

class Player implements Observer {
    private String nickname;

    public Player(String nickname) {
        this.nickname = nickname;
    }

    @Override
    public void update(String message) {
        System.out.println("[Сповіщення для " + nickname + "]: " + message);
    }
}