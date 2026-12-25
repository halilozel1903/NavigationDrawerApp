package com.halil.ozel.navigationdrawerapp;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/** The content of the drawer: a header image and the list of topics. */
public class NavigationDrawerFragment extends Fragment {

    public NavigationDrawerFragment() {
        super(R.layout.fragment_navigation);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView recyclerView = view.findViewById(R.id.drawerList);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(new ClassAdapter(NavigationDrawerItem.getData(), this::openTopic));
    }

    private void openTopic(NavigationDrawerItem item) {
        DrawerLayout drawerLayout = requireActivity().findViewById(R.id.drawerLayout);
        drawerLayout.closeDrawers();
        startActivity(TopicActivity.createIntent(requireContext(), getString(item.title())));
    }
}
