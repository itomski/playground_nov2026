package de.lubowiecki.patterns.decorator;

public abstract class HeroDecorator implements Hero {

    protected Hero hero;

    public HeroDecorator(Hero hero) {
        this.hero = hero;
    }

    @Override
    public void useSpecialForce() {
        hero.useSpecialForce();
    }
}
