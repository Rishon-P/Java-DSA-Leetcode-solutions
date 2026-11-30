class Cashier {

	int count = 1;
	int n;
	int discount;
	int[] products;
	int[] prices;
	int[] mapped = new int[201];

    
	public Cashier(int n, int discount, int[] products, int[] prices) {
        	this.n = n;
		this.discount = discount;
		int siz1 = products.length;
		this.products = new int[siz1];
		for (int i=0;i<siz1;i++){
			this.mapped[products[i]] = prices[i];
		}
	}
    
    	public double getBill(int[] product, int[] amount) {
        	double total = 0;
		int siz = product.length;
		for (int i=0;i<siz;i++){
			total = total + this.mapped[product[i]]*amount[i];
		}
		if (count%this.n==0){
			total = total*((100-this.discount)/100.0);
		}
		count++;
		return total;
    	}
}