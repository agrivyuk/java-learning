package homework.beans;

abstract class BeanC {
  BeanD saved;

  public void setSaved(BeanD saved) {
    this.saved = saved;
  }

  public BeanD saved() {
    return saved;
  }

  public abstract BeanD fresh();
}
