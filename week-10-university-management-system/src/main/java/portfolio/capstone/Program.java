package portfolio.capstone;

public record Program(int id, String name) {
  @Override
  public String toString() {
    return name;
  }
}
