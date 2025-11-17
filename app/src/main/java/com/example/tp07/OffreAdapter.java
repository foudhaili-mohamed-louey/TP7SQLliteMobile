package com.example.tp07;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class OffreAdapter extends RecyclerView.Adapter<OffreAdapter.OffreViewHolder> {

    private Context context;
    private List<Offre> offreList;

    public OffreAdapter(Context context, List<Offre> offreList) {
        this.context = context;
        this.offreList = offreList;
    }

    @NonNull
    @Override
    public OffreViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.row, parent, false);
        return new OffreViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OffreViewHolder holder, int position) {
        Offre offre = offreList.get(position);
        holder.idOffre.setText("ID: " + offre.getId());
        holder.posteOffre.setText(offre.getPoste());
        holder.descriptionOffre.setText(offre.getDescription());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, UpdateActivity.class);
            intent.putExtra("ID", offre.getId());
            intent.putExtra("POSTE", offre.getPoste());
            intent.putExtra("DESCRIPTION", offre.getDescription());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return offreList.size();
    }

    public void updateData(List<Offre> newOffreList) {
        this.offreList = newOffreList;
        notifyDataSetChanged();
    }

    public static class OffreViewHolder extends RecyclerView.ViewHolder {
        TextView idOffre, posteOffre, descriptionOffre;

        public OffreViewHolder(@NonNull View itemView) {
            super(itemView);
            idOffre = itemView.findViewById(R.id.IdOffre);
            posteOffre = itemView.findViewById(R.id.PosteOffre);
            descriptionOffre = itemView.findViewById(R.id.DescriptionOffre);
        }
    }
}
