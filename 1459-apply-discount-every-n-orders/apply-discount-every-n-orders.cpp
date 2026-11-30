class Cashier {
public:
    int c = 1;
    int n, discount;
    unordered_map<int, double> mapPrices;
    Cashier(int n, int discount, vector<int>& products, vector<int>& prices) {
        this->n = n;
        this->discount = discount;
        for(int i = 0; i < products.size(); i++) {
            mapPrices[products[i]] = prices[i];
        }
    }

    double getDisCount(double amount) {
        double ans = amount;
        if(c == n) {
            c = 1;
            ans = amount * ((100 - discount) / 100.0);
            return ans;
        }
        c++;
        return ans;
    }
    
    double getBill(vector<int> product, vector<int> amount) {
        double sum = 0;
        for(int i = 0; i < product.size(); i++) {
            sum += amount[i] * mapPrices[product[i]];
        }
        double ans = getDisCount(sum);   
        return ans; 
    }
};

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier* obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj->getBill(product,amount);
 */