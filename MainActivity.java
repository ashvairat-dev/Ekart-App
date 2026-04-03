
package com.ekartfinal;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;
import java.util.*;

public class MainActivity extends AppCompatActivity {
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        RecyclerView rv=findViewById(R.id.rv);
        rv.setLayoutManager(new GridLayoutManager(this,2));

        List<Product> list=new ArrayList<>();
        String[] names={"TV","Laptop","Shoes","Watch","Fridge","Camera","Speaker","Phone"};

        for(String n:names){
            list.add(new Product(n,"₹"+(1000 + new Random().nextInt(50000))));
        }

        rv.setAdapter(new ProductAdapter(list));

        findViewById(R.id.cartBtn).setOnClickListener(v->{
            startActivity(new Intent(this, CartActivity.class));
        });
    }
}
