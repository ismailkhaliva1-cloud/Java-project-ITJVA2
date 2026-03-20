import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TicketManagerGUI extends JFrame 
{
    private ArrayList<TrainTicket> ticketList = new ArrayList<>();
    private JTextField txtName = new JTextField();
    private JTextField txtDest = new JTextField();
    private JTextField txtClass = new JTextField();
    private JTextField txtBasePrice = new JTextField();
    private JTextArea displayArea = new JTextArea();
    private JButton btnAdd = new JButton("Add Ticket");

    public TicketManagerGUI()
    {
        setTitle("Train Ticket System");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel pnlInput = new JPanel(new GridLayout(5, 2, 5, 5));
        pnlInput.add(new JLabel(" Passenger Name:"));
        pnlInput.add(txtName);
        pnlInput.add(new JLabel(" Destination:"));
        pnlInput.add(txtDest);
        pnlInput.add(new JLabel(" Class (Economy/Business):"));
        pnlInput.add(txtClass);
        pnlInput.add(new JLabel(" Base Price:"));
        pnlInput.add(txtBasePrice);
        pnlInput.add(new JLabel(""));
        pnlInput.add(btnAdd);

        displayArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(displayArea);

        add(pnlInput, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        btnAdd.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                addTicket();
            }
        }
       );
    }

    private void addTicket() 
    {
        try {
            if (txtName.getText().isEmpty() || txtDest.getText().isEmpty()) 
            {
                JOptionPane.showMessageDialog(this, "Error: Fields cannot be empty!");
                return;
            }

            String tClass = txtClass.getText();
            if (!tClass.equalsIgnoreCase("Economy") && !tClass.equalsIgnoreCase("Business"))
            {
                JOptionPane.showMessageDialog(this, "Error: Class must be Economy or Business!");
                return;
            }

            double bPrice = Double.parseDouble(txtBasePrice.getText());

            TrainTicket ticket = new TrainTicket(txtName.getText(), txtDest.getText(), tClass, bPrice);
            ticketList.add(ticket);
            refreshDisplay();
            
            txtName.setText(""); txtDest.setText(""); txtClass.setText(""); txtBasePrice.setText("");

        } catch (NumberFormatException ex) 
        {
            JOptionPane.showMessageDialog(this, "Error: Please enter a valid number for price.");
        }
    }
    
    

private ArrayList<TrainTicket> searchByDestination(String destination) {
    ArrayList<TrainTicket> results = new ArrayList<>();

    for (TrainTicket t : ticketList) {
        if (t.getdestination().equalsIgnoreCase(destination)) {
            results.add(t);
        }
    }
    return results;
}



    private void refreshDisplay() 
    {
        displayArea.setText("===== Ticket Collection =====");
        for (TrainTicket t : ticketList) 
        {
            double total = t.getbasePrice();
            if (t.getticketClass().equalsIgnoreCase("Business")) 
            {
                total = t.getbasePrice() * 1.5;
            }

            displayArea.append("Passenger: " + t.getpassengerName());
            displayArea.append("Destination: " + t.getdestination());
            displayArea.append("Total Price: R" + String.format("%.2f", total));
            displayArea.append("-----------------------------");
        }
    }

    public static void main(String[] args) 
    {
        new TicketManagerGUI().setVisible(true);
    }
}