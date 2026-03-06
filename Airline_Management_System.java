package miniproject; 
import java.util.ArrayList; 
import java.util.Scanner; 
import java.util.InputMismatchException; 
//--------------- Exception Handling Class --------------- 
class FlightNotFoundException extends Exception { 
FlightNotFoundException(String message) { 
super(message); 
} 
} 
//------------------- Abstract Flight Class ------------------- 
abstract class Flight { 
protected String flightID; 
protected String airlineName; 
protected String origin; 
protected String destination; 
protected String departureTime; 
protected int totalSeats; 
protected int availableSeats; 
protected double fare; 
// Constructor 
   public Flight(String flightID, String airlineName, String origin, String destination, String departureTime, 
int totalSeats, double fare) { 
       this.flightID = flightID; 
       this.airlineName = airlineName; 
       this.origin = origin; 
       this.destination = destination; 
       this.departureTime = departureTime; 
       this.totalSeats = totalSeats; 
       this.availableSeats = totalSeats; // Initially all seats are available 
       this.fare = fare; 
   } 
 
   // Abstract method to calculate the fare (can be implemented differently for different flight types) 
   public abstract double calculateFare(); 
   // Method to get the number of available seats 
 
   public int getAvailableSeats() { 
       return availableSeats; 
   } 
 
   // Method to book seats 
   public boolean bookSeats(int numberOfSeats) { 
       if (availableSeats >= numberOfSeats) { 
           availableSeats -= numberOfSeats; 
           return true; 
       } 
       return false; 
   } 
   // Getters for flight details 
   public String getFlightID() { 
       return flightID; 
   } 
 
   public String getAirlineName() { 
       return airlineName; 
   } 
 
   public String getOrigin() { 
       return origin; 
   } 
 
   public String getDestination() { 
       return destination; 
   } 
 
   public String getDepartureTime() { 
       return departureTime; 
   } 
 
   public int getTotalSeats() { 
       return totalSeats; 
   } 
 
   public double getFare() { 
       return fare; 
   } 
   
   // Method to display flight details 
   public void displayFlightDetails() { 
     
    System.out.println("------------------------------------------"); 
       System.out.println("Flight ID               : " + flightID); 
       System.out.println("Airline                   : " + airlineName); 
       System.out.println("Origin                   : " + origin); 
       System.out.println("Destination          : " + destination); 
       System.out.println("Departure Time   : " + departureTime); 
       System.out.println("Total Seats          : " + totalSeats); 
       System.out.println("Available Seats   : " + availableSeats); 
       System.out.println("Fare                     : Rs " + String.format("%.2f", fare)); 
   } 
} 
 
// Example of a concrete Flight type (you can have more specific types like EconomyFlight, BusinessFlight, etc.) 
class RegularFlight extends Flight { 
   private String flightType; // e.g., "Domestic", "International" 
   
   public RegularFlight(String flightID, String airlineName, String origin, String destination, String 
departureTime, int totalSeats, double fare, String flightType) { 
       super(flightID, airlineName, origin, destination, departureTime, totalSeats, fare); 
       this.flightType = flightType; 
   } 
 
   public String getFlightType() { 
       return flightType; 
   } 
 
   @Override 
   public double calculateFare() { 
       // Basic fare calculation based on flight type (you can have more complex logic) 
       if (flightType.equalsIgnoreCase("International")) { 
           return fare * 1.15; // Add 15% for international flights 
       } 
       return fare; 
   } 
 
   @Override 
   public void displayFlightDetails() { 
       super.displayFlightDetails(); 
       
       System.out.println("Flight Type: " + flightType); 
   } 
} 
 
//------------------- Admin Class ------------------- 
class Admin { 
 Scanner sc = new Scanner(System.in); 
  
 private String PASSWORD = "admin@123"; 
 static ArrayList<Flight> Airline = new ArrayList<>(); 
   
