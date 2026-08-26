package by.kiryl.logistics.state.impl;

import by.kiryl.logistics.entity.Truck;
import by.kiryl.logistics.state.TruckState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class InTerminalState implements TruckState {
  private static final Logger logger = LogManager.getLogger(InTerminalState.class);

  @Override
  public TruckState next() {
    return new DepartedState();
  }

  @Override
  public void handle(Truck truck) {
    logger.info(
        "Truck {} | isPerishable={}", Thread.currentThread().getName(), truck.getIsPerishable());
  }

  @Override
  public String getName() {
    return "IN_TERMINAL";
  }
}
