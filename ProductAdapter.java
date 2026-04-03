
package com.ekartfinal;

import android.view.*;
import android.widget.*;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.*;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.VH>{
    List<Product> list;
    public ProductAdapter(List<Product> l){ list=l; }

    public VH onCreateViewHolder(ViewGroup p,int v){
        return new VH(LayoutInflater.from(p.getContext()).inflate(R.layout.item_product,p,false));
    }

    public void onBindViewHolder(VH h,int i){
        Product p=list.get(i);
        h.name.setText(p.name);
        h.price.setText(p.price);
        Glide.with(h.itemView.getContext()).load(p.getImageUrl()).into(h.img);

        h.btn.setOnClickListener(v->{
            CartManager.cart.add(p);
            Toast.makeText(h.itemView.getContext(),"Added to cart",Toast.LENGTH_SHORT).show();
        });
    }

    public int getItemCount(){ return list.size(); }

    class VH extends RecyclerView.ViewHolder{
        TextView name,price; ImageView img; Button btn;
        VH(View v){
            super(v);
            name=v.findViewById(R.id.name);
            price=v.findViewById(R.id.price);
            img=v.findViewById(R.id.img);
            btn=v.findViewById(R.id.addBtn);
        }
    }
}