 boolean login(String inputPassword) { 
        return PASSWORD.equals(inputPassword); 
   } 
  
void Add_new_Flight () { 
    
       System.out.print("Enter Flight ID: "); 
       String flightID = sc.nextLine(); 
       
       System.out.print("Airline Name: "); 
       String airlineName = sc.nextLine(); 
       
       System.out.print("Origin: "); 
       String origin = sc.nextLine(); 
       
       System.out.print("Destination: "); 
       String destination = sc.nextLine(); 
       
       System.out.print("Departure Time: "); 
       String departureTime = sc.nextLine(); 
       
       System.out.print("Total Seats: "); 
       int totalSeats = sc.nextInt(); 
       
       System.out.print("Fare: "); 
       double fare = sc.nextDouble(); 
       sc.nextLine(); 
       
       System.out.print("Flight Type (Domestic/International): "); 
       String flightType = sc.nextLine(); 
       
        Flight newFlight = new RegularFlight(flightID, airlineName, origin, destination, departureTime, 
totalSeats, fare, flightType); 
    
        Airline.add(newFlight); 
        System.out.println("Flight added successfully."); 
} 
 
void View_all_Flight() { 
  System.out.println("\n--- Flight List ---"); 
    
  if(Airline.isEmpty()) { 
   System.out.println("No flight available."); 
   return; 
  } 
  for (Flight f : Airline) { 
   f.displayFlightDetails(); 
         System.out.println("----------------------------"); 
  } 
 } 
   
 void updateFare () { 
   
  try { 
   System.out.println("Enter Flight ID : "); 
   String id = sc.nextLine(); 
   boolean found = false; 
     
   for (Flight f : Airline) { 
    if(f.getFlightID().equals(id)) { 
       
     System.out.println("Enter new fare : "); 
     double updatedFare = sc.nextDouble(); 
       
     f.fare = updatedFare; 
     System.out.println("Fare updated."); 
           found = true; 
           break; 
    } 
   } 
    
   if (!found) { 
    throw new FlightNotFoundException("Flight ID " + id + " not found."); 
   } 
  } 
   
  catch (FlightNotFoundException e) { 
              System.out.println("Error: " + e.getMessage()); 
             } 
   
  catch (InputMismatchException e) { 
           System.out.println("Invalid input! Please enter a numeric value for fare."); 
           sc.nextLine(); // Clear the buffer to avoid infinite loop 
  } 
} 
   
 void updateTime() { 
    
  System.out.println("Enter Flight ID : "); 
  String id = sc.nextLine(); 
    
  for (Flight f : Airline) { 
   if(f.getFlightID().equals(id)) { 
      
    System.out.println("Enter new departure time : "); 
    String updatedTime = sc.nextLine(); 
      
    f.departureTime = updatedTime; 
    System.out.println("Departure time updated."); 
            return; 
   } 
  } 
  System.out.println("Flight not found."); 
 } 
}   
   
 
//------------------- Booking Class ------------------- 
class Booking { 
  
   String bookingID; 
   String customerName; 
   String email; 
   double phone; 
   String flightID; 
   int seatsBooked; 
   static int idCounter = 1; 
    
// Constructor 
   public Booking(String bookingID, String customerName, String email, double phone, String flightID, int 
seatsBooked) { 
       this.bookingID = bookingID; 
       this.customerName = customerName; 
       this.email = email; 
       this.phone = phone; 
       this.flightID = flightID; 
       this.seatsBooked = seatsBooked; 
   } 
   
   //constructor overloading 
   public Booking() { 
   } 
   
   Scanner sc = new Scanner(System.in); 
   ArrayList<Flight> flightList = Admin.Airline; 
   
   // Personal details 
   public boolean createBooking() { 
       
       // Get customer name 
       System.out.print("Enter your name: "); 
       customerName = sc.nextLine(); 
 
       // Get customer email 
       System.out.print("Enter your email: "); 
       email = sc.nextLine(); 
 
       // Get customer phone number 
       System.out.print("Enter your phone number: "); 
       phone = sc.nextDouble(); 
       sc.nextLine(); 
       
       System.out.println("Available Flights:"); 
       for (Flight f : flightList) { 
           System.out.println("Flight ID: " + f.getFlightID() + " | Seats Avaliable: " + f.getAvailableSeats()); 
       } 
         
       System.out.print("Enter flight ID to book: "); 
       flightID = sc.nextLine(); 
       
       // Get number of seats to book 
       System.out.print("Enter number of seats to book: "); 
       seatsBooked = sc.nextInt(); 
       
       for (Flight f : flightList) { 
        if (f.getFlightID().equals(flightID)) { 
         if (f.bookSeats(seatsBooked)) { 
         
          bookingID = "B" + idCounter++; 
          System.out.println("Booking successful! Booking ID: " + bookingID); 
          sendConfirmation(); 
                     return true; 
        } 
         
        else { 
         System.out.println("Not enough seats available."); 
         return false; 
        } 
         } 
       } 
       System.out.println("Flight not found."); 
       return false; 
   } 
    
// Display booking info 
   public void displayBookingDetails() { 
       System.out.println("Booking ID           : " + bookingID); 
       System.out.println("Customer Name  : " + customerName); 
       System.out.println("Email                   : " + email); 
       System.out.println("Phone                  : " + phone); 
       System.out.println("Flight ID               : " + flightID); 
       System.out.println("Seats Booked      : " + seatsBooked); 
   } 
  
