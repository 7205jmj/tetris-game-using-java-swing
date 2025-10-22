import javax.swing.JFrame;
import  java.awt.BorderLayout;
public class tetris extends JFrame{
    public  tetris(){
        Board board = new Board();
        add(board);
        board.start();
        setTitle("Tetris");
        setSize(400,800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

    }
    void main(){
        tetris game =new tetris();
        game.setVisible(true);
    }

}