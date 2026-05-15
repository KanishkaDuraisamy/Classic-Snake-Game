package snakegame;
	import java.awt.*;
	import java.awt.event.*;
	import java.util.LinkedList;
	import java.util.Random;
	public class SnakeGame1 extends Frame implements KeyListener, Runnable {
	    // Game Constants
	    private static final int WIDTH = 600;
	    private static final int HEIGHT = 400;
	    private static final int SQUARE_SIZE = 20;
	    private static final int INIT_LENGTH = 5;
	    // Snake and Food
	    private LinkedList<Point> snake;
	    private Point food;
	    private int direction;  // 0 = up, 1 = right, 2 = down, 3 = left
	    private boolean isGameOver;
	    // Constructor
	    public SnakeGame1() {
	        setTitle("Snake Game");
	        setSize(WIDTH, HEIGHT);
	        setVisible(true);
	        addKeyListener(this);
	        setBackground(Color.BLACK);
	        snake = new LinkedList<>();
	        for (int i = 0; i < INIT_LENGTH; i++) {
	        snake.add(new Point(WIDTH / 2 - i * SQUARE_SIZE, HEIGHT / 2));     
   }
                  generateFood();
	        direction = 1; // Start by moving right
	        isGameOver = false;
	        // Start the game thread
	        Thread gameThread = new Thread(this);
	        gameThread.start();
	        // Window close behavior
	        addWindowListener(new WindowAdapter() {
	            public void windowClosing(WindowEvent we) {
	                System.exit(0);
	            }
	        });
	    }
	    // Game loop
	    public void run() {
	        while (!isGameOver) {
	            moveSnake();
	            checkCollision();
	            repaint();
	            try {
	                Thread.sleep(100); // Control the speed of the snake
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
	        }
	    }
	    // Moves the snake in the current direction
	    private void moveSnake() {
	        Point head = snake.getFirst();
	        Point newHead = null;

	        // Move based on the direction
	        if (direction == 0) { // Up
	            newHead = new Point(head.x, head.y - SQUARE_SIZE);
	        } else if (direction == 1) { // Right
	            newHead = new Point(head.x + SQUARE_SIZE, head.y);
	        } else if (direction == 2) { // Down
	            newHead = new Point(head.x, head.y + SQUARE_SIZE);
	        } else if (direction == 3) { // Left
	            newHead = new Point(head.x - SQUARE_SIZE, head.y);
	        }
	        // Add the new head to the snake body
	        snake.addFirst(newHead);
	        // Check if the snake eats the food
	        if (newHead.equals(food)) {
	            generateFood();  // Generate new food
	        } else {
	            snake.removeLast();  // Remove the tail of the snake
	        }
	    }
	    // Generate random food at a new position
	    private void generateFood() {
	        Random rand = new Random();
	        food = new Point(rand.nextInt(WIDTH / SQUARE_SIZE) * SQUARE_SIZE,
	                         rand.nextInt(HEIGHT / SQUARE_SIZE) * SQUARE_SIZE);
	    }
	    // Check if the snake collides with walls or itself
	    private void checkCollision() {
	        Point head = snake.getFirst();
	        
	        // Check if snake hits the wall
	        if (head.x < 0 || head.x >= WIDTH || head.y < 0 || head.y >= HEIGHT) {
	            isGameOver = true;
	        }
	        
	        // Check if the snake collides with itself
	        for (int i = 1; i < snake.size(); i++) {
	            if (head.equals(snake.get(i))) {
	                isGameOver = true;
	            }
	        }
	    }
	    // KeyListener methods
	    public void keyPressed(KeyEvent e) {
	        int key = e.getKeyCode();
	        // Change the direction based on arrow keys
	        // Prevent the snake from reversing direction
	        if (key == KeyEvent.VK_UP && direction != 2) {
	            direction = 0; // Up
	        } else if (key == KeyEvent.VK_RIGHT && direction != 3) {
	            direction = 1; // Right
	        } else if (key == KeyEvent.VK_DOWN && direction != 0) {
	            direction = 2; // Down
	        } else if (key == KeyEvent.VK_LEFT && direction != 1) {
	            direction = 3; // Left
	        }
	    }
	    public void keyReleased(KeyEvent e) {}
	    
	    public void keyTyped(KeyEvent e) {}
	    
	    // Draw everything (snake, food, etc.)
	    public void paint(Graphics g) {
	        if (isGameOver) {
	            g.setColor(Color.RED);
	            g.setFont(new Font("Arial", Font.BOLD, 30));
	            g.drawString("Game Over!", WIDTH / 3, HEIGHT / 2);
	        } else {
	            // Draw the snake
	            g.setColor(Color.GREEN);
	            for (Point p : snake) {
	                g.fillRect(p.x, p.y, SQUARE_SIZE, SQUARE_SIZE);
	            }
	            // Draw the food
	            g.setColor(Color.RED);
	            g.fillRect(food.x, food.y, SQUARE_SIZE, SQUARE_SIZE);
	        }
	    }
	    // Main method
	    public static void main(String[] args) {
	        new SnakeGame1();
	    }
	}
