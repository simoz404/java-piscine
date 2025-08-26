public class WithPickles extends RacletteDecorator {
    private Raclette raclette;

    public WithPickles(Raclette raclette) {
        super(raclette);
    }

    public void RacletteDecorator(Raclette raclette) {
        this.raclette = raclette;
    }
    public int getCalories() {
        return raclette.getCalories();
    }
    public String getIngredients() {
        return raclette.getIngredients();
    }
}