class Cashier {
    HashMap<Integer,Integer> map = new HashMap<>();
    int n;
    int discount;
    int customercount = 0;

    public Cashier(int n, int discount, int[] products, int[] prices)
    {
        this.n = n;
        this.discount = discount;
        for(int i = 0;i < products.length;i++)
        {
            map.put(products[i],prices[i]);
        }    
    }
    
    public double getBill(int[] product, int[] amount)
    {
        customercount++;
        double finalbill;
        double bill = 0;
        for(int i = 0;i < product.length;i++)
        {
            bill = bill + amount[i] * map.get(product[i]);
        }
        if(customercount % n == 0)
        {
            return finalbill = bill * (100 - discount) / 100;
        }
        return finalbill = bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */