import java.util.*;

class Cashier {

    private int n, discount, count;
    private Map<Integer, Integer> pM;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;

        pM = new HashMap<>();

        for(int i = 0; i < products.length; i++)
            pM.put(products[i], prices[i]);

        
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill = 0;

        for(int i = 0; i < product.length; i++)
            bill += (pM.get(product[i]) * amount[i]);  

        count++;

        if(count % n == 0){
            bill = bill * (100 - discount) / 100.0;
        }      

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */