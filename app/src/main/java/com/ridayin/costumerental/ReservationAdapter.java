package com.ridayin.costumerental;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ReservationAdapter extends RecyclerView.Adapter<ReservationAdapter.ViewHolder> {

    private ArrayList<Reservation> reservations;

    public ReservationAdapter(ArrayList<Reservation> reservations) {
        this.reservations = reservations;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_reservation, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Reservation reservation = reservations.get(position);
        holder.tvCostumeName.setText(reservation.getCostumeName());
        holder.tvClientName.setText("Client: " + reservation.getClientName());
        holder.tvStartDate.setText(reservation.getStartDate());
        holder.tvEndDate.setText(reservation.getEndDate());
        holder.tvStatus.setText(reservation.getStatus());

        switch (reservation.getStatus()) {
            case "Active":
                holder.tvStatus.setBackgroundColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.light_green));
                break;
            case "Upcoming":
                holder.tvStatus.setBackgroundColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.accent_gold));
                break;
            case "Completed":
                holder.tvStatus.setBackgroundColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.text_light));
                break;
        }
    }

    @Override
    public int getItemCount() {
        return reservations.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCostumeName, tvClientName, tvStartDate, tvEndDate, tvStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCostumeName = itemView.findViewById(R.id.tvCostumeName);
            tvClientName = itemView.findViewById(R.id.tvClientName);
            tvStartDate = itemView.findViewById(R.id.tvStartDate);
            tvEndDate = itemView.findViewById(R.id.tvEndDate);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }
}