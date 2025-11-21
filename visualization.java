package Demo;
import java.awt.*;
import javax.swing.*;
public class visualization extends JPanel {
	private LinkedList list;

    public visualization(LinkedList list) {
        this.list = list;
        setPreferredSize(new Dimension(800, 200));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Node temp = list.getHead();
        int x = 30, y = 70;

        while (temp != null) {
            g.drawRect(x, y, 50, 30);
            g.drawString(String.valueOf(temp.data), x + 20, y + 20);
            if (temp.next != null) {
                g.drawLine(x + 50, y + 15, x + 80, y + 15);
                g.drawLine(x + 75, y + 10, x + 80, y + 15);
                g.drawLine(x + 75, y + 20, x + 80, y + 15);
            }

            temp = temp.next;
            x += 80;
        }
    }

    public void refresh() {
        repaint();
    }
}
