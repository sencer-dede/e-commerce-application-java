
package e.commerceapplication;


public class order {
private User user;
private product product;    
private CreditCard creditcard; 
 
  public order(User user,product product,CreditCard creditcard){
  this.user=user;
  this.product=product;
  this.creditcard=creditcard;
  }
   
  public void placeOrder(User user,product product,int quantity){
     if(quantity<=product.getStock()){
       user.addProduct(product);
       product.decreaseStock(quantity);   
    }
     else{
       System.out.println("there is'nt enough stock ");
    }
 }
   public User getuser() {
        return user;
    } 
   public product getproduct() {
        return product;
    }
   public CreditCard getcreditcard() {
        return creditcard;
    }
   public void setuser(User user) {
        this.user = user;
    }
   public void setproduct(product product) {
        this.product = product;
    }
   public void setcreditcard(CreditCard creditcard) {
        this.creditcard = creditcard;
    }
}
