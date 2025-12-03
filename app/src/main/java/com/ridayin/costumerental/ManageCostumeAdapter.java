package com.ridayin.costumerental;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ManageCostumeAdapter extends RecyclerView.Adapter<ManageCostumeAdapter.ViewHolder> {

    private ArrayList<Costume> costumes;

    public ManageCostumeAdapter(ArrayList<Costume> costumes) {
        this.costumes = costumes;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_manage_costume, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Costume costume = costumes.get(position);
        holder.tvCostumeName.setText(costume.getName());
        holder.tvPrice.setText(String.format("%.2f MAD/day", costume.getPrice()));

        if (costume.isAvailable()) {
            holder.tvAvailability.setText("Available");
            holder.tvAvailability.setBackgroundResource(R.color.light_green);
        } else {
            holder.tvAvailability.setText("Not Available");
            holder.tvAvailability.setBackgroundResource(R.color.error_red);
        }

        holder.btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), EditCostumeActivity.class);
            intent.putExtra("name", costume.getName());
            intent.putExtra("price", costume.getPrice());
            v.getContext().startActivity(intent);
        });

        holder.btnDelete.setOnClickListener(v -> {
            costumes.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, costumes.size());
            Toast.makeText(v.getContext(), "Costume deleted", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return costumes.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCostumeName, tvPrice, tvAvailability, btnEdit, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCostumeName = itemView.findViewById(R.id.tvCostumeName);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            tvAvailability = itemView.findViewById(R.id.tvAvailability);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}