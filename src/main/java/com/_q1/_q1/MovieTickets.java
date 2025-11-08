package com._q1._q1;


/**
 * Handles movie ticket calculations
 * Implements methods to process sales data and identify top performers
 */
public class MovieTickets implements IMovieTickets {
    
    /**
     * Adds up all monthly ticket sales for a single movie
     * @param movieTicketSales array with sales for each month
     * @return total number of tickets sold
     */
    @Override
    public int TotalMovieSales(int[] movieTicketSales) {
        //Q.1.2 - Initialize variable to store running total
        int total = 0;
        
        //Q.1.2 - Loop through each month's sales and add to total
        for (int sales : movieTicketSales) {
            total += sales;
        }
        
        //Q.1.2 - Return the calculated total
        return total;
    }
    
    /**
     * Finds the movie with the highest total sales
     * @param movies array containing movie names
     * @param totalSales array containing total sales for each movie
     * @return name of the movie with highest sales
     */
    @Override
    public String TopMovie(String[] movies, int[] totalSales) {
        //Q.1.2 - Start by assuming first movie is the top performer
        String topMovie = movies[0];
        int highestSales = totalSales[0];
        
        //Q.1.2 - Check each movie to find the one with highest sales
        for (int i = 1; i < movies.length; i++) {
            if (totalSales[i] > highestSales) {
                highestSales = totalSales[i];
                topMovie = movies[i];
            }
        }
        
        //Q.1.2 - Return the name of the top performing movie
        return topMovie;
    }
}
