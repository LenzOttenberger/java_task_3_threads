package by.kiryl.logistics.thread;

import by.kiryl.logistics.base.LogisticBase;
import by.kiryl.logistics.entity.Truck;
import by.kiryl.logistics.state.impl.QueuedState;
import by.kiryl.logistics.state.TruckState;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

public class TruckThread extends Truck implements Callable<String> {
  private TruckState state;
  private final LogisticBase base;

  public TruckThread(boolean isPerishable, LogisticBase base) {
    super(isPerishable);
    this.base = base;
    this.state = new QueuedState();
  }

  @Override
  public String call() throws InterruptedException {
    state.handle(this);
    state = state.next();

    base.occupyTerminal(getIsPerishable());
    try {
      state.handle(this);
      state = state.next();

      TimeUnit.SECONDS.sleep(2);
    } finally {
      base.releaseTerminal();
    }

    state.handle(this);
    state = state.next();

    return toString();
  }
}
