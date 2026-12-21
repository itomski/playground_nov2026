package de.lubowiecki.patterns.decorator;

public class FlyDecorator extends HeroDecorator {

    public FlyDecorator(Hero hero) {
        super(hero);
    }

    @Override
    public void useSpecialForce() {
        super.useSpecialForce();
        System.out.println("Basic Hero: Flugfähigkeit");
    }
}
