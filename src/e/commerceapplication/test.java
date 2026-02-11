
package e.commerceapplication;


public class test {

   
    public static void main(String[] args) {
  
    product mouse = new product("tuf","black","electronic",10,200,"cable");
    CreditCard ziraat = new CreditCard("4321","sencer","1234","10.12.2029");
    User sencer = new User("DeDe","sencer","dede","10.10.2002","1234","d@gmail.com","a","b");  
    order order1 = new order(sencer,mouse,ziraat);
    order order2 = new order(sencer,mouse,ziraat);
    order1.placeOrder(sencer, mouse, 8);
    order2.placeOrder(sencer,mouse,4);
    sencer.addFavoriteProduct(mouse);
   
    }
    
}
