package utyuzhnikov.action;

import utyuzhnikov.Map;
import utyuzhnikov.entity.Entity;

import java.lang.reflect.InvocationTargetException;

public abstract class Action {
    public abstract void perform(Map map, Class<? extends Entity> targetClass)
            throws NoSuchMethodException, InvocationTargetException,
            InstantiationException, IllegalAccessException;
}
