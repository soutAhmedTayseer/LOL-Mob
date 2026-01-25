package com.example.recyclerviewapp;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.ArrayList;
import java.util.List;

public class ChampionAdapter extends RecyclerView.Adapter<ChampionAdapter.ViewHolder> {

    private final List<Champion> champions;
    private final List<Champion> championsFull;
    private final Context context;
    private final FragmentManager fragmentManager; // Added for fragment navigation

    // Updated constructor to include FragmentManager
    public ChampionAdapter(List<Champion> champions, Context context, FragmentManager fragmentManager) {
        this.champions = champions;
        this.championsFull = new ArrayList<>(champions);
        this.context = context;
        this.fragmentManager = fragmentManager;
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

        // Styling from original code
        holder.tvName.setTextColor(context.getResources().getColor(R.color.lol_gold));
        holder.tvTitle.setTextColor(context.getResources().getColor(R.color.lol_text_light));
        holder.itemView.setBackgroundColor(context.getResources().getColor(R.color.lol_card_bg));

        String imageUrl = "https://ddragon.leagueoflegends.com/cdn/16.1.1/img/champion/" + champ.image.full;
        Glide.with(context).load(imageUrl).into(holder.imgIcon);

        // Merged Fragment Transaction Logic
        holder.itemView.setOnClickListener(v -> {
            String tags = (champ.tags != null) ? TextUtils.join(", ", champ.tags) : "No tags";

            // Create the fragment instance using the arguments pattern
            Fragment detailFragment = ChampionDetailFragment.newInstance(
                    champ.name,
                    champ.blurb,
                    champ.id,
                    tags
            );

            // Perform the fragment swap
            fragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, detailFragment)
                    .addToBackStack(null)
                    .commit();
        });
    }

    @Override
    public int getItemCount() {
        return champions.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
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