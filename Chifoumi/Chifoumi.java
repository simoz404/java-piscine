public class Chifoumi {
    public static ChifoumiAction getActionBeatenBy(ChifoumiAction chifoumiAction) {
        ChifoumiAction res = ChifoumiAction.ROCK;
        switch (chifoumiAction) {
            case ROCK -> res = ChifoumiAction.SCISSOR;
            case PAPER ->  res = ChifoumiAction.ROCK;
            case SCISSOR -> res = ChifoumiAction.PAPER;
        }
        return  res;
    }
}
