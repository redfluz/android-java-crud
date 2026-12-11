package com.youtube.crudyoutube;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.youtube.crudyoutube.adapter.ReadAdapter;
import com.youtube.crudyoutube.db.DatabaseHelper;

public class ListFragment extends Fragment {
    private ReadAdapter readAdapter;
    private DatabaseHelper databaseHelper;

    public ListFragment() {
        super(R.layout.list_layout);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        NavController navController = Navigation.findNavController(view);
        databaseHelper = new DatabaseHelper(requireContext());

        view.findViewById(R.id.createButton).setOnClickListener(view1 -> {
            Bundle bundle = new Bundle();
            bundle.putString("name", "");
            bundle.putInt("age", 0);
            bundle.putInt("personId", 0);
            navController.navigate(R.id.navForm, bundle);
        });

        readAdapter = new ReadAdapter(navController);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        RecyclerView recyclerView = view.findViewById(R.id.recycledViewListLayout);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.addItemDecoration(new DividerItemDecoration(
                recyclerView.getContext(), linearLayoutManager.getOrientation()));
        recyclerView.setAdapter(readAdapter);
    }

    @Override
    public void onResume() {
        super.onResume();
        // Reload every time we come back from the form so the list is always fresh.
        if (databaseHelper != null) {
            readAdapter.submitList(databaseHelper.readPersons());
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (databaseHelper != null) {
            databaseHelper.close();
            databaseHelper = null;
        }
    }
}
