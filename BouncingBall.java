/**
 * Program animates a 2D bouncing ball
 * @author Sedgewick, Wayne
 */

// This implementation is taken from the course's Notion page.
// Visit the page to learn more about the StdDraw library.

public class BouncingBall {
    public static void main(String[] args) {

        StdDraw.setCanvasSize(400, 400); // set the size of the drawing canvas
        StdDraw.setXscale(-1.0, 1.0); // set the scale of the coordinate system
        StdDraw.setYscale(-1.0, 1.0);
        StdDraw.enableDoubleBuffering(); // Use for faster animations

        int pauseDuration = 15; // pause duration in milliseconds

        double positionX = 0.480, positionY = 0.860;  // initial (x,y) ball position
        double velocityX = 0.015, velocityY = 0.017;  // initial velocity components
        double radius = 0.05;  // radius of the ball

        // main animation loop
        while (true)  {
            // bounce off wall according to law of elastic collision
            if (Math.abs(positionX + velocityX) > 1.0 - radius)
                velocityX = -velocityX;
            if (Math.abs(positionY + velocityY) > 1.0 - radius)
                velocityY = -velocityY;

            positionX = positionX + velocityX; // update positions
            positionY = positionY + velocityY;

            StdDraw.clear(StdDraw.WHITE); // clear the background
            StdDraw.setPenColor(StdDraw.BLACK); // draw ball on the screen
            StdDraw.filledCircle(positionX, positionY, radius);
            StdDraw.show(); // show the drawing on the screen
            StdDraw.pause(pauseDuration); // pause the drawing at each iteration
            StdDraw.setPenColor(StdDraw.BLACK); // set the color of the pen
            StdDraw.filledRectangle(0.0, 0.0, 0.3, 0.05); // draw a rectangle
            StdDraw.filledCircle(0.5, 0.5, 0.1); // draw a circle
        }
    }
}

