package com.pt2.listazakupyrecycleapu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

// 1 right click + show context actions,
// 3 implementuj te gówna z rzarófki show implement actions :kciuk \/
public class ZakuoyAdaptrer extends RecyclerView.Adapter<ZakuoyAdaptrer.ProduktViewHolder>{

    private ArrayList<Produkt> listazakopow;
    private LayoutInflater inflacjabruh;
    // 4 generate constructor do tentegesow
    public ZakuoyAdaptrer(Context context, ArrayList<Produkt> listazakopow) {
        this.listazakopow = listazakopow;
        this.inflacjabruh = LayoutInflater.from(context
        );
    }

    @NonNull
    @Override
    public ProduktViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemview = inflacjabruh.inflate(R.layout.produktlayoutml, parent, false);
        return new ProduktViewHolder(itemview, this);
    }

    @Override
    public void onBindViewHolder(@NonNull ProduktViewHolder holder, int position) {
        holder.chceckboxProdukt.setText(listazakopow.get(position).toString());
        holder.chceckboxProdukt.setChecked(listazakopow.get(position).isCzykupione());


    }

    @Override
    public int getItemCount() {
        return listazakopow.size();
    }


    // 2 rzarówa kliknij w pierwsze \/ \/ \/ \/ \/ \/ \/
    public class ProduktViewHolder extends RecyclerView.ViewHolder{
        CheckBox chceckboxProdukt;
        ZakuoyAdaptrer zakadaptererer;

        public ProduktViewHolder(@NonNull View itemView, ZakuoyAdaptrer adaptrer) {
            super(itemView);
            zakadaptererer = adaptrer;
            chceckboxProdukt = itemView.findViewById(R.id.checkBox);
        }
    }
}
