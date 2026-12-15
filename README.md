# CS611 Final Project
## Movie Theater
---------------------------------------------------------------------------
Name: Daniel Matuzka
Email: dmatuzka@bu.edu
Student ID: U69023000

Name: Riya Patel
Email: rpatel11@bu.edu
Student ID: U40501820

Name: Bill Vu
Email: billvu@bu.edu
Student ID: U50756340

## Files
---------------------------------------------------------------------------

Demo.java: Starts the app (called by Main). On the very first run, if there is no stored data yet, creates a TicketingSystem with sample data (movies, theaters with seating arrangements and snack menus, screenings, accounts, bookings) and persists it. On every later run all the previously saved data is loaded instead.

Main.java: The program starts by calling Demo.play().



bookable/

Bookable.java: Abstract base class for any object a customer can book for a screening. Holds price - state shared by all bookable objects, defines methods for booking and cancelling a reservation. Requires every subclass extending it to provide a readable label for the GUI.

Seat.java: Abstract class for a seat in an indoor theater, identified by row letter and a seat number. Subclasses define the category of the seat along with its amenities. Extends Bookabale.

LuxurySeat.java, EnhancedSeat.java, BasicSeat.java: Three classes to represent different categories of seats in an indoor theater. Have their own default price and list of amenities. Extend Seat.

ParkingSpace.java: A numbered parking space at a drive-in theater with a default price. Extends Bookable.

GeneralAdmission.java: A person’s general admission spot at an outdoor theater with a default price. Extends Bookable.



customer/

Customer.java: A user of our online theater booking system. Has a name, an email address and a password along with the service tier and a list of reserved bookings/tickets. Handles validation of email and password, changing the password, upgrading to Preferred status and tracking benefits such as discounts on tickets.

CustomerService.java: Interface for a customer’s membership tier. A tier has a name, discount rate, cancellation policy and a list of benefits. Has a default method that calculates the final ticket price with applied benefits.

BasicService.java: Default tier for every new customer of the application. Provides no benefits. Implements CustomerService.

PreferredService.java: Upgraded tier, which requires a one-time payment from the customer. Gives 10% off every ticket and free cancellation. Implements CustomerService.



gui/

BookingsListener.java: An ActionListener that, upon detecting an action, takes you to the Manage Bookings tab.

BrowsePanel.java: The home page of the application after a customer signs in. Displays available movies in a grid with their posters and names. Selecting a movie navigates to the Screenings page. Also provides buttons to navigate to the Search and Account pages. Extends JPanel.

ChangePasswordPanel.java: Change password tab on the Account page. Lets a customer change their password after checking the current password and validating the new password. Extends JPanel.

ConfirmationPanel.java: A JPanel with a MainFrame, a Screening, a List of Tickets, and JComponents. It displays a confirmation for the customer, the Screening details, and the details of each Ticket. It has a “Home” button and a “Bookings” button. Extends JPanel.

HomeListener.java: An ActionListener with a MainFrame. Upon detecting an action, it takes you to the Home (Browse) page.

MainFrame.java: The single main window of the app. Holds all pages together in a CardLayout and switches between them upon user requests. Keeps track of the currently signed-in customer, loads all the data on startup and saves it when the window is closed. Extends JFrame.

MakeBookingPanel.java: Allows customers to select one or more available seats or spots for a chosen screening. Displays the theater's bookable spots in a grid, using different colors to distinguish available, unavailable, and selected spots. Also displays the number of available and selected spots and prevents customers from going to the next page without selecting at least one spot. Extends JPanel.

ManageBookingsPanel.java: Bookings tab on the Account page. Shows the customer’s tickets in a table (movie, theater, time, seat/spot, price) and lets the customer cancel a chosen booking. Extends JPanel.

ScreeningsPanel.java: Displays upcoming screenings for a selected movie, organized by theater. Shows the theater name and the available screening times, allowing the customer to select a screening and proceed to the booking page. Displays a message if no upcoming screenings are available. Extends JPanel.

SearchPanel.java: A JPanel with a MainFrame and JComponents. It has a “Home” button, a search bar, a “Search” button, and an “Account” button. It displays Movies and Theaters based on the search bar contents. Extends JPanel.

SignInPanel.java: First page of the application upon start. Customers can sign in with their email and password or open the sign-up page. Extends JPanel.

SignUpPanel.java: Creates a new account. Checks and validates each field upon entry, returns clear error messages to the users. Saves the newly created account and immediately signs the customer in. Extends JPanel.

SnacksPanel.java: A JPanel with a MainFrame, a Ticket, and JComponents. It displays theater details, snacks and counters, and whether there’s an additional fee. It has a “Home” button and a “Confirm Purchase” button. Extends JPanel.

AccountPanel.java: The Account page of the application. Shows the signed-in customer’s name, email, service tier. Has tabs for membership status and upgrade, booking, password change. Has Back and Sign Out buttons as well. Extends JPanel.

UpgradePanel.java: Membership tab on the Account page. Compares benefits of BAsic and Preferred service tiers and lets a Basic customer upgrade to Preferred. Extends JPanel.



persistence/

