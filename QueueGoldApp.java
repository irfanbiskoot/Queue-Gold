import java.util.Scanner;
import java.io.*;
import java.util.StringTokenizer;
public class QueueGoldApp
{
    public static void main(String args[]) throws IOException
    {
        Scanner scan = new Scanner(System.in);
        scan.useDelimiter("\n");

        File file = new File("Gold.txt");
        Scanner scanFile = new Scanner(file);

        Queue goldQueue = new Queue(); 
        Queue reserveQ = new Queue(); 

        Gold G = new Gold();

        // Read data from file input 
        while (scanFile.hasNext())
        {
            String indata = scanFile.nextLine();
            StringTokenizer st = new StringTokenizer(indata,";");
            
            String gSeriesNo = st.nextToken();
            String gGoldBrand = st.nextToken(); 
            int gPurity = Integer.parseInt(st.nextToken());
            String gGoldType = st.nextToken();
            double gGoldPrice = Double.parseDouble(st.nextToken());

            // Store in object
            G = new Gold(gSeriesNo, gGoldBrand, gPurity, gGoldType, gGoldPrice);
            goldQueue.enqueue(G); 
        }
        
        //Output for Question 2, a), ii)
        System.out.println("\n\n**************************** Gold Series Number JW1101 Information ****************************");
        goldSeriesInfo(goldQueue);
        
        //Output for Question 2, a), iii)
        System.out.println("\n\n************************************* Gold Type Frequency *************************************");
        countGoldType(goldQueue);
        System.out.println("===============================================================================================");
        
        updateGoldPrice(goldQueue);
        separateGold(goldQueue, reserveQ);  
        
        //GoldQueue after update
        System.out.println("\n****************************************  Gold Queue   ****************************************");
        System.out.println("===============================================================================================");
        System.out.println(String.format("|%-11s|%-15s|%-25s|%-25s|%-13s|","SERIES NO.","GOLD BRAND","GOLD PURITY (%)","GOLD TYPE","PRICE (RM)"));
        System.out.println("===============================================================================================");
        
        Gold g = (Gold) goldQueue.getFirst();
        while (g != null)
        {
            System.out.println(g);
            g = (Gold) goldQueue.getNext();
        }        
        System.out.println("===============================================================================================");
        
        //Reserved Qeueue output
        System.out.println("\n\n**************************************  Reserved Queue  ***************************************");
        System.out.println("===============================================================================================");
        System.out.println(String.format("|%-11s|%-15s|%-25s|%-25s|%-13s|","SERIES NO.","GOLD BRAND","GOLD PURITY (%)","GOLD TYPE","PRICE (RM)"));
        System.out.println("===============================================================================================");
        g = (Gold) reserveQ.getFirst();
        while (g != null)
        {
            System.out.println(g);
            g = (Gold) reserveQ.getNext();
        }
        System.out.println("===============================================================================================");
    }
    //Question 2a(i)
    //Set the new price (increased by 10%) for each gold with purity 22. Data inside goldQueue remain in original order
    public static void updateGoldPrice(Queue goldQueue) 
    {
        Queue tempQ = new Queue(); //Create a temporary Queue 
        
        while (!goldQueue.isEmpty())
        {
            Gold G = (Gold) goldQueue.dequeue();
            if (G.getPurity() == 22)
            {
                double oldPrice = G.getGoldPrice(); //get the old price and store it inside oldPrice variable 
                double newPrice = oldPrice * 1.10;
                
                G.setGoldPrice(newPrice); //update the new price
            }
            tempQ.enqueue(G);
        }
        
        // Restore original order into goldQueue
        while (!tempQ.isEmpty()) 
        {
            goldQueue.enqueue(tempQ.dequeue());
        }
    }
    //Qeustion 2a(ii)
    //Find & Display information gold series number JW1101. Otherwise, display an appropiate message
    public static void goldSeriesInfo(Queue goldQueue)
    {
        Queue tempQ = new Queue(); //Create a temperory Queue
        
        //if seriesJW1101 = true, then seriesInfo = "Data"/G
        boolean seriesJW1101 = false; 
        Gold seriesInfo = null;
        while(!goldQueue.isEmpty())
        {
            Gold G = (Gold) goldQueue.dequeue();
            if(G.getSeriesNo().equalsIgnoreCase("JW1101"))
            {
                seriesJW1101 = true;
                seriesInfo = G; //Store data to display
            }
            tempQ.enqueue(G);
        }
        
        //Display information for gold series number JW1101
        if (seriesJW1101 && seriesInfo != null) 
        {
            System.out.println("===============================================================================================");
            System.out.println(String.format("|%-11s|%-15s|%-25s|%-25s|%-13s|","SERIES NO.","GOLD BRAND","GOLD PURITY (%)","GOLD TYPE","PRICE (RM)"));
            System.out.println("===============================================================================================");
            System.out.println(seriesInfo);
            System.out.println("===============================================================================================");
        } 
        else 
        {
            System.out.println("Error Gold item with Series No. JW1101 could not be found.");
        }
        
        //To restore the original order inside gold queue
        while (!tempQ.isEmpty()) 
        {
            goldQueue.enqueue(tempQ.dequeue());
        }
    }
    //Question 2a(iii)
    //Count frequency of gold type and compare the highest and lowest
    public static void countGoldType(Queue goldQueue)
    {
        Queue tempQ = new Queue();
        int jewelleryType = 0;
        int goldBarType = 0;
        int dinarType = 0;
        
        while(!goldQueue.isEmpty())
        {
            Gold G = (Gold) goldQueue.dequeue();
            if(G.getGoldType().equalsIgnoreCase("jewellery"))
            {
                jewelleryType++;
            }
            else if(G.getGoldType().equalsIgnoreCase("gold bar"))
            {
                goldBarType++;
            }
            else if(G.getGoldType().equalsIgnoreCase("dinar"))
            {
                dinarType++;
            }
            tempQ.enqueue(G);
        }
        
        while (!tempQ.isEmpty())
        {
            goldQueue.enqueue(tempQ.dequeue());
        }
        
        //Display each frequency of gold type
        System.out.println("===============================================================================================");
        System.out.println("Jewellery Frequency : " + jewelleryType);
        System.out.println("Gold Bar Frequency  : " + goldBarType);
        System.out.println("Dinar Frequency     : " + dinarType);
        System.out.println("===============================================================================================");
        
        //calculate which type of gold is the highest frequency
        int maxCount = jewelleryType;
        String highestType = "Jewellery";
        if(goldBarType > maxCount)
        {
            maxCount = goldBarType;
            highestType = "Gold Bar";
        }
        if(dinarType > maxCount)
        {
            maxCount = dinarType;
            highestType = "Dinar";
        }
        
        //calculate which gold type is the lowest requency
        int minCount = jewelleryType;
        String lowestType = "Jewellery";
        if(goldBarType < minCount)
        {
            minCount = goldBarType;
            lowestType = "Gold Bar";
        }
        if(dinarType < minCount)
        {
            minCount = dinarType;
            lowestType = "Dinar";
        }
    
        System.out.println("Highest Frequency Type : " + highestType + " (" + maxCount + ")");
        System.out.println("Lowest Frequency Type  : " + lowestType + " (" + minCount + ")");
    }
    
    //Question 2a(iV)
    //Remove all gold that the user entered from goldQueue into reserveQ. All other gold type remained
    public static void separateGold(Queue goldQueue, Queue reserveQ) 
    {
        // Ask the user which type of gold they want to move to reserveQ
        Scanner sc = new Scanner(System.in);
        System.out.print("\n\nEnter the gold type to move to reserve queue (jewellery, gold bar, dinar) : ");
        String targetType = sc.nextLine();
    
        // Create a temporary queue 
        Queue tempQueue = new Queue();
    
        // Go through every item in goldQueue
        while (!goldQueue.isEmpty()) 
        {
            Gold G = (Gold) goldQueue.dequeue();
            if (G.getGoldType().equalsIgnoreCase(targetType))
            {
                //move it to the reserve queue
                reserveQ.enqueue(G);
            } 
            else
            {
                //keep it in the temp queue 
                tempQueue.enqueue(G);
            }
        }
        
        //  restore the nonmatching gold back into it
        while (!tempQueue.isEmpty())
        {
            goldQueue.enqueue(tempQueue.dequeue());
        }
    }
}
