package com.halil.ozel.navigationdrawerapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.function.Consumer;

public class ClassAdapter extends RecyclerView.Adapter<ClassAdapter.MyViewHolder> {

    private final List<NavigationDrawerItem> items;
    private final Consumer<NavigationDrawerItem> onItemClick;

    ClassAdapter(List<NavigationDrawerItem> items, Consumer<NavigationDrawerItem> onItemClick) {
        this.items = items;
        this.onItemClick = onItemClick;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        return new MyViewHolder(inflater.inflate(R.layout.drawer_row, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        NavigationDrawerItem item = items.get(position);
        holder.title.setText(item.title());
        holder.icon.setImageResource(item.icon());
        holder.itemView.setOnClickListener(view -> onItemClick.accept(item));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class MyViewHolder extends RecyclerView.ViewHolder {

        final TextView title;
        final ImageView icon;

        MyViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.title);
            icon = itemView.findViewById(R.id.imgIcon);
        }
    }
}
