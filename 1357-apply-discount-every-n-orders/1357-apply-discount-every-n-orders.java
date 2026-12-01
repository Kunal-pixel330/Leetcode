class Cashier {
    private int n,count=0,discount;
    private Map<Integer,Integer> price=new HashMap<>();
    public Cashier(int n,int discount,int[] products,int[] prices){
        this.n=n;
        this.discount=discount;
        for(int i=0;i<products.length;i++)
        price.put(products[i],prices[i]);
    }
    public double getBill(int[] product,int[] amount){
        double bill=0;
        for(int i=0;i<product.length;i++)
        bill+=price.get(product[i])*(double)amount[i];
        return ++count%n==0?bill*(100-discount)/100.0:bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */