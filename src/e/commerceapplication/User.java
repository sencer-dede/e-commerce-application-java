
package e.commerceapplication;

import java.util.ArrayList;

  public class User {
    private String username;
    private String name;
    private String surname;
    private String dateOfBirth;
    private String password;
    private String email;
    private String homeAddress;
    private String workAddress;
    private ArrayList<product> orderedProducts;
    private ArrayList<product> favoriteProducts;
    private ArrayList<CreditCard> creditCards;

    public User(String username, String name, String surname, String dateOfBirth, String password, String email,
                String homeAddress, String workAddress) {
        this.username = username;
        this.name = name;
        this.surname = surname;
        this.dateOfBirth = dateOfBirth;
        this.password = password;
        this.email = email;
        this.homeAddress = homeAddress;
        this.workAddress = workAddress;
        this.orderedProducts = new ArrayList<>();
        this.favoriteProducts = new ArrayList<>();
        this.creditCards = new ArrayList<>();    
    }

   public void addProduct(product product) {
       orderedProducts.add(product);
        
       System.out.println(product.getName() + " has been ordered.");
    }

     public void addFavoriteProduct(product product) {
         favoriteProducts.add(product);
        System.out.println(product.getName() + "had been added to the favorites.");
     }

     public void addCreditCard(CreditCard card) {
         creditCards.add(card);
     }
    
    
    
    public String getName() {
        return name;
    }
    public String getusername() {
        return username;
    }
    public String getsurname() {
        return surname;
    }
    public String getpassword() {
        return password;
    }
    public String getemail() {
        return email ;
    }
    public String gethomeAddress() {
        return homeAddress;
    }
    
    public String getworkAddress() {
        return workAddress ;
    }
    public String getdateOfBirth() {
        return dateOfBirth;
    }
    public ArrayList<product>  getorderedProducts() {
        return orderedProducts;
    }
   public ArrayList<product>  getfavoriteProducts() {
        return favoriteProducts;
    }
   public ArrayList<CreditCard>  getcreditCards() {
        return creditCards;
   }
    
  
    public void setName(String Name) {
       this.name = Name;
   }
    public void setusername(String username) {
       this.username = username;
   }
    public void setsurname(String surname) {
        this.surname = surname;
   } 
    public void setpassword(String password) {
        this.password = password;
   } 
    public void setemail(String email) {
        this.email = email;
   } 
    public void sethomeAddress(String homeAddress) {
        this.homeAddress = homeAddress;
   }
    public void setworkAddress(String workAddress) {
        this.workAddress = workAddress;
   }
   public void setdateOfBirth(String workAddress) {
        this.dateOfBirth = dateOfBirth;
   }
    public void setOrderedProducts(ArrayList<product> orderedProducts) {
    this.orderedProducts = orderedProducts;
   }
   public void setFavoriteProducts(ArrayList<product> orderedProducts) {
    this.favoriteProducts = favoriteProducts;
   } 
   public void setCredditCards(ArrayList<CreditCard> orderedProducts) {
    this.creditCards = creditCards;
  }  
    
    
    
    
    
    
  }