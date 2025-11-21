package Demo;
import javax.swing.*;
import java.awt.*;
public class UI extends JFrame {
	   LinkedList list = new LinkedList();
	   visualization panel = new visualization(list);

	    public UI(){

	        setTitle("Linked List Simulator");
	        setSize(900, 400);
	        setDefaultCloseOperation(EXIT_ON_CLOSE);

	        JTextField txtInput = new JTextField(5);
	        JTextField txtUpdate = new JTextField(5);

	        JButton btnInsert = new JButton("Insert");
	        JButton btnSearch = new JButton("Search");
	        JButton btnDelete = new JButton("Delete");
	        JButton btnUpdate = new JButton("Update");

	        JPanel controls = new JPanel();
	        controls.add(new JLabel("Value:"));
	        controls.add(txtInput);
	        controls.add(btnInsert);
	        controls.add(btnSearch);
	        controls.add(btnDelete);

	        controls.add(new JLabel("New Value:"));
	        controls.add(txtUpdate);
	        controls.add(btnUpdate);

	        add(controls, BorderLayout.NORTH);
	        add(panel, BorderLayout.CENTER);

	        btnInsert.addActionListener(e -> {
	            list.insert(Integer.parseInt(txtInput.getText()));
	            panel.refresh();
	        });

	        btnSearch.addActionListener(e -> {
	            try {
	                int value = Integer.parseInt(txtInput.getText());
	                boolean found = list.search(value);
	                JOptionPane.showMessageDialog(this, found ? "Found" : "Not Found");
	            } catch (NumberFormatException ex) {
	                JOptionPane.showMessageDialog(this, "Please enter a valid number!");
	            }
	        });

	        btnDelete.addActionListener(e -> {
	            try {
	                int val = Integer.parseInt(txtInput.getText());
	                boolean deleted = list.delete(val);

	                if (deleted)
	                    JOptionPane.showMessageDialog(this, "Element Deleted");
	                else
	                    JOptionPane.showMessageDialog(this, "Element NOT found in the list");

	                panel.refresh();
	            } catch (Exception ex) {
	                JOptionPane.showMessageDialog(this, "Enter a valid number");
	            }
	        });


	        btnUpdate.addActionListener(e -> {
	            int oldVal = Integer.parseInt(txtInput.getText());
	            int newVal = Integer.parseInt(txtUpdate.getText());
	            list.update(oldVal, newVal);
	            panel.refresh();
	        });

	        setVisible(true);
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 new UI();
	}

}
