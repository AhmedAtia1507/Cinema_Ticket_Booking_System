import java.util.Scanner;

public class Main {
    public static void initializeCinemaHall (
            char[][] cinemaHall
    ) {
        for ( int rowIndex = 0; rowIndex < cinemaHall.length; rowIndex++ ) {
            for ( int columnIndex = 0; columnIndex < cinemaHall[0].length; columnIndex++ ) {
                cinemaHall[rowIndex][columnIndex] = 'O';
            }
        }
    }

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
    public static void main ( String[] args ) {
        Scanner inputScanner = new Scanner(System.in);
        System.out.println( "Welcome to our Cinema !!!" );

        int numRows = getCinemaHallSize(inputScanner, "rows");
        int numColumns = getCinemaHallSize(inputScanner, "columns");

        char[][] cinemaHall = new char[numRows][numColumns];
        initializeCinemaHall(cinemaHall);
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



        inputScanner.close();
    }
}