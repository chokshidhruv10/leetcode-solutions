class Cashier {
    HashMap<Integer,Integer> map=new HashMap<>();
    int count;
    int person=0;
    int discount=0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        int i=0;
        count=n;
        this.discount=discount;
        for(int j=0;j<prices.length;j++){
            map.put(products[i],prices[j]);
            i++;
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double price=0;
        int j=0;
        for(int i=0;i<product.length;i++){
            price+=amount[j]*map.get(product[i]);
            j++;
        }
        person++;
        if(count==person){
            price=price*(100-discount)/100.0;
            person=0;
        }
        return price;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */