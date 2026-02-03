class DepartureEvent extends Event {
  private Customer customer;

  public DepartureEvent(double time, Customer customer) {
    super(time);
    this.customer = customer;
  }

  @Override
  public String toString() {
    return super.toString() + String.format(": Customer %d departs", customer.getId());
  }

  @Override
  public Event[] simulate() {
    return new Event[] {};
  }

}
