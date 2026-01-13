import java.util.Random;
import java.awt.Color;

public class MultipleBouncingBalls {

    // Update the velocity of the ball if it collides with a wall
    private static double[] updateVelocities(double[] pos, double[] vel, double radius){

        // Update the x-component of velocity (v_x) if the ball collides with the left or right wall.
        // Basically it checks the distance between the wall and the ball's center.
        // If the distance is less than the radius, there is a collision.

        // Why do we check whether the distance is less than 1 ?
        // The left and right boundaries of the canvas are -1 and 1, respectively.
        // because we set the coordinate system using StdDraw.setXscale(-1.0, 1.0).
        // If the scale was different, the value would need to be changed.

        if (Math.abs(pos[0] + vel[0]) > 1.0 - radius)
            vel[0] = -vel[0];

        // Update the y component of the velocity v_y, if the ball collides with the top or bottom walls
        if (Math.abs(pos[1] + vel[1]) > 1.0 - radius)
            vel[1] = -vel[1];
        return vel;
    }

    public static void main(String[] args) {

        // Set Canvas
        StdDraw.setCanvasSize(400, 400); // set the size of the drawing canvas

        // Setting the max and min scale is extremely important since all the other will be determined based on these values.
        StdDraw.setXscale(-1.0, 1.0); // set the scale of the coordinate system
        StdDraw.setYscale(-1.0, 1.0);

        // If you enable double buffering, all drawing takes place on the offscreen canvas and
        // the offscreen canvas is not displayed until calling show()
        StdDraw.enableDoubleBuffering(); // Use for faster animations

        int pauseDuration = 15; // pause duration in milliseconds

        Random random = new Random(); // Creating new Random object

        int N = 20;  // Number of balls


        // Declaring arrays
        // 2-D Array to store the center coordinates of balls in the [c_x, c_y] format
        double[][] ball_positions = new double[N][2];

        // 2-D Array to store the velocity of each ball in the [v_x, v_y] format
        double[][] ball_velocities = new double[N][2];
        double[] ball_radius = new double[N]; // 1-D Array to store each ball's radius
        Color[] ball_colors = new Color[N]; // 1-D Array to store each ball's color

        // Randomly initialize the center positions, velocities, colors, and radii of the balls
        for (int i=0; i<N; i++){

            // Initialize the center position of the ball with random values between -1 and 1
            //  -1 + random.nextDouble() * 2, -1 -> for creating a random double between -1 and 1 (scale)
            ball_positions[i] = new double[]{ (-1 + random.nextDouble() * 2),( -1 + random.nextDouble() * 2) };

            // Initialize center velocity between 0.01 and 0.025
            ball_velocities[i] = new double[]{ (0.01 + random.nextDouble() * (0.025 - 0.01)), (0.01 + random.nextDouble() * (0.025 - 0.01)) };

            // Initialize color with random RGB values (RGB -> Red Green Blue)
            ball_colors[i] = new Color(random.nextInt(255),random.nextInt(255), random.nextInt(255) );

            //  Initialize ball radius between 0.02 and 0.1
            ball_radius[i] = (0.02 +  random.nextDouble() * ( 0.1 - 0.02) );
        }

        // Main loop
        while (true){
            // Clear the background otherwise the new objects will be drawn over the previous ones
            StdDraw.clear(StdDraw.WHITE);

            // For each ball, update its velocity and position, and set the pen color to its color
            for(int i=0; i<N; i++){
                ball_velocities[i] = updateVelocities(ball_positions[i], ball_velocities[i], ball_radius[i]);
                ball_positions[i][0] = ball_positions[i][0] + ball_velocities[i][0];
                ball_positions[i][1] = ball_positions[i][1] + ball_velocities[i][1];
                StdDraw.setPenColor(ball_colors[i]);
                StdDraw.filledCircle(ball_positions[i][0], ball_positions[i][1], ball_radius[i]);
            }

            // Show the offscreen canvas
            StdDraw.show();

            // Pause 15 milliseconds. Change the value to control blinking and animation speed
            // This method basically calls Thread.sleep(t), which pauses the entire program execution.
            // Check https://introcs.cs.princeton.edu/java/stdlib/StdDraw.java.html
            StdDraw.pause(pauseDuration);
        }
    }
}
