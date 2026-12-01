import java.util.Scanner;

public class Main {
    // Initialize cinema hall with 'O' (empty seats)
    public static void initializeCinemaHall (
            char[][] cinemaHall
    ) {
        // Loop for each seat and assign 'O' to it
        for ( int rowIndex = 0; rowIndex < cinemaHall.length; rowIndex++ ) {
            for ( int columnIndex = 0; columnIndex < cinemaHall[0].length; columnIndex++ ) {
                cinemaHall[rowIndex][columnIndex] = 'O';
            }
        }
    }

    // Function to get the cinema hall size (pass "rows" for rows and "columns" for columns
    public static int getCinemaHallSize (
            Scanner inputScanner,
            String dimension
    ) {
        int dimensionSize;
        do {
            System.out.print( "Please enter the number of " + dimension + " in the cinema hall: ");
            dimensionSize = inputScanner.nextInt();
            if ( dimensionSize <= 0 ) {
                System.out.println("Invalid number of " + dimension + " entered!!! Number of " + dimension + " must be greater than 0");
            }
            else {
                break;
            }
        } while (true);

        return dimensionSize;
    }

    // Function to display current cinema hall layout
    public static void displayCinemaSeats (
            char[][] cinemaSeats
    ) {
        System.out.println( "Here is the cinema current layout:" );

        // Loop for each seat and print the seat current status
        for ( int rowIndex = 0; rowIndex < cinemaSeats.length; rowIndex++ ) {
            for ( int columnIndex = 0; columnIndex < cinemaSeats[0].length; columnIndex++ ) {
                System.out.print( cinemaSeats[rowIndex][columnIndex] );
                if ( columnIndex < (cinemaSeats[0].length - 1) ) {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    // checks if the seat is invalid:
    // 1) If the row number is not between 0 and number of cinema hall rows
    // 2) If the column number is not between 0 and number of cinema hall columns
    public static boolean checkInvalidSeat (
            char[][] cinemaSeats,
            int rowNumber,
            int columnNumber
    ) {
        int numRows = cinemaSeats.length;
        int numColumns = cinemaSeats[0].length;

        return (
                (rowNumber < 0 || rowNumber >= numRows)
                || (columnNumber < 0 || columnNumber >= numColumns)
        );
    }

    // books a cinema seat
    public static boolean bookCinemaSeat (
            Scanner inputScanner,
            char[][] cinemaSeats
    ) {
        int numRows = cinemaSeats.length;
        int numColumns = cinemaSeats[0].length;

        System.out.print("Please enter the row number (0-" + (numRows - 1) + ") ");
        System.out.println("and column number (0-" + (numColumns - 1) + ") of the seat you want to book separated by space:");

        int rowNumber = inputScanner.nextInt();
        int columnNumber = inputScanner.nextInt();

        // If the seat dimensions is out of bounds, print an error message and exit the function
        if ( checkInvalidSeat(cinemaSeats, rowNumber, columnNumber) ) {
            System.out.println( "Invalid seat entered!!! Please try again" );
            return false;
        }

        // If the seat is already booked, exit the function
        if ( cinemaSeats[rowNumber][columnNumber] == 'X' ) {
            System.out.println( "Sorry! Seat is already booked. Please try another seat" );
            return false;
        }

        // book the seat and print a success message
        cinemaSeats[rowNumber][columnNumber] = 'X';
        System.out.println("Seat successfully booked!! Enjoy the movie :)");
        return true;
    }

    // cancel a seat booking
    public static boolean cancelSeatBooking (
            Scanner inputScanner,
            char[][] cinemaSeats
    ) {
        int numRows = cinemaSeats.length;
        int numColumns = cinemaSeats[0].length;

        System.out.print("Please enter the row number (0-" + (numRows - 1) + ") ");
        System.out.print("and column number (0-" + (numColumns - 1) + ") of the seat you want to cancel its booking ");
        System.out.println("separated by space:");

        int rowNumber = inputScanner.nextInt();
        int columnNumber = inputScanner.nextInt();

        if ( checkInvalidSeat(cinemaSeats, rowNumber, columnNumber) ) {
            System.out.println( "Invalid seat entered!!! Please try again" );
            return false;
        }

        // If the seat is already free, print an error message and exit the function
        if ( cinemaSeats[rowNumber][columnNumber] == 'O' ) {
            System.out.println( "Seat is already free!! No need to cancel the booking" );
            return false;
        }

        cinemaSeats[rowNumber][columnNumber] = 'O';
        System.out.println("Seat booking successfully cancelled");
        return true;
    }

    // Display the number of seats taken and available
    public static void showCinemaHallStats (
            int numBookedSeats,
            int numAvailableSeats
    ) {
        System.out.println("Number of booked seats = " + numBookedSeats);
        System.out.println("Number of Available seats = " + numAvailableSeats);
    }

    // Display all movies names
    public static void showAllMovies (
            String[] movies
    ) {
        System.out.println("Available Movies:");
        for ( int index = 0; index < movies.length; index++ ) {
            System.out.println( (index + 1) + ") " + movies[index] );
        }
    }

    public static void main ( String[] args ) {
        Scanner inputScanner = new Scanner(System.in);
        System.out.println( "Welcome to our Cinema !!!" );

        // Get the cinema hall size
        int numRows = getCinemaHallSize(inputScanner, "rows");
        int numColumns = getCinemaHallSize(inputScanner, "columns");

        // Initialize cinema hall array
        char[][] cinemaHall = new char[numRows][numColumns];
        initializeCinemaHall(cinemaHall);

        // Initialize the variables for cinema stats
        int totalSeatsNum = numRows * numColumns;
        int numBookedSeats = 0;
        int numAvailableSeats = totalSeatsNum;

        // Get the number of movies available
        int numMovies;
        do {
            System.out.print("Please enter the number of movies currently in display: ");
            numMovies = inputScanner.nextInt();

            if ( numMovies <= 0 ) {
                System.out.println("Invalid number of movies entered!!");
            }
            else {
                break;
            }
        } while (true);

        inputScanner.nextLine();

        // Initialize the movies array
        String[] movies = new String[numMovies];

        // Get the names of movies from user
        for ( int index = 0; index < movies.length; index++ ) {
            System.out.print( "Please enter the name of movie no." + (index + 1) + ": ");
            movies[index] = inputScanner.nextLine();
        }

        int userChoice;
        do {
            // If >= 80% of the total seats is booked, display a warning message
            if ( numBookedSeats >= 0.8 * totalSeatsNum ) {
                System.out.println( "WARNING!!! The cinema hall is almost full" );
            }
            System.out.println("============ Menu ============");
            System.out.println("1. Display seats");
            System.out.println("2. Book seat");
            System.out.println("3. Cancel booking");
            System.out.println("4. Show all movies");
            System.out.println("5. Show number of available and booked seats");
            System.out.println("0. Exit");
            System.out.println("==============================");

            System.out.print("Please enter your choice: ");
            userChoice = inputScanner.nextInt();
            inputScanner.nextLine();
            if ( userChoice == 0 ) {
                System.out.println("Thank you for using our program!!!");
                break;
            }

            switch ( userChoice ) {
                case 1 -> displayCinemaSeats(cinemaHall);
                case 2 -> {
                    if ( bookCinemaSeat(inputScanner, cinemaHall) ) {
                        numBookedSeats++;
                        numAvailableSeats--;
                    }
                }
                case 3 -> {
                    if ( cancelSeatBooking(inputScanner, cinemaHall) ) {
                        numBookedSeats--;
                        numAvailableSeats++;
                    }
                }
                case 4 -> showAllMovies(movies);
                case 5 -> showCinemaHallStats(numBookedSeats, numAvailableSeats);
                default -> System.out.println( "Invalid Choice!! Please try again" );
            }

        } while ( true );



        inputScanner.close();
    }
}