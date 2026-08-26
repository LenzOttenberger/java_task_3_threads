package by.kiryl.logistics.entity;

import java.util.Objects;

public class Truck {
  private boolean isPerishable;

  public Truck(boolean isPerishable) {
    this.isPerishable = isPerishable;
  }

  public boolean getIsPerishable() {
    return this.isPerishable;
  }

  public void setIsPerishable(boolean isPerishable) {
    this.isPerishable = isPerishable;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Truck truck = (Truck) o;
    return isPerishable == truck.isPerishable;
  }

  @Override
  public int hashCode() {
    return Objects.hash(isPerishable);
  }

  @Override
  public String toString() {
    return "Truck{" + "isPerishable=" + isPerishable + '}';
  }
}
