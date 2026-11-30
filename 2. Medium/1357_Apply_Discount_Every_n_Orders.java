class Cashier {
    HashMap<Integer, Integer> map = new HashMap<>();
    int N, d;
    int count = 0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.N = n;
        this.d = discount;
        for(int i = 0; i<prices.length; i++)
        {
            map.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double cost = 0;
        for(int i = 0; i<product.length; i++)
        {
            //product[i] = the product he brought and amount[i]=how much quantity of the product he brought
            cost += map.get(product[i]) * amount[i];
        }
        if(count % N == 0)
        return cost * (100-d)/100.0;
        else 
        return cost;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
