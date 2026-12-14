import java.awt.Color;
import java.awt.Graphics;

public final class RenderHandler {
    private final int width;
    private final int height;

    public RenderHandler(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void render(Graphics graphics) {
        graphics.setColor(Color.BLACK);
        graphics.fillRect(0, 0, width, height);
        graphics.setColor(Color.RED);
        graphics.fillOval(100, 200, 50, 100);
    }
}
