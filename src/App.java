import javax.swing.*;

public class App {
    public static void main(String[] args) throws Exception {
        int boardWidth = 360;
        int boardHeight = 640;

        JFrame frame = new JFrame("Flappy Bird");
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null); //center of the screen
        frame.setResizable(false); // can't resize
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // cross button to exit
        
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack(); 
        flappyBird.requestFocus();
        frame.setVisible(true); // visible frame
    }
}
