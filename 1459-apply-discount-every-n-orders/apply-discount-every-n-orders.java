class Cashier {
    int c=0;
    HashMap<Integer,Integer> map=new HashMap<>();
    int n;
    int discount;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        this.map=new HashMap<>();
        for(int i=0;i<products.length;i++){
            map.put(products[i],prices[i]);
        }
    }  
    public double getBill(int[] product, int[] amount) {
        c++;
        double ans=0.0;
        for(int i=0;i<product.length;i++){
            ans+=((double)map.get(product[i])*amount[i]);
        }
        if(c%n==0){
            return ans*((100.0-(double)discount)/100.0);
        }
        else return ans;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */