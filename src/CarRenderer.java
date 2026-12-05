import java.util.Map;
import java.util.HashMap;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.awt.Graphics;

public class CarRenderer {
    private final Map<String, BufferedImage> carImages = new HashMap<>();

    public CarRenderer() {
        try {
            carImages.put("Volvo240",
                    ImageIO.read(CarRenderer.class.getResourceAsStream("pics/Volvo240.jpg")));

            carImages.put("Saab95",
                    ImageIO.read(CarRenderer.class.getResourceAsStream("pics/Saab95.jpg")));

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public BufferedImage getCarImage(Car car) {
        return carImages.get(car.getClass().getSimpleName());
    }

    public int getCarWidth(Car car) {
        return getCarImage(car).getWidth();
    }

    public int getCarHeight(Car car) {
        return getCarImage(car).getHeight();
    }

    public void drawCar(Graphics g, Car car) {
        BufferedImage image = getCarImage(car);

        int x = (int) Math.round(car.getX());
        int y = (int) Math.round(car.getY());

        g.drawImage(image, x, y, null);
    }
}

