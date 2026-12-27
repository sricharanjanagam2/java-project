import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

public class SnakeGame extends JPanel implements ActionListener {

    int width = 500;
    int height = 500;
    int size = 10;


    ArrayList<Point> snake = new ArrayList<>();


    Point food;


    Random random = new Random();


    char direction = 'R';


    int score = 0;


    Timer timer = new Timer(150, this);

    public SnakeGame() {

        setPreferredSize(new Dimension(width, height));
        setBackground(Color.BLACK);
        setFocusable(true);

  
        snake.add(new Point(100, 100));
        snake.add(new Point(80, 100));
        snake.add(new Point(60, 100));
   

       
        createFood();

  
        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {

                if (e.getKeyCode() == KeyEvent.VK_UP)
                    direction = 'U';

                if (e.getKeyCode() == KeyEvent.VK_DOWN)
                    direction = 'D';

                if (e.getKeyCode() == KeyEvent.VK_LEFT)
                    direction = 'L';

                if (e.getKeyCode() == KeyEvent.VK_RIGHT)
                    direction = 'R';
            }
        });

     
        timer.start();
    }


    void createFood() {
        int x = random.nextInt(width / size) * size;
        int y = random.nextInt(height / size) * size;

        food = new Point(x, y);
    }


    public void actionPerformed(ActionEvent e) {

  
        moveSnake();


        if (checkCollision()) {
            timer.stop();
            JOptionPane.showMessageDialog(this,
                    "Game Over!\nScore: " + score);
            return;
        }

        checkFood();


        repaint();
    }


    void moveSnake() {

       
        Point head = snake.get(0);

        int x = head.x;
        int y = head.y;

        if (direction == 'U')
            y -= size;

        if (direction == 'D')
            y += size;

        if (direction == 'L')
            x -= size;

        if (direction == 'R')
            x += size;

  
        snake.add(0, new Point(x, y));

        snake.remove(snake.size() - 1);
    }

   
    boolean checkCollision() {

        Point head = snake.get(0);

       
        if (head.x < 0 || head.x >= width ||
            head.y < 0 || head.y >= height) {

            return true;
        }

   
        for (int i = 1; i < snake.size(); i++) {

            if (head.equals(snake.get(i))) {
                return true;
            }
        }

        return false;
    }

  
    void checkFood() {

        Point head = snake.get(0);

  
        if (head.equals(food)) {

        
            score++;

        
            snake.add(new Point(-20, -20));

       
            createFood();
        }
    }


    protected void paintComponent(Graphics g) {

        super.paintComponent(g);


        g.setColor(Color.GREEN);

        for (Point p : snake) {
            g.fillRect(p.x, p.y, size, size);
        }


        g.setColor(Color.RED);
        g.fillOval(food.x, food.y, size, size);

        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);
    }


    public static void main(String[] args) {

        JFrame frame = new JFrame("2D Snake Game");

        frame.add(new SnakeGame());

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.pack();

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
    }
}