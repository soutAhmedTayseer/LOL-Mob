package com.example.recyclerviewapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.Glide;

public class ChampionDetailFragment extends Fragment {

    // Arguments keys
    private static final String ARG_NAME = "name";
    private static final String ARG_BLURB = "blurb";
    private static final String ARG_ID = "id";
    private static final String ARG_TAGS = "tags";

    // Static factory method to create a new instance with arguments
    public static ChampionDetailFragment newInstance(String name, String blurb, String id, String tags) {
        ChampionDetailFragment fragment = new ChampionDetailFragment();
        Bundle args = new Bundle();
        args.putString(ARG_NAME, name);
        args.putString(ARG_BLURB, blurb);
        args.putString(ARG_ID, id);
        args.putString(ARG_TAGS, tags);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_champion_detail, container, false);

        ImageView imgBig = view.findViewById(R.id.imgBigChampion);
        TextView tvName = view.findViewById(R.id.tvDetailName);
        TextView tvBlurb = view.findViewById(R.id.tvDetailBlurb);
        TextView tvTags = view.findViewById(R.id.tvDetailTags);
        Button btnBack = view.findViewById(R.id.btnBack);

        if (getArguments() != null) {
            String name = getArguments().getString(ARG_NAME);
            String blurb = getArguments().getString(ARG_BLURB);
            String tags = getArguments().getString(ARG_TAGS);
            String id = getArguments().getString(ARG_ID);

            tvName.setText(name);
            tvBlurb.setText(blurb);
            tvTags.setText(tags);

            String splashUrl = "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/" + id + "_0.jpg";
            if (getContext() != null) {
                Glide.with(this).load(splashUrl).into(imgBig);
            }
        }

        // Back button pops the fragment off the stack
        btnBack.setOnClickListener(v -> {
            if (getParentFragmentManager() != null) {
                getParentFragmentManager().popBackStack();
            }
        });

        return view;
    }
}