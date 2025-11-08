package com._q1._q1;

/**
 * Interface for movie ticket operations
 * Defines methods for calculating sales and finding top movies
 */
public interface IMovieTickets {
    
    /**
     * Calculates the total sales for a movie
     * @param movieTicketSales array containing monthly ticket sales
     * @return total sales across all months
     */
    int TotalMovieSales(int[] movieTicketSales);
    
    /**
     * Determines which movie had the highest sales
     * @param movies array of movie names
     * @param totalSales array of total sales for each movie
     * @return name of the top performing movie
     */
    String TopMovie(String[] movies, int[] totalSales);
}
