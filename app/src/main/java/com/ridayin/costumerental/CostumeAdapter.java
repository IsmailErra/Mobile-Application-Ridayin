package com.ridayin.costumerental;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CostumeAdapter extends RecyclerView.Adapter<CostumeAdapter.CostumeViewHolder> {

    private List<Costume> costumes;

    public CostumeAdapter(List<Costume> costumes) {
        this.costumes = costumes;
    }

    @NonNull
    @Override
    public CostumeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_costume, parent, false);
        return new CostumeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CostumeViewHolder holder, int position) {
        Costume costume = costumes.get(position);
        holder.bind(costume);
    }

    @Override
    public int getItemCount() {
        return costumes.size();
    }

    class CostumeViewHolder extends RecyclerView.ViewHolder {
        private TextView tvCostumeName, tvPrice, tvAvailability;

        public CostumeViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCostumeName = itemView.findViewById(R.id.tvCostumeName);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            tvAvailability = itemView.findViewById(R.id.tvAvailability);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION) {
                    Costume costume = costumes.get(position);
                    Intent intent = new Intent(itemView.getContext(), CostumeDetailActivity.class);
                    intent.putExtra("name", costume.getName());
                    intent.putExtra("description", costume.getDescription());
                    intent.putExtra("price", costume.getPrice());
                    intent.putExtra("isAvailable", costume.isAvailable());
                    itemView.getContext().startActivity(intent);
                }
            });
        }

        public void bind(Costume costume) {
            tvCostumeName.setText(costume.getName());
            tvPrice.setText(String.format("%.2f MAD/day", costume.getPrice()));

            if (costume.isAvailable()) {
                tvAvailability.setText("Available");
                tvAvailability.setBackgroundResource(R.color.light_green);
            } else {
                tvAvailability.setText("Not Available");
                tvAvailability.setBackgroundResource(R.color.error_red);
            }
        }
    }
}