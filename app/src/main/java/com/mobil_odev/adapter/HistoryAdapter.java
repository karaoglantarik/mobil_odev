package com.mobil_odev.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mobil_odev.R;
import com.mobil_odev.model.History;

import java.util.ArrayList;

public class HistoryAdapter
        extends RecyclerView.Adapter<HistoryAdapter.ViewHolder>{

    private ArrayList<History> list;

    public HistoryAdapter(ArrayList<History> list){
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view =
                LayoutInflater.from(
                                parent.getContext())
                        .inflate(
                                R.layout.item_history,
                                parent,
                                false
                        );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        History history =
                list.get(position);

        holder.tvCity.setText(
                history.getCity());

        holder.tvTemp.setText(
                history.getTemperature()
                        + " °C");
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder
            extends RecyclerView.ViewHolder{

        TextView tvCity,tvTemp;

        public ViewHolder(
                @NonNull View itemView) {

            super(itemView);

            tvCity =
                    itemView.findViewById(
                            R.id.tvCity);

            tvTemp =
                    itemView.findViewById(
                            R.id.tvTemp);
        }
    }
}