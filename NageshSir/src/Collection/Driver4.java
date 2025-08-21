/* 
 * Write a java program product class under product id,product name,
 * product brand,product price ,
 * 1)implemented to toString method for atleast 3 different product 
 * 
 * 2)Implemented hashCode Method to generate product id,
 * 3) check weather the first product name and last product name along 
 * with brand and price same or not (equals method use)
 * 
 * 4) if same then print "First and last product same "
 * 	else
 * 		"First and last product is different"
 * 5)to create Driver class to run  product class 
 * 
 */


package Collection;
import java.util.Objects;

class Product 
{
    int productId;
    String productName;
    String productBrand;
    double productPrice;

    public Product(int productId, String productName, String productBrand, double productPrice) 
    {
        this.productId = productId;
        this.productName = productName;
        this.productBrand = productBrand;
        this.productPrice = productPrice;
    }

    // toString method
    @Override
    public String toString() 
    {
        return "Product ID: " + productId + ", Name: " + productName + ", Brand: " + productBrand + ", Price: " + productPrice;
    }

    // hashCode method
    @Override
    public int hashCode() 
    {
        return productId;
        		//Objects.hash(productId, productName, productBrand, productPrice);
    }

    // equals method
    @Override
    public boolean equals(Object obj) 
    {
//        if (this == obj) return true;
//        if (obj == null || getClass() != obj.getClass()) return false;
        
        Product P = (Product) obj; // down casting 
        return  ( this.productName ==P.productName && this.productBrand == P.productBrand 
        		&& this.productPrice == P.productPrice);
        
//        return Double.compare(product.productPrice, productPrice) == 0 &&
//                productName.equals(product.productName) &&
//                productBrand.equals(product.productBrand);
    }
}

public class Driver4 
{
    public static void main(String[] args) 
    {
        Product product1 = new Product(1, "Necklace", "BrandA", 1500.0);
        Product product2 = new Product(2, "Earrings", "BrandB", 500.0);
        Product product3 = new Product(3, "Necklace", "BrandA", 1500.0);

        System.out.println("Product 1: " + product1);
        System.out.println("Product 2: " + product2);
        System.out.println("Product 3: " + product3);
        System.out.println();
//        
//        System.out.println("HashCode1 : " +product1.toString());
//        System.out.println("HashCode2 :  " +product2.toString());
//        System.out.println("HashCode3 :  " +product3.toString());
//        System.out.println();
         
        System.out.println("HashCode1 :  " +product1.hashCode());
        System.out.println("HashCode2 :  " +product2.hashCode());
        System.out.println("HashCode3 :  " +product3.hashCode());
        

        // Checking if the first and last product are the same
        if (product1.equals(product3)) 
        {
            System.out.println("First and last product same");
        } 
        else 
        {
            System.out.println("First and last product is different");
        }
    }
}


