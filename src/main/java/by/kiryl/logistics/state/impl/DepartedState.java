package by.kiryl.logistics.state.impl;

import by.kiryl.logistics.entity.Truck;
import by.kiryl.logistics.state.TruckState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DepartedState implements TruckState {
  private static final Logger logger = LogManager.getLogger(DepartedState.class);

  @Override
  public void handle(Truck truck) {
    logger.info(
        "Truck {} | isPerishable={}", Thread.currentThread().getName(), truck.getIsPerishable());
  }

  @Override
  public TruckState next() {
    return this;
  }

  @Override
  public String getName() {
    return "DEPARTED";
  }
}
