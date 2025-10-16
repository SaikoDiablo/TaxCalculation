public class TaxCalculation {
    public static void main(String[] args) {
        //Net price of one product
        double netPrice = 9.99;
        System.out.println("Net price of one product: " + netPrice);

        //Calculate gross price with 23% VAT
        double vatRate = 0.23;
        double grossPrice = netPrice * (1 + vatRate);
        System.out.println("Gross price of one product (double): " + grossPrice);

        //Multiply by 10,000 products
        double totalGross = grossPrice * 10000;
        System.out.println("Total gross value for 10,000 products (double): " + totalGross);

        //Calculate total net from total gross
        double totalNet = totalGross / (1 + vatRate);
        System.out.println("Total net value calculated from total gross (double): " + totalNet);

        System.out.println("\nNotice: Small rounding errors can occur due to using double.");
    }
}


