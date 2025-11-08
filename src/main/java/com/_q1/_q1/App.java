

package com._q1._q1;

/**
 * Main application class for Movie Ticket Sales Report
 * Displays ticket sales data and calculates totals
 */

public class App {

    public static void main(String[] args) {
        //Q.1.1 - Create array with movie names
        String[] movies = {"Napoleon", "Oppenheimer"};
        
        //Q.1.1 - Create 2D array to store monthly sales for each movie
        //Rows represent movies, columns represent months (JAN, FEB, MAR)
        int[][] movieSales = {
            {3000, 1500, 1700},  // Napoleon sales
            {3500, 1200, 1600}   // Oppenheimer sales
        };
        
        //Q.1.1 - Array to store month names for the report header
        String[] months = {"JAN", "FEB", "MAR"};
        
        //Q.1.2 - Create instance of MovieTickets to use calculation methods
        MovieTickets ticketCalculator = new MovieTickets();
        
        //Q.1.1 - Array to store total sales for each movie
        int[] totalSales = new int[movies.length];
        
        //Q.1.1 - Print the report header
        System.out.println("MOVIE TICKET SALES REPORT - 2024");
        System.out.println();
        
        //Q.1.1 - Print column headers with proper spacing
        System.out.print("                    ");
        for (String month : months) {
            System.out.printf("%-20s", month);
        }
        System.out.println();
        
        //Q.1.1 - Print separator line
        System.out.println("------------------------------------------------------------------------");
        
        //Q.1.1 - Loop through each movie to display sales data
        for (int i = 0; i < movies.length; i++) {
            //Q.1.1 - Print movie name with proper formatting
            System.out.printf("%-20s", movies[i]);
            
            //Q.1.1 - Print sales for each month
            for (int j = 0; j < months.length; j++) {
                System.out.printf("%-20d", movieSales[i][j]);
            }
            System.out.println();
            
            //Q.1.2 - Calculate and store total sales for this movie
            totalSales[i] = ticketCalculator.TotalMovieSales(movieSales[i]);
        }
        
        System.out.println();
        
        //Q.1.1 - Display total ticket sales for each movie
        for (int i = 0; i < movies.length; i++) {
            System.out.println("Total movie ticket sales for " + movies[i] + totalSales[i]);
        }
        
        System.out.println();
        
        //Q.1.2 - Find and display the top performing movie
        String topPerformer = ticketCalculator.TopMovie(movies, totalSales);
        System.out.println("Top performing movie: " + topPerformer);
    }
}
