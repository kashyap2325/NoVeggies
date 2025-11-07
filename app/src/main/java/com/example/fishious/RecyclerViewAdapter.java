package com.example.fishious;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class RecyclerViewAdapter extends RecyclerView.Adapter <RecyclerViewAdapter.myViewHolder>
{
    int aar [];
    String []icode;
    String []iname;
    String []iunit;
    String []icategory;
    String []irate;
    String []idescription;
    Context context;
    public RecyclerViewAdapter(Context context , String[] icode, int[] aar, String[] iname, String[] irate, String[] iunit, String[] icategory, String[] idescription)
    {
        this.aar = aar;
        this.icode = icode;
        this.iname = iname;
        this.irate = irate;
        this.iunit = iunit;
        this.icategory = icategory;
        this.idescription = idescription;
        this.context =  context;

    }

    public RecyclerViewAdapter(Cart context, int[] img, String[] icode, String[] iname, String[] iunit, String[] irate, String[] icategory, String[] totQuty, String[] amt) {
    }


    @NonNull
    @Override
    public myViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.single_view,parent,false);

        myViewHolder myViewHolder = new myViewHolder(view);
        return (myViewHolder);

    }

    @Override
    public void onBindViewHolder(@NonNull myViewHolder holder, int position)
    {
        holder.imageView.setImageResource(aar[position]);
        holder.textView1.setText(iname[position] );
        holder.textView2.setText("₹"+irate[position] + "    "+iunit[position] );


    }

    @Override
    public int getItemCount() {
        return aar.length;
    }

    public class myViewHolder extends RecyclerView.ViewHolder
    {
      ImageView imageView;
      TextView textView1,textView2,textView3;

        public myViewHolder(@NonNull View itemView)
        {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageView);
            textView1 = itemView.findViewById(R.id.textView1);
            textView2 = itemView.findViewById(R.id.textView2);


            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    Intent i = new Intent(context, Dispimg2.class);
                    i.putExtra("img",aar[getAdapterPosition()]);
                    i.putExtra("code",icode[getAdapterPosition()]);
                    i.putExtra("name",iname[getAdapterPosition()]);
                    i.putExtra("rate",irate[getAdapterPosition()]);
                    i.putExtra("unit",iunit[getAdapterPosition()]);
                    i.putExtra("category",icategory[getAdapterPosition()]);
                    i.putExtra("description",idescription[getAdapterPosition()]);
                    context.startActivity(i);
//                    ((Activity) context).finish();
                }
            });

        }
    }

}
