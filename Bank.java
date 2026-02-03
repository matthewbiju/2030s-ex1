class Bank {
  private boolean[] available;

  // Constructor for bank
  public Bank(int NumOfCounters) {

    available = new boolean[NumOfCounters];
    for (int i = 0; i < NumOfCounters; i++) {
      available[i] = true;
    }

  }

  public int NextAvailableCounter() {
    int counter = -1;

    for (int i = 0; i < available.length; i ++) {
      if (available[i] == true) {
        counter = i;
        break;
      }
    }

    return counter;
  }

  public void CounterBusy(int counterID) {
    available[counterID] = false;
  }

  public void CounterFree(int counterID) {
    available[counterID] = true;
  }

}