DataStore.java: Handles persistence of the data between runs of the application. Saves and loads all app data from theater_data.ser using Java serialization. Saves the whole TicketingSystem object, which automatically saves every object reachable from it (theaters, movies, screenings, customers, tickets, etc.). For this to work, every one of these classes implements the Serializable interface. If the theater_data.ser file is missing or unreadable, the app starts with sample data instead.



theater/

Concession.java: An interface with a method that, given a List of Snacks, sums each price

Delivery.java: An interface with a delivery fee. It has a method that, given a List of Snacks, sums each price and adds the delivery fee.

DriveInTheater.java: A Theater with a List of ParkingSpaces. It implements Concession, which has a default method for calculating a purchase of Snacks.

IndoorTheater.java: A Theater that has a List of Seats. It implements Concession, which has a default method for calculating a purchase of Snacks.

OutdoorTheater.java: A Theater with a List of GeneralAdmissions. It implements Delivery, which has a default method for calculating a purchase of Snacks.

Snack.java: Has a name and a price. The price is never negative.

Theater.java: Has a name, a city name, a List of Screenings, and a List of Snacks. Has a method that properly adds a Screening.



ticketing/

Movie.java: Represents a movie available in the ticketing system. Stores the movie's name, genre, rating, runtime, release date, and poster image path. Provides getter methods to access this information and a method to retrieve the movie poster as an ImageIcon. Implements Serializable.

MovieRating.java: Enum representing the available movie ratings: G, PG, PG13, R, and NR.

Screening.java: Represents a scheduled showing of one or more movies at a particular theater and time. Tracks which bookable spots have been reserved for that screening, determines availability, and handles reserving and cancelling spots. Also calculates the total runtime and ending time for screenings, including double features. Implements Serializable.

Ticket.java: Represents a customer's reservation for a particular bookable spot at a screening. Stores a unique ticket ID, price, status, customer, screening, and reserved spot. Handles ticket status updates and checks whether a ticket is still valid (not cancelled and the screening has not started). Implements Serializable.

TicketStatus.java: Enum representing the two possible ticket statuses: RESERVED and CANCELLED.

TicketingSystem.java: Central class that manages the application's movies, theaters, and customer accounts. Handles creating accounts, adding movies and theaters, scheduling single screenings and double features, searching for movies and theaters, retrieving available screenings, booking individual or group tickets, and cancelling reservations. Also validates inputs and prevents duplicate accounts, movies, and theaters. Implements Serializable.


## Notes
---------------------------------------------------------------------------

1. Bookable is an abstract class because every bookable object shares the same price logic. Seat, ParkingSpace and GeneralAdmission only add what makes them different. Screening and TIcket only work with Bookable, so they never need to know what kind of theater or spot they are dealing with. This design also facilitates adding new types of spot by just creating a new subclass of Bookable.
2. Whether a certain spot is reserved is tracked by each individual screening Object, not by the Bookable object itself. The same bookable object is a part of every screening in its theater, so the spot might be reserved for one screening, but free for another one.
3. Customer tiers use the Strategy pattern: a Customer holds a CustomerService field and asks it for discounts and cancellation refunds. Upgrading swaps initial BasicService for PreferredService. CustomerService is an interface because tiers share no similar data. Adding a new tier would require creating another class that implements the CustomerService interface.
4. TicketingSystem uses the Customer’s email field value to compare whether two Customer objects are equal. This is how the system refuses multiple duplicate accounts on the same email.
5. Persistence uses Java serialization because all of the application's data is ultimately stored inside one TicketingSystem object. This object has pointers to customers, theaters, movies, screenings. Serialization allows us to automatically save and restore the object as it was. Data is saved after every change and when the window closes.
6. The classes saved by DataStore implement Serializable: TicketingSystem, Movie, Screening, Ticket, Theater, Snack, Bookable, Customer and CustomerService. Serializable has no methods, it only marks a class whose objects may be written to a file. Subclasses automatically inherit this property.
7. DriveInTheater and OutdoorTheater always show double features. Theater has a requiresDoubleFeature method, and Theater.addScreening method enforces this rule so it cannot be bypassed.
8. When retrieving screenings for a movie, the TicketingSystem groups them by theater and sorts each theater's screenings chronologically. This makes it easier for the GUI to display available showtimes in an organized way.
9. When searching for a movie, you can search by name, genre, or year rather than a date for easier use.
10. We are using enums to standardize choices for MovieRating and TicketStatus. This prevents errors from typos or duplicates, and ensures that a logical value is assigned.
11. All the different GUI pages are JPanels inside one MainFrame (CardLayout) instead of separate windows. MainFrame switches between pages by calling showPage(), pages never interact with one another. Pages reload their data every time they are opened through the refresh() method, so that they are always up-to-date.
12. Sample data is only created when there is no saved data file. To reset the app and add sample data, delete the existing theater_data.ser file and run the app. The Demo file creates a few test accounts upon start: daniel@example.com, riya@example.com, bill@example.com (password is “password”); or you can create your own.


## How to compile and run
---------------------------------------------------------------------------
1. Navigate to the project directory containing the source files in the terminal
2. Run the following commands:
mkdir out
javac -d out *.java bookable/*.java customer/*.java gui/*.java persistence/*.java theater/*.java ticketing/*.java
java -cp out Main

3. Sign in with one of the sample accounts or create a new one:

    daniel@example.com / password
    riya@example.com / password
    bill@example.com / password
