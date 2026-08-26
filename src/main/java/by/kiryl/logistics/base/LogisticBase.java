package by.kiryl.logistics.base;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LogisticBase {
  private static final int COUNT_OF_TERMINALS = 2;
  private static final AtomicReference<LogisticBase> singleton = new AtomicReference<>(null);

  private final Lock lock = new ReentrantLock(true);
  private final Condition perishableCondition = lock.newCondition();
  private final Condition normalCondition = lock.newCondition();

  private int freeTerminals = COUNT_OF_TERMINALS;
  private int waitingPerishable = 0;

  private LogisticBase() {}

  public static LogisticBase instance() {
    LogisticBase inst = singleton.get();
    if (inst == null) {
      inst = new LogisticBase();
      if (!singleton.compareAndSet(null, inst)) {
        inst = singleton.get();
      }
    }
    return inst;
  }

  public void occupyTerminal(boolean isPerishable) throws InterruptedException {
    lock.lock();
    try {
      if (isPerishable) {
        waitingPerishable++;
        try {
          while (freeTerminals == 0) {
            perishableCondition.await();
          }
        } finally {
          waitingPerishable--;
        }
      } else {
        while (freeTerminals == 0 || waitingPerishable > 0) {
          normalCondition.await();
        }
      }
      freeTerminals--;
    } finally {
      lock.unlock();
    }
  }

  public void releaseTerminal() {
    lock.lock();
    try {
      freeTerminals++;
      if (waitingPerishable > 0) {
        perishableCondition.signal();
      } else {
        normalCondition.signalAll();
      }
    } finally {
      lock.unlock();
    }
  }
}
