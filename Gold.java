import java.text.DecimalFormat; 

public class Gold
{
    private String seriesNo; //JW1101, GB3400, DN2001, etc
    private String goldBrand; //Makmur, Public Gold, KAB, etc                                                
    private int purity; //24, 22, 18, 14, 9
    private String goldType; //jewellery, gold bar, dinar etc
    private double goldPrice;

    DecimalFormat df = new DecimalFormat("0.00");
    //default constructor
    public Gold()
    {

    }
    //normal constructor
    public Gold(String sn, String gb, int pr, String gt, double gp)
    {
        seriesNo = sn;
        goldBrand = gb;
        purity = pr;
        goldType = gt;
        goldPrice = gp;
    }
    //setter/mutator method
    public void setSeriesNo(String sn)
    {
        seriesNo = sn;
    }
    public void setGoldBrand(String gb)
    {
        goldBrand = gb;
    }
    public void setPurity(int pr)
    {
        purity = pr;
    }
    public void setGoldType(String gt)
    {
        goldType = gt;
    }
    public void setGoldPrice(double gp)
    {
        goldPrice = gp;
    }
    //getter/accessor method
    public String getSeriesNo()
    {
        return seriesNo;
    }
    public String getGoldBrand()
    {
        return goldBrand;
    }
    public int getPurity()
    {
        return purity;
    }
    public String getGoldType()
    {
        return goldType;
    }
    public double getGoldPrice()
    {
        return goldPrice;
    }
    
    public void printReport()
    {
    System.out.println(String.format("|%-11s|%-15s|%-25s|%-25s|%-13s|",seriesNo,goldBrand,purity,goldType,goldPrice));
    }
    public String toString()
    {
       return(String.format("|%-11s|%-15s|%-25s|%-25s|%-13s|",seriesNo,goldBrand,purity,goldType,df.format(goldPrice)));
    }
    
}
