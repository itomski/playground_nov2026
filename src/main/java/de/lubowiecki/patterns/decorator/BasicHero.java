package de.lubowiecki.patterns.decorator;

public class BasicHero implements Hero{
    @Override
    public void useSpecialForce() {
        System.out.println("Basic Hero: Mut");
    }
}