  public void sendConfirmation() { 
       System.out.println("\n--- Booking Confirmation Sent ---"); 
       System.out.println("To : " + email); 
       System.out.println("Subject : Booking Confirmation - ID " + bookingID); 
       System.out.println("Hello " + customerName + ","); 
       System.out.println("Your booking for Flight " + flightID + " is confirmed."); 
       System.out.println("Seats Booked: " + seatsBooked); 
       System.out.println("Thank you for choosing our airline!"); 
   } 
 
   Flight f; 
   public void updateBooking() { 
       System.out.println("\nWhat would you like to update?"); 
       System.out.println("1. Customer name"); 
       System.out.println("2. Number of seats"); 
       System.out.println("3. Contact number"); 
       System.out.println("4. Email"); 
       System.out.print("Enter your choice (1-4): "); 
       int choice = sc.nextInt(); 
       sc.nextLine(); 
 
       switch (choice) { 
           case 1: 
               System.out.print("Enter new name: "); 
               customerName = sc.nextLine(); 
               System.out.println("Name updated to: " + customerName); 
               break; 
 
           case 2: 
               System.out.print("Enter new number of seats: "); 
               int newSeats = sc.nextInt(); 
               int difference = newSeats - seatsBooked; 
               if (f.getFlightID().equals(flightID)) { 
                   if (difference <= f.getAvailableSeats()) { 
                    f.bookSeats(difference); 
                       seatsBooked = newSeats; 
                       System.out.println("Booking updated. New seats booked: " + seatsBooked); 
                   } else { 
                       System.out.println("Not enough seats available to update."); 
                   } 
               } else { 
                   System.out.println("Flight number mismatch."); 
               } 
               break; 
 
           case 3: 
               System.out.print("Enter new contact number: "); 
               phone = sc.nextDouble(); 
               System.out.println("Contact number updated to: " + phone); 
               break; 
 
           case 4: 
               System.out.print("Enter new email: "); 
               email = sc.nextLine(); 
               System.out.println("Email updated to: " + email); 
               break; 
 
           default: 
               System.out.println("Invalid choice."); 
       } 
   } 
} 
 
 
class Passenger { 
  
   String customerName; 
   String email; 
   String phone; 
   String destination; 
         
   ArrayList <Booking> booking = new ArrayList<>(); 
   Scanner sc = new Scanner(System.in); 
    
void viewAvailableFlight(){ 
     
    System.out.println("\nAvailable Flights:"); 
    if (Admin.Airline.isEmpty()) { 
             System.out.println("No flights available at the moment."); 
             return; 
       } 
     
    for (Flight F : Admin.Airline) { 
               F.displayFlightDetails(); 
       } 
        
       System.out.println("\nWould you like to search a flight by the destination ?"); 
       System.out.println("Yes!\tNo,Thank you!"); 
       String choice = sc.nextLine().toLowerCase(); 
       
     if(choice.equals("yes")) { 
           
         System.out.println("For which destination would you like to view the flights?"); 
         destination = sc.nextLine(); 
         boolean found = false; 
         for(Flight f : Admin.Airline) { 
           
          if(destination.equals(f.destination)) { 
           f.displayFlightDetails(); 
           found = true; 
          } 
         } 
         
         if(!found) { 
          System.out.println("No flights available for the destination."); 
         } 
     } 
     
     else { 
      for(Flight f : Admin.Airline){ 
       f.displayFlightDetails(); 
          } 
      } 
     } 
 
   void bookFlight() {   
    Booking b = new Booking(); 
     
     boolean confirm = b.createBooking(); 
         if(confirm){ 
             b.sendConfirmation(); 
             booking.add(b); 
             System.out.println("Booking confirmed and added."); 
         } 
     } 
 
