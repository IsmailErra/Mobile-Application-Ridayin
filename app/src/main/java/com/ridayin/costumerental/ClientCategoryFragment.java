package com.ridayin.costumerental;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ClientCategoryFragment extends Fragment {

    private static final String ARG_CATEGORY = "category";
    private RecyclerView recyclerView;

    public static ClientCategoryFragment newInstance(int category) {
        ClientCategoryFragment fragment = new ClientCategoryFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_CATEGORY, category);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_client_category, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        setupRecyclerView();

        return view;
    }

    private void setupRecyclerView() {
        List<Costume> costumes = getCostumesForCategory();

        GridLayoutManager layoutManager = new GridLayoutManager(getContext(), 2);
        recyclerView.setLayoutManager(layoutManager);

        CostumeAdapter adapter = new CostumeAdapter(costumes);
        recyclerView.setAdapter(adapter);
    }

    private List<Costume> getCostumesForCategory() {
        List<Costume> costumes = new ArrayList<>();
        int category = getArguments().getInt(ARG_CATEGORY, 0);

        switch (category) {
            case 0: // All
                costumes.add(new Costume("1", "Royal Prince", 25.0, "costume", true, "Beautiful royal costume"));
                costumes.add(new Costume("2", "Traditional Caftan", 30.0, "caftan", true, "Elegant traditional caftan"));
                costumes.add(new Costume("3", "Graduation Gown", 35.0, "vocation", true, "Graduation ceremony gown"));
                costumes.add(new Costume("4", "Superhero Costume", 15.0, "children", true, "Kids superhero costume"));
                costumes.add(new Costume("5", "Knight Armor", 28.0, "costume", false, "Medieval knight armor"));
                costumes.add(new Costume("6", "Wedding Caftan", 40.0, "caftan", true, "Luxury wedding caftan"));
                break;

            case 1: // Costumes
                costumes.add(new Costume("1", "Royal Prince", 25.0, "costume", true, "Beautiful royal costume"));
                costumes.add(new Costume("5", "Knight Armor", 28.0, "costume", false, "Medieval knight armor"));
                costumes.add(new Costume("7", "Wizard Robe", 22.0, "costume", true, "Magical wizard robe"));
                costumes.add(new Costume("8", "Pirate Costume", 20.0, "costume", true, "Adventure pirate costume"));
                break;

            case 2: // Caftans
                costumes.add(new Costume("2", "Traditional Caftan", 30.0, "caftan", true, "Elegant traditional caftan"));
                costumes.add(new Costume("6", "Wedding Caftan", 40.0, "caftan", true, "Luxury wedding caftan"));
                costumes.add(new Costume("9", "Modern Caftan", 32.0, "caftan", true, "Contemporary design caftan"));
                costumes.add(new Costume("10", "Ceremony Caftan", 35.0, "caftan", false, "Special ceremony caftan"));
                break;

            case 3: // Vocation
                costumes.add(new Costume("3", "Graduation Gown", 35.0, "vocation", true, "Graduation ceremony gown"));
                costumes.add(new Costume("11", "Wedding Dress", 45.0, "vocation", true, "Beautiful wedding dress"));
                costumes.add(new Costume("12", "Baptism Outfit", 20.0, "vocation", true, "Traditional baptism outfit"));
                costumes.add(new Costume("13", "Party Costume", 25.0, "vocation", true, "Fun party costume"));
                break;

            case 4: // Children
                costumes.add(new Costume("4", "Superhero Costume", 15.0, "children", true, "Kids superhero costume"));
                costumes.add(new Costume("14", "Princess Dress", 18.0, "children", true, "Magical princess dress"));
                costumes.add(new Costume("15", "Animal Costume", 12.0, "children", true, "Cute animal costume"));
                costumes.add(new Costume("16", "Space Astronaut", 16.0, "children", true, "Space explorer costume"));
                break;
        }

        return costumes;
    }
}