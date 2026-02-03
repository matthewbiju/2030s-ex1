class ServiceEnd extends Event {

  private Customer customer;
  private Bank bank;
  private int counter;
 

  public ServiceEnd(double time, Customer customer, Bank bank, int counter) {
    super(time);
    this.customer = customer;
    this.bank = bank;
    this.counter = counter;
  }

  @Override
  public String toString() {
    return super.toString() +
                String.format(": Customer %d service ends (at Counter %d)",
                    customer.getId(), counter);
  }

  @Override
  public Event[] simulate() {
    bank.CounterFree(counter);
    return new Event[] {new DepartureEvent(this.getTime(), customer)};
  }
}
