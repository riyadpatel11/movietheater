# Design Documentation

## 1. Class Structure (Object Model)
---------------------------------------------------------------------------

TicketingSystem is the central class of our model. It holds the lists of movies, theaters and customers. It also contains the functionality the rest of the application needs: creating accounts, adding movies and theaters, scheduling screenings, searching movies and theaters, booking tickets and cancelling them. It laso acts as the root object that gets saved and loaded by DataStore to achieve persistence in between runs.

A Movie stores its name, genre, MovieRating (an enum: G, PG, PG13, R, NR), runtime, release date and the path to its poster image.

Theater is an abstract class with a name, city, a menu of Snacks, and a list of Screenings. It has three subclasses, one for each type of theater: IndoorTheater that has Seats, DriveInTheater with ParkingSpaces and OutdoorTheater with GeneralAdmission spots. Every subclass implements the getSpots() method, which returns its spots as a list of Bookable, so the application can easily interact with any theater regardless of its kind. IndoorTheater and DriveInTheater implement the Concession interface, while OutdoorTheater implements the Delivery interface (snacks bought at the counter vs delievered to the spot).

A Snack has a name and a price, and each Theater has its own menu of Snacks. The theater declares an abstract method buySnacks(), and each subclass decides how snacks are bought. This depends on whether a Theater implements Concession or Delivery interface. The snacks a customer buys are stored in their Ticket, so they appear together with the booking.

A Screening object represents one showing of one or more movies at a specific theater at one given time. Holds a list of movies shown, so that both single and double feature showing can be represented by the same class. The Screening keeps track of which Bookable spots are reserved for it, and whether the showing itself has started or is sold out.

Bookabe is the abstract class for any spot a customer can book in any theater. Require every subclass to provide a readable label that is used in GUI. Seat is an abstract class for indoor spots, identified by row letter and number. LuxurySeat, EnhancedSeat and BasicSeat all extend it with their own default price and provided amenities. ParkingSpace and GeneralAdmission extend Bookable directly.

A Customer has a name, an email (treated as a unique id in our implementation), and a password, a list of Tickets and CustomerService. CustomerService is an interface for a customer's membership tier, implemented by BasicService and PreferredService. Each tier provides a name, discount rate, cancellation policy, a list of benefits, and a default method that calculates the final ticket price with applied benefits.

A Ticket connects a Customer, a Screening and a Bookable, and stores its id, price and TicketStatus (an enum: RESERVED, CANCELLED).


## 2. Object and GUI Relationship
---------------------------------------------------------------------------

The GUI has just one JFrame - MainFrame. Every page is a JPanel. MainFrame holds all pages in a CardLayout and switches between them with showPage(), so the application runs in a single window instead of constantly opening new windows. MainFrame also holds the TicketingSystem and the signed-in Customer, and provides saveData(), so every page can reach the model through MainFrame.

The pages are SignInPanel, SignUpPanel, BrowsePanel (home page after signing in), SearchPanel, ScreeningsPanel, MakeBookingsPanel, ConfirmationPanel, SnacksPanel and AccountPanel. AccountPanel contains three tabs, each its own JPanel: UpgradePanel, ManageBookingsPanel and ChangePasswordPanel. Each page is described in the README.

A booking goes through pages in order: Browse or Search -> Screenings -> MakeBooking -> Confirmation. Each step passes the selected object to the next page through MainFrame.

The GUI never contains any business rules. For example, SignUpPanel asks Customer whether an email or password is valid and asks TicketingSystem whether an email is already used. The panels only collect input, call the object model methods and display the result to the user. The model classes also never import Swing (Movie only creates an ImageIcon from its poster path for the GUI to display).

Pages never call each other directly. They use MainFrame to switch pages, get the signed-in customer or save data, so a page can easily be changed or replaced without the need to modify any other pages.

Button clicks use the Observer pattern that Swing is built on: each button notifies its ActionListener, and the listener then calls a private method of the page defined by us that does the work.


## 3. Persistence
---------------------------------------------------------------------------

The DataStore class saves and loads the whole TicketingSystem object to and from theater_data.ser using Java serialization. Since TicketingSystem holds all movies, theaters and customers, it also saves every single object reachable from it. Loading rebuilds the same objects with all the relationships between them intact. For example, a Ticket still points to the same Customer and Screening. To make all this possible, TicketingSystem, Movie, Screening, Ticket, Theater, Snack, Bookable, Customer and CustomerService all implement Serializable, and their subclasses inherit it.

MainFrame loads all of the data on startup and saves it when the window is eventually closed. Pages also make calls to saveData() right after any change (new account, upgrade, password change, etc.), so nothing is lost even when the app closes unexpectedly. If there is no data file yet, Demo fills a new TicketingSystem with sample data.


## 4. Design Choices
---------------------------------------------------------------------------

Bookable is an abstract class while CustomerService is an interface. Every bookable spot shares the price fields and its validation, so doing this allows us to write the code just once in Bookkable. The membership tiers share no data, only similar behavior, so an interface fits better.

Reservations (bookings) are tracked by Screening, not by the Bookable itself. This is because the same spot belongs to every screening in its theater, so it can be reserved for one screening and free for another. Keeping a list of reserved spots inside the Screening object lets the Bookable objects be shared.

Drive-in and outdoor theaters always show double features. Instead of checking the type of theater with instanceof, we implemented a requiresDoubleFeature() method inside the Theater class. By default it returns true, but DriveInTheater and OutdoorTheater override it to always return true. Theater.addScreening() uses this method to reject adding showings with a single movie, so the rule is enforced by the theater itself and cannot be bypassed in any way in our application.

Two customers with the same email are considered equal, which is how TicketingSystem refuses duplicate accounts.

Customer membership tiers use the Strategy pattern. A Customer object holds a CustomerService object and asks it for the discount rates and cancellation refunds. When a Customer object is first created, it has an instance of BasicService stored in its customerService field. Upgrading to Preferred status replaces that BasicService object with a PreferredService object.


## 5. Benefits of the Design
---------------------------------------------------------------------------

A new kind of Theater would only require creating a new subclass of Theater that implements getSpots(). A new kind of Bookable spot only requires a new subclass of Bookable as well. Screening, Ticket, TicketingSystem and the GUI pages already work with Theater and Bookable, so nothing is going to change there.

A new membership tier, such as VIP tier, only requires a new class that implements CustomerService. New features can be added to CustomerService as default methods. Pricing, refunds and any other benefits that are shown on the Account page all come from the Customer.customerService field, so the CUstomer and the GUI do not change.

A new page only requires a new JPanel and one line in MainFrame to add to the CardLayout. Since pages only talk to MainFrame and our object model, existing pages are not affected in any way.

Search logic lives in TicketingSystem, which returns plain lists of movies and theaters. A new search option, such as search by rating, only needs a new method there and a call from SearchPanel.

Movies, theaters, screenings and sample accounts are created in Demo, so more sample data can be added without changing any other files.