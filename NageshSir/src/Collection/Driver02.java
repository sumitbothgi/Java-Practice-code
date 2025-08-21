
package Collection;

class Mobile extends Object {
    String brand;
    double price;

    Mobile(String brand, double price) {
        super();
        this.brand = brand;
        this.price = price;
    }

    @Override
    public boolean equals(Object obj) {
        Mobile m = (Mobile) obj;// down casting
        return  this.brand == m.brand &&
        		this.price == m.price;
    }
}

public class Driver02 {
    public static void main(String[] args) {
        Mobile ref1 = new Mobile("iphone", 18000);
        Mobile ref2 = new Mobile("iphone", 18000);
        
        System.out.println(ref1);
        System.out.println(ref2);

        System.out.println(ref1 == ref2); // compares references of an object
        System.out.println(ref1.equals(ref2)); // compares content
    }
}

