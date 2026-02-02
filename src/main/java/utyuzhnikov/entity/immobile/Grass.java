package utyuzhnikov.entity.immobile;

import utyuzhnikov.Coordinates;
import utyuzhnikov.entity.Entity;

public class Grass extends Entity {
    public Grass(Coordinates coordinates) {
        super(coordinates);
    }

    @Override
    public Entity createNew(Coordinates coordinates) {
        return new Grass(coordinates);
    }
}
