public class WithColdMeats extends RacletteDecorator {
    private Raclette decoratedRaclette;
    public WithColdMeats(Raclette raclette) {
        super(raclette);
        this.decoratedRaclette = raclette;
    }
    public void RacletteDecorator(Raclette raclette) {
        this.decoratedRaclette = raclette;
    }
    @Override
    public int getCalories() {
        return decoratedRaclette.getCalories()+350;
    }
    @Override
    public String getIngredients() {
        return decoratedRaclette.getIngredients()+", charcuterie";
    }
    @Override
    public String toString() {
        return String.format("%s pour %d calories", getIngredients(), getCalories());
    }
}