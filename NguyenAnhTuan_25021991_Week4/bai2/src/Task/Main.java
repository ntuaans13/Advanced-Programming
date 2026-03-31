package Task;

import Task.model.*;
import Task.behavior.*;

public class Main {
    public static void main(String[] args) {
        Hero hero = new Hero();

        CanSwim swimmer = (CanSwim) hero;
        swimmer.swim();

        CanFight fighter = (CanFight) hero;
        fighter.fight();
    }
}