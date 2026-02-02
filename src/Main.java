

public class Main
{
    public static void main(String[] args)
    {
        /*
        Given the price of a purchase the program computes and outputs a 5% sales tax.
        Be sure to use output statements that clearly display the price and the computed sales tax.
         (No conditions here, the sales tax is always the same rate.)
         Paste screenshots or output copy for Task 1 here.
         (Be sure to include a readable shot of your programs output for each of these tasks):


         */

        double Price = 100.00;
        System.out.println("price of the object" + " " + Price);

        double NewPrice = Price * 0.05;
        System.out.println("object's 5% sales tax is" + " " + NewPrice);

        double FinalPrice = Price + NewPrice;
        System.out.println("Final Price of Object is " + " " + FinalPrice);


    }
}