import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class SnakeGameSwing extends JPanel implements KeyListener {
    static Queue<Node> snake = new LinkedList<>();
    static Node food;
    static char[][] board;
    static int rows = 10, cols = 10;
    static int cellSize = 40;
    static JFrame frame;

    SnakeGameSwing() {
        board = new char[rows][cols];
        snake.add(new Node(0, 0));
        board[0][0] = '.';
        generateFood();

        frame = new JFrame("🐍 Snake Swing (Manual Control, No Timer)");
        frame.add(this);
        frame.setSize(cols * cellSize + 16, rows * cellSize + 39);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.addKeyListener(this);
    }

    public static void generateFood() {
        Random r = new Random();
        int fr, fc;
        do {
            fr = r.nextInt(rows);
            fc = r.nextInt(cols);
        } while (board[fr][fc] == '.');
        food = new Node(fr, fc);
        board[fr][fc] = 'X';
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int x = j * cellSize;
                int y = i * cellSize;
                if (board[i][j] == '.') g.setColor(Color.GREEN);
                else if (board[i][j] == 'X') g.setColor(Color.RED);
                else g.setColor(Color.LIGHT_GRAY);
                g.fillRect(x, y, cellSize, cellSize);
                g.setColor(Color.BLACK);
                g.drawRect(x, y, cellSize, cellSize);
            }
        }
    }

    public void move(int newRow, int newCol) {
        Node head = snake.peek();
        if (head == null) return;

        // Bounds check
        if (newRow < 0 || newCol < 0 || newRow >= rows || newCol >= cols) {
            JOptionPane.showMessageDialog(frame, "Snake hit the wall! Game Over!");
            System.exit(0);
        }

        // Self collision
        if (board[newRow][newCol] == '.') {
            JOptionPane.showMessageDialog(frame, "Snake bit itself! Game Over!");
            System.exit(0);
        }

        boolean grow = board[newRow][newCol] == 'X';
        snake.add(new Node(newRow, newCol));
        board[newRow][newCol] = '.';

        if (!grow) {
            Node tail = snake.poll();
            board[tail.row][tail.col] = '\0';
        } else {
            generateFood();
        }

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        Node head = ((LinkedList<Node>) snake).getLast();
        int row = head.row;
        int col = head.col;

        switch (e.getKeyCode()) {
            case KeyEvent.VK_A:
            case KeyEvent.VK_LEFT:
                move(row, col - 1);
                break;
            case KeyEvent.VK_D:
            case KeyEvent.VK_RIGHT:
                move(row, col + 1);
                break;
            case KeyEvent.VK_W:
            case KeyEvent.VK_UP:
                move(row - 1, col);
                break;
            case KeyEvent.VK_S:
            case KeyEvent.VK_DOWN:
                move(row + 1, col);
                break;
        }
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SnakeGameSwing::new);
    }
}

class Node {
    int row, col;
    Node(int r, int c) {
        row = r;
        col = c;
    }
}
