package com.example.fishious;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class Cartadapter extends RecyclerView.Adapter<Cartadapter.myViewHolder> {
    int[] aar;
    String [] icode;
    String []iname;
    String []iunit;
    String []icategory;
    String []irate;
    String []iqty;
    String[] amt;
    int count;
    Context context;


    public Cartadapter(Context context, int[] aar, String[] icode, String[] iname, String[] iunit, String[] icategory, String[] irate, String[] iqty, String[] amt, int count) {
        this.aar = aar;
        this.icode = icode;
        this.iname = iname;
        this.iunit = iunit;
        this.icategory = icategory;
        this.irate = irate;
        this.iqty = iqty;
        this.amt = amt;
        this.context = context;
        this.count = count;

    }


    @NonNull
    @Override
    public Cartadapter.myViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.cart_detail,parent,false);

       myViewHolder myViewHolder = new myViewHolder(view);
        return (myViewHolder);
    }

    @Override
    public void onBindViewHolder(@NonNull Cartadapter.myViewHolder holder, int position) {
        holder.imageView.setImageResource(aar[position]);
        holder.name.setText(iname[position] );
        holder.price.setText("Amount"+"     ₹"+irate[position]);
        holder.qty.setText("Qty"+"      "+iqty[position]);
       holder.total.setText("Total Amount"+"    ₹"+amt[position]);
    }

    @Override
    public int getItemCount() {
        return count;
    }


    public class myViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView name,price,qty,total,category;
        public myViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView=itemView.findViewById(R.id.cartimg);
            name=itemView.findViewById(R.id.txtname);
            price=itemView.findViewById(R.id.txtprice);
            qty=itemView.findViewById(R.id.txtqty);

            total=itemView.findViewById(R.id.txttotal);
        }
    }


}

