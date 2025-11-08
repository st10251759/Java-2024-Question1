/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com._q1._q1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for MovieTickets class
 * Verifies that calculations work correctly
 */
public class MovieTicketsTest {
    
    /**
     * Q.1.3 - Test to verify total sales calculation is correct
     * Supplies sample ticket sales data and checks if total is calculated properly
     */
    @Test
    public void CalculateTotalSales_ReturnsExpectedTotalSales() {
        //Arrange - Set up test data
        MovieTickets calculator = new MovieTickets();
        int[] testSales = {3000, 1500, 1700};  // Sample monthly sales
        int expectedTotal = 6200;  // What we expect the total to be
        
        //Act - Run the method we're testing
        int actualTotal = calculator.TotalMovieSales(testSales);
        
        //Assert - Check if the result matches what we expected
        assertEquals(expectedTotal, actualTotal, "Total sales should be 6200");
    }
    
    /**
     * Q.1.3 - Test to verify the top movie is identified correctly
     * Provides movie names and sales data to check if highest seller is found
     */
    @Test
    public void TopMovieSales_ReturnsTopMovie() {
        //Arrange - Set up test data
        MovieTickets calculator = new MovieTickets();
        String[] testMovies = {"Napoleon", "Oppenheimer"};
        int[] testTotalSales = {6200, 6300};  // Oppenheimer has higher sales
        String expectedTopMovie = "Oppenheimer";
        
        //Act - Run the method we're testing
        String actualTopMovie = calculator.TopMovie(testMovies, testTotalSales);
        
        //Assert - Check if the correct movie was identified
        assertEquals(expectedTopMovie, actualTopMovie, "Top movie should be Oppenheimer");
    }
}