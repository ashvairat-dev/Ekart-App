
package com.ekartfinal;

public class Product {
    public String name, price;
    public Product(String n,String p){ name=n; price=p; }

    public String getImageUrl(){
        return "https://source.unsplash.com/300x300/?" + name;
    }
}
