package com.youtube.crudyoutube.adapter;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.navigation.NavController;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.youtube.crudyoutube.R;
import com.youtube.crudyoutube.model.DataModel;

public class ReadAdapter extends ListAdapter<DataModel, ReadAdapter.ViewHolder> {
    private static final DiffUtil.ItemCallback<DataModel> DIFF_CALLBACK =
            new DiffUtil.ItemCallback<>() {
                @Override
                public boolean areItemsTheSame(@NonNull DataModel oldItem, @NonNull DataModel newItem) {
                    return oldItem.getPersonId() == newItem.getPersonId();
                }

                @Override
                public boolean areContentsTheSame(@NonNull DataModel oldItem, @NonNull DataModel newItem) {
                    return oldItem.getAge() == newItem.getAge()
                            && oldItem.getName().equals(newItem.getName());
                }
            };

    private final NavController navController;

    public ReadAdapter(NavController navController) {
        super(DIFF_CALLBACK);
        this.navController = navController;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        return new ViewHolder(inflater.inflate(R.layout.list_layout_detail, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        DataModel person = getItem(position);
        holder.getName().setText(person.getName());
        holder.getAge().setText(String.valueOf(person.getAge()));
        holder.itemView.setOnClickListener(view -> {
            Bundle bundle = new Bundle();
            bundle.putString("name", person.getName());
            bundle.putInt("age", person.getAge());
            bundle.putInt("personId", person.getPersonId());
            navController.navigate(R.id.navForm, bundle);
        });
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView name;
        private final TextView age;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.nameLayoutDetail);
            age = itemView.findViewById(R.id.ageLayoutDetail);
        }

        public TextView getName() {
            return name;
        }

        public TextView getAge() {
            return age;
        }
    }
}
