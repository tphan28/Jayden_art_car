package org.example;

/**
 * MyPicture.java
 * --------------
 * Write the code to draw your scene here. Most of your changes should go inside
 * the drawPicture method below, unless you're defining additional methods or
 * variables to help organize your code.
 *
 * If you want to enhance the functionality of the drawing library itself (e.g. add
 * a new shape function), put that in SimpleGraphics.java instead.
 */
public class MyPicture {

    public static void drawPicture(double width, double height) {
        // Sky: soft blue
        SimpleGraphics.fillBackground("#7ec3dc");

        // Sun: orange circle in the top right corner
        SimpleGraphics.setFillColor("orange");
        SimpleGraphics.fillCircle(width - 60, 60, 35); // (centerX, centerY, radius)

        // Clouds: overlapping white circles clustered across the sky
        drawCloud(120, 70, 22);
        drawCloud(260, 50, 30);
        drawCloud(420, 90, 26);
        drawCloud(60, 130, 18);
        drawCloud(340, 130, 20);

        // Distant snow-capped mountains along the horizon
        SimpleGraphics.setFillColor("#a9b7bf");
        SimpleGraphics.fillTriangle(0, 220, 90, 150, 180, 220);
        SimpleGraphics.fillTriangle(120, 220, 230, 130, 340, 220);
        SimpleGraphics.fillTriangle(300, 220, 420, 160, 540, 220);
        SimpleGraphics.fillTriangle(480, 220, 580, 170, 600, 220);
        // Snowy peaks (lighter caps near the tops)
        SimpleGraphics.setFillColor("white");
        SimpleGraphics.fillTriangle(65, 180, 90, 150, 115, 180);
        SimpleGraphics.fillTriangle(205, 165, 230, 130, 255, 165);
        SimpleGraphics.fillTriangle(395, 190, 420, 160, 445, 190);

        // Pine trees along the roadside, matching the photo
        drawPineTree(180, 220, 70);
        drawPineTree(230, 225, 55);
        drawPineTree(500, 210, 85);
        drawPineTree(555, 220, 65);
        drawPineTree(575, 225, 50);
        // Snowbank along the roadside
        SimpleGraphics.setFillColor("white");
        SimpleGraphics.fillRectangle(0, 220, 600, 30);

        // Road surface
        SimpleGraphics.setFillColor("#5a5a5a");
        SimpleGraphics.fillRectangle(0, 250, 600, 100);

        // Road center line (dashed yellow)
        SimpleGraphics.setFillColor("#e0a83c");
        for (int dashX = 10; dashX < 600; dashX += 60) {
            SimpleGraphics.fillRectangle(dashX, 295, 35, 4);
        }

        // The car, parked on the road
        drawCar(220, 260);
    }

     //Draws a fluffy cloud as a cluster of overlapping circles. 
    private static void drawCloud(double x, double y, double size) {
        SimpleGraphics.setFillColor("white");
        SimpleGraphics.fillCircle(x, y, size);
        SimpleGraphics.fillCircle(x + size * 0.8, y + size * 0.2, size * 0.75);
        SimpleGraphics.fillCircle(x - size * 0.8, y + size * 0.2, size * 0.7);
        SimpleGraphics.fillCircle(x + size * 0.2, y - size * 0.4, size * 0.6);
    }

     //Draws a simple pine tree using stacked triangles and a trunk. 
    
    private static void drawPineTree(double x, double baseY, double height) {
        double trunkWidth = height * 0.08;
        SimpleGraphics.setFillColor("#5a3a22");
        SimpleGraphics.fillRectangle(x - trunkWidth / 2, baseY - height * 0.15, trunkWidth, height * 0.15);

        SimpleGraphics.setFillColor("#4a6b3a"); // muted evergreen, matches photo's pines
        double topY = baseY - height;
        double tierHeight = height * 0.4;
        double tierWidth = height * 0.55;
        SimpleGraphics.fillTriangle(x, topY, x - tierWidth * 0.35, topY + tierHeight, x + tierWidth * 0.35, topY + tierHeight);
        SimpleGraphics.fillTriangle(x, topY + tierHeight * 0.5, x - tierWidth * 0.6, topY + tierHeight * 1.6, x + tierWidth * 0.6, topY + tierHeight * 1.6);
        SimpleGraphics.fillTriangle(x, topY + tierHeight * 1.1, x - tierWidth, topY + height * 0.85, x + tierWidth, topY + height * 0.85);
    }
    
    /**
     * Draws a simple geometric car (silvery SUV, dark windows, black wheels
     * with light-colored rims), anchored by the bottom-left corner of its body.
     */
    
    private static void drawCar(double x, double y) {
        // Main body
        SimpleGraphics.setFillColor("#c7c7c7"); // silvery-white, matches reference photo
        SimpleGraphics.fillRectangle(x, y, 140, 30);

        // Cabin/roof (tapered look using a rectangle set back from the edges)
        SimpleGraphics.setFillColor("#b0b0b0");
        SimpleGraphics.fillRectangle(x + 30, y - 20, 70, 20);

        // Windows (dark, tinted)
        SimpleGraphics.setFillColor("#333333");
        SimpleGraphics.fillRectangle(x + 34, y - 16, 28, 14);
        SimpleGraphics.fillRectangle(x + 66, y - 16, 28, 14);

        // Wheels: black tires with light rims
        SimpleGraphics.setFillColor("black");
        SimpleGraphics.fillCircle(x + 25, y + 30, 14);
        SimpleGraphics.fillCircle(x + 115, y + 30, 14);
        SimpleGraphics.setFillColor("#dcdcdc");
        SimpleGraphics.fillCircle(x + 25, y + 30, 6);
        SimpleGraphics.fillCircle(x + 115, y + 30, 6);

    }
    
    public static void main(String[] args) {
        // Launch the window; only edit the starting canvas dimensions if you'd like to.
        SimpleGraphics.start(MyPicture::drawPicture, 600, 400);
    }
}
