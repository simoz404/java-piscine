public class WithColdMeats extends RacletteDecorator {
    private Raclette decoratedRaclette;
    public WithColdMeats(Raclette raclette) {
        super(raclette);
    }
    public void RacletteDecorator(Raclette raclette) {
        this.decoratedRaclette = raclette;
    }
    public int getCalories() {
        return decoratedRaclette.getCalories();
    }
    public String getIngredients() {
        return decoratedRaclette.getIngredients();
    }
}