package by.kiryl.logistics.state.impl;

import by.kiryl.logistics.entity.Truck;
import by.kiryl.logistics.state.TruckState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class QueuedState implements TruckState {
  private static final Logger logger = LogManager.getLogger(QueuedState.class);

  @Override
  public void handle(Truck truck) {
    logger.info(
        "Truck {} | isPerishable={}", Thread.currentThread().getName(), truck.getIsPerishable());
  }

  @Override
  public TruckState next() {
    return new InTerminalState();
  }

  @Override
  public String getName() {
    return "IN_QUEUE";
  }
}
