package utyuzhnikov.action;

import utyuzhnikov.Map;
import utyuzhnikov.entity.Entity;
import utyuzhnikov.entity.mobile.Creature;

import java.util.List;

public class MoveAction extends Action {

    @Override
    public void perform(Map map, Class<? extends Entity> targetClass) {
        perform(map);
    }

    public void perform(Map map) {
        List<Creature> creaturesOnMap = map.getCreaturesOnMap();

        for (Creature creature : creaturesOnMap) {
            creature.makeMove(map);
        }
    }
}
