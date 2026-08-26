package by.kiryl.logistics.state;

import by.kiryl.logistics.entity.Truck;

public interface TruckState {
    void handle(Truck truck);
    String getName();
    TruckState next();
}