   void viewBookingDetails(){ 
       
       System.out.println("Enter your booking ID: "); 
     String user_id = sc.nextLine(); 
     boolean found = false; 
     for(Booking b  : booking) { 
           
      if(b.bookingID.equals(user_id)) {   
       b.displayBookingDetails(); 
             found = true; 
             break; 
      } 
     } 
         
     if(!found) { 
      System.out.println("BOOKING ID NOT FOUND"); 
     } 
 } 
 
   void cancelBooking() { 
       
    System.out.println("Enter your booking ID to cancel the booking"); 
     String user_id = sc.nextLine(); 
         
     boolean found = false; 
     for(int i = 0; i < booking.size(); i++) { 
         if (booking.get(i).bookingID.equals(user_id)) { 
          booking.remove(i); 
             System.out.println("Booking cancelled successfully."); 
             found = true; 
             break; 
         } 
     } 
     if (!found) { 
      System.out.println("Booking ID not found."); 
     } 
 } 
} 
 
public class Airline_Management_System { 
 public static void main(String[]args) { 
  Scanner sc = new Scanner(System.in); 
  Admin admin = new Admin(); 
         Passenger passenger = new Passenger(); 
         Booking book = new Booking(); 
       
       int mainChoice; 
       do { 
           System.out.println("\n========== Flight Management System =========="); 
           System.out.println("1. Admin Login"); 
           System.out.println("2. Passenger Portal"); 
           System.out.println("3. Exit"); 
           System.out.print("Enter your choice: "); 
           mainChoice = sc.nextInt(); 
           sc.nextLine();  // Consume newline 
            
switch (mainChoice) { 
               case 1: 
                System.out.print("Enter Admin Password: "); 
                   String password = sc.nextLine(); 
                   if (admin.login(password)) { 
                    int adminChoice; 
                       do { 
                           System.out.println("\n--- Admin Menu ---"); 
                           System.out.println("1. Add New Flight"); 
                           System.out.println("2. View All Flights"); 
                           System.out.println("3. Update Fare"); 
                           System.out.println("4. Update Departure Time"); 
                           System.out.println("5. Logout"); 
                           System.out.print("Enter your choice: "); 
                           adminChoice = sc.nextInt(); 
                           sc.nextLine(); 
                           
                           switch (adminChoice) { 
                           
                           case 1: 
                               admin.Add_new_Flight(); 
                               break; 
                           
                           case 2: 
                               admin.View_all_Flight(); 
                               break; 
                           
                           case 3: 
                               admin.updateFare(); 
                               break; 
                           
                           case 4: 
                               admin.updateTime(); 
                               break; 
               
                           case 5: 
                               System.out.println("Logging out..."); 
                               break; 
                           
                           default: 
                               System.out.println("Invalid choice. Try again."); 
                       } 
                   } while (adminChoice != 5); 
               } 
               else { 
                   System.out.println("Invalid password. Access denied."); 
               } 
               break; 
                 
               case 2: 
                   int passengerChoice; 
                   do { 
                       System.out.println("\n--- Passenger Menu ---"); 
                       System.out.println("1. View Available Flights"); 
                       System.out.println("2. Book Flight"); 
                       System.out.println("3. View Booking Details"); 
                       System.out.println("4. Cancel Booking"); 
                       System.out.println("5. Update booking details"); 
                       System.out.println("6. Exit to Main Menu"); 
                       System.out.print("Enter your choice: "); 
                       passengerChoice = sc.nextInt(); 
                       sc.nextLine(); 
                       switch (passengerChoice) { 
                           case 1: 
                               passenger.viewAvailableFlight(); 
                               break; 
                           
                           case 2: 
                            passenger.bookFlight(); 
                               break; 
                           
                           case 3: 
                               passenger.viewBookingDetails(); 
                               break; 
                           
                           case 4: 
                               passenger.cancelBooking(); 
                               break; 
                               
                           case 5: 
                            book.updateBooking(); 
                            break; 
                             
                           
                           case 6: 
                               System.out.println("Returning to main menu..."); 
                               break; 
                           
                           default: 
                               System.out.println("Invalid choice. Try again."); 
                       } 
                   } while (passengerChoice != 6); 
                   break; 
               case 3: 
                   System.out.println("Thank you for using Flight Management System. Goodbye!"); 
                   break; 
               default: 
                   System.out.println("Invalid choice. Try again."); 
           } 
       } while (mainChoice != 3); 
sc.close(); 
} 
}