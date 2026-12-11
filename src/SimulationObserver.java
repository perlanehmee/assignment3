import java.util.List;
 
/* I used the observer pattern because before update() method didnt had any parameter, 
so Drawpanel had to keep the CarSimulation as a field and ask it for the cars itself to know if they moved.
update() now gets list directly. 
  */
public interface SimulationObserver {
    void update(List<Car> cars);
}