import java.util.List;

public interface SimulationObserver {
    void update(List<Car> cars);
}