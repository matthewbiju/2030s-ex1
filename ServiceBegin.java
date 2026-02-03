class ServiceBegin extends Event {

  private Customer customer;
  private Bank bank;
  private int counter;


  public ServiceBegin(double time, Customer customer, Bank bank, int counter) {
    super(time);
    this.customer = customer;
    this.bank = bank;
    this.counter = counter;
  }

  @Override
  public String toString() {
    return super.toString() +
                String.format(": Customer %d service begins (at Counter %d)",
                    customer.getId(), counter);
  }

  @Override
  public Event[] simulate() {
    bank.CounterBusy(counter);
    double EndTime = this.getTime() + customer.getserviceTime();
    return new Event[] {new ServiceEnd(EndTime, customer, bank, counter)};
  }
}
