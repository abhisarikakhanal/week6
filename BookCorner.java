
/**
 * Write a description of class BookCorner here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BookCorner
{
        public static void main(String[] args) 
        {       // Main method starts

        String[] categories = {"Fiction", "Nepali"}; // 1D array of categories

        String[][] titles = {                      // 2D array for book titles
                {"Asahamati - 5"},                 // Title for Fiction
                {"Seto Dharti"}                    // Title for Nepali
        };

        double[][] prices = {                      // 2D array for prices
                {750.0},                           // Price for Fiction book
                {650.0}                            // Price for Nepali book
        };

        for (int i = 0; i < categories.length; i++) 
        { // Loop through categories
            System.out.println("Category: " + categories[i]); // Print category

            for (int j = 0; j < titles[i].length; j++) 
            { // Loop through 2D arrays

                if (titles[i][j] != null)
                {         // Check if title is not null
                    System.out.println("  Title: " + titles[i][j]); // Print title
                } else
                {                            // If title is null
                    System.out.println("  Title: [null]"); // Print null message
                }

                System.out.println("  Price: " + String.format("%.2f", prices[i][j])); //format 2 decimal 
            }

            System.out.println();                   // Blank line after each category
        }
    }
}