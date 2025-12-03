package src.domain.factories;

import src.domain.models.*;
import src.utilities.ConsoleUI;

public class CustomBarista extends BaristaCreator {
    @Override
    protected Coffee createCoffee(DrinkType type, ConsoleUI ui) {
        if (type != DrinkType.CUSTOM) {
            throw new IllegalArgumentException("CustomBarista makes only CUSTOM");
        }

        Intensity intensity = ui.askIntensity();
        boolean addMilk = ui.askYesNo("Milk?");
        MilkType milkType = addMilk ? ui.askMilkType() : null;
        SyrupType syrup = ui.askSyrupTypeOrNull();
        boolean addPumpkinSpice = ui.askYesNo("Pumpkin spice?");

        return CustomCoffee.builder()
                .intensity(intensity)
                .withMilk(addMilk)
                .milkType(milkType)
                .syrup(syrup)
                .pumpkinSpice(addPumpkinSpice)
                .build();
    }
}