
package com.ekartfinal;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class CartActivity extends AppCompatActivity {
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_cart);

        TextView tv=findViewById(R.id.cartText);
        tv.setText("Items in cart: "+CartManager.cart.size());
    }
}
