package de.lubowiecki.patterns.decorator;

public class StrengthDecorator extends HeroDecorator {

    public StrengthDecorator(Hero hero) {
        super(hero);
    }

    @Override
    public void useSpecialForce() {
        super.useSpecialForce();
        System.out.println("StrengthDecorator: Besondere Körperkraft");
    }
}
