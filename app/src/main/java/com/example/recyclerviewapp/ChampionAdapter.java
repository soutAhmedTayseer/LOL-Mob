package com.example.recyclerviewapp;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.ArrayList;
import java.util.List;

public class ChampionAdapter extends RecyclerView.Adapter<ChampionAdapter.ViewHolder> {

    private List<Champion> champions;
    private List<Champion> championsFull;
    private Context context;

    public ChampionAdapter(List<Champion> champions, Context context) {
        this.champions = champions;
        this.championsFull = new ArrayList<>(champions);
        this.context = context;
    }

    public void filterList(String text) {
        champions.clear();
        if (text.isEmpty()) {
            champions.addAll(championsFull);
        } else {
            text = text.toLowerCase();
            for (Champion item : championsFull) {
                if (item.name.toLowerCase().contains(text)) {
                    champions.add(item);
                }
            }
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_champion, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Champion champ = champions.get(position);

        holder.tvName.setText(champ.name);
        holder.tvTitle.setText(champ.title);

        holder.tvName.setTextColor(context.getResources().getColor(R.color.lol_gold));
        holder.tvTitle.setTextColor(context.getResources().getColor(R.color.lol_text_light));
        holder.itemView.setBackgroundColor(context.getResources().getColor(R.color.lol_card_bg));

        String imageUrl = "https://ddragon.leagueoflegends.com/cdn/16.1.1/img/champion/" + champ.image.full;
        Glide.with(context).load(imageUrl).into(holder.imgIcon);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("name", champ.name);
            intent.putExtra("blurb", champ.blurb);
            intent.putExtra("id", champ.id);
            if (champ.tags != null) {
                intent.putExtra("tags", TextUtils.join(", ", champ.tags));
            } else {
                intent.putExtra("tags", "No tags");
            }
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return champions.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvTitle;
        ImageView imgIcon;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvChampionName);
            tvTitle = itemView.findViewById(R.id.tvChampionTitle);
            imgIcon = itemView.findViewById(R.id.imgChampionIcon);
        }
    }
}