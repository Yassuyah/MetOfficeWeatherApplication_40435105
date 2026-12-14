/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



/**
 *
 * @author 40435105
 */
import java.util.*;
public class MetOfficeWeatherApplications_40435105 {

    public static void main(String[] args) {
       
        Scanner s =new Scanner(System.in); //This is used for user input
       
        //Creating a static array to store months of a year
        String MONTHS[]={"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"};
       
        //Creating two additional arrays to store temperature for 2025 and 2026
        int tempYear2025[] = new int[12];
        int tempYear2026[] = new int[12];
       
        // Asking the user to enter average temperature for 2025 and 2026 in London
        System.out.println("Welcome to Met Office - Weather Analysis Application");
       
        //Using a for loop for efficient processing of user input
        for(int i=0; i<MONTHS.length; i++)
        {
            System.out.println("Enter the average temperature in London for "+MONTHS[i]);
            System.out.print("2025: ");
            tempYear2025[i]= s.nextInt();
            System.out.print("2026: ");
            tempYear2026[i]= s.nextInt();        
        }
       
        //Using a for loop to for efficient display of temperature data
        System.out.println("Average temperature in London");
        System.out.println("Month \t 2025 \t 2026");
        for(int i=0; i<MONTHS.length; i++)
        {
           System.out.println("--------------------------");
           System.out.println(MONTHS[i]+"\t"+tempYear2025[i]+"\t"+tempYear2026[i]);
         
       
        }
       
        /*this part of code will calculate average temperatures for 2025 and 2026.
        Average is calculated by adding all the temperatures (total), and then dividing by 12.
        The total will be performed using for loop.
        */
       
        float sumYear2025 = 0.0f; //float is used to calculate decimal numbers.
        float sumYear2026 = 0.0f;
       
        for (int i=0; i<MONTHS.length; i++)
        {
           sumYear2025 = sumYear2025 + tempYear2025[i];
           sumYear2026 = sumYear2026 + tempYear2026[i];
        }
        System.out.println("Average temperature for 2025 is "+ (sumYear2025/12));
        System.out.println("Average temperature for 2026 is "+ (sumYear2026/12));
       
        /*
        This part of code will compare the average temperatures for 2025 and 2026.
        If they are the same, return true. Else return false.
        The comparison will be performed for all 12 months, using for loop.
        */
       
        for(int i=0; i<MONTHS.length; i++)
        {
          if(tempYear2025[i]==tempYear2026[i])
          {
              System.out.println(MONTHS[i]+" : True");
              System.out.println("--------------------------");
          }
          else
          {
              System.out.println(MONTHS[i]+" : False");
              System.out.println("--------------------------");            
          }
       
        }
        /*
        This part of code is used to search adnd display the average temperature for a particular month.
        This will be done using the linear search algorithm.
        The program will display the average temperatures for both years: 2025 and 2026
        */
        System.out.println("Enter the month for which you want to display the average temperature");
       
        s.nextLine();
        String searchMonth=s.nextLine();
       
        for(int i=0; i<MONTHS.length; i++)
        {
          if(MONTHS[i].equalsIgnoreCase(searchMonth))
          {
              System.out.println("Average temperature for "+searchMonth+" in 2025 in "+tempYear2025[i]);
              System.out.println("Average temperature for "+searchMonth+" in 2026 in "+tempYear2026[i]);    
          }
         
       
        }
       /*
        This part of the code is going to sort the temperature for 2025 is ascending order.
        To do this, bubble sort is used.
        */    
       
       for(int i=0; i<MONTHS.length; i++)
       {
         for(int j=0; j<MONTHS.length-i-1; j++)
         {
           if(tempYear2025[j]>tempYear2025[j+1])
           {
              //swapping the two values using temporary variable, temp
              int temp = tempYear2025[j];
              tempYear2025[j] = tempYear2025[j+1];
              tempYear2025[j+1] = temp;
           }
         }
       }
       //display the temperatures is ascending order
        System.out.println("Temperature for 2025 in ascending order:");
        for(int i=0; i<MONTHS.length;i++)
        {
            System.out.println(tempYear2025[i]);
        }
    }
}