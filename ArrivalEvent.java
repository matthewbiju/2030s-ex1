class ArrivalEvent extends Event {
  private Customer customer;
  private Bank bank;

  public ArrivalEvent(Bank bank, Customer customer, double time) {
    super(time);
    this.bank = bank;
    this.customer = customer;
  }

  @Override
  public String toString() {
    return super.toString() + String.format(": Customer %d arrives", customer.getId());
  }

  @Override
  public Event[] simulate() {
    int counter = bank.NextAvailableCounter();
    if (counter == -1) {
      return new Event[] {new DepartureEvent(this.getTime(), customer)};
    } else {
      return new Event[] {new ServiceBegin(this.getTime(), customer, bank, counter)};
    }
  }
}





