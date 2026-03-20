import javax.swing.JOptionPane;
public class TrainTicket
{
   private String passengerName;
   private String destination;
   private String ticketClass;
   private double basePrice;
   
   public TrainTicket(String pName,String dest, String tClass, double bPrice )
   {
       this.passengerName = pName;
       this.destination = dest;
       this.ticketClass = tClass; 
       this.basePrice = bPrice;
   }
   
   public String getpassengerName()
   {
       return passengerName;
   }
   
   public String getdestination()
   {
       return destination;
   }
   public double getbasePrice()
   {
       return basePrice;
   }
   public String getticketClass()
   {
       return ticketClass;
   }
   
   public static void main(String[] args)
   {
       String pName = JOptionPane.showInputDialog("Enter passenger name: ");
       String dest = JOptionPane.showInputDialog("Enter destination: ");
       String tClass = JOptionPane.showInputDialog("Enter ticket class: ");
       double price = 0.0;
       boolean input = false;
       double finalPrice;
       
       if (tClass.equalsIgnoreCase("business"))
       {
            finalPrice = price * 1.5;
       }
       else 
       {
            finalPrice = price;
       }
       
       while (input == false)
       {
           try 
           {
               String bPrice = JOptionPane.showInputDialog("Enter base price: ");
                price = Double.parseDouble(bPrice);
                input = true;
           }
           catch (NumberFormatException e)
           {
               JOptionPane.showMessageDialog(null, "Error: Base price must be a number.");
           }
           
           System.out.println("==== Train Ticket Details ====");
           System.out.println("Passenger name: " + pName);
           System.out.println("Destination: " + dest);
           System.out.println("Class: " + tClass);
           System.out.println("Total price: " + finalPrice);


       }
   }
}
