package src.domain.factories;

import src.domain.models.Coffee;
import src.domain.models.Intensity;
import src.domain.models.MilkType;
import src.domain.models.SyrupType;

public interface ClassicMenuFactory {
    Coffee createCappuccino(Intensity intensity, MilkType milk);
    Coffee createSyrupCappuccino(Intensity intensity, MilkType milk, SyrupType syrup);
}