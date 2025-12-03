package com.ridayin.costumerental;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class ClientPagerAdapter extends FragmentStateAdapter {

    public ClientPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // Return simple fragments for each category
        return ClientCategoryFragment.newInstance(position);
    }

    @Override
    public int getItemCount() {
        return 4; // All, Costumes, Caftans, Vocation
    }
}