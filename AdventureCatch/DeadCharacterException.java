public class DeadCharacterException extends Exception {
    private final  Character character;
    public DeadCharacterException(Character c) {
        character = c;
    }

    @Override
    public String getMessage() {
        return String.format("The %s %s is dead.", character.getClass().getName().toLowerCase(), character.getName());
    }
}
