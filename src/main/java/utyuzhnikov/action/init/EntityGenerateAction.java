package utyuzhnikov.action.init;

import utyuzhnikov.Coordinates;
import utyuzhnikov.Map;
import utyuzhnikov.action.Action;
import utyuzhnikov.entity.Entity;

import java.lang.reflect.InvocationTargetException;

public class EntityGenerateAction extends Action {
    @Override
    public void perform(Map map, Class<? extends Entity> entityClass) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        double mapSize = map.HEIGHT * map.LENGTH;

        while (map.getNumberOfEntityOnMapByClass(entityClass) < map.getSpawnRateByClass(entityClass) * mapSize) {
            Coordinates coordinates = map.getRandomEmptyCoordinate();
            Entity entity = entityClass.getDeclaredConstructor(Coordinates.class).newInstance(coordinates);
            map.addEntity(coordinates, entity);
            map.increaseCounter(entity);
        }
    }
}



