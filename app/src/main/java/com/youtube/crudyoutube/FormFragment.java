package com.youtube.crudyoutube;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import com.youtube.crudyoutube.db.DatabaseHelper;

public class FormFragment extends Fragment {
    private EditText name;
    private EditText age;
    private int personId;
    private DatabaseHelper databaseHelper;

    public FormFragment() {
        super(R.layout.form_layout);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        NavController navController = Navigation.findNavController(view);
        databaseHelper = new DatabaseHelper(requireContext());

        view.findViewById(R.id.listButton).setOnClickListener(view1 -> navController.popBackStack());
        view.findViewById(R.id.saveButton).setOnClickListener(view1 -> save(navController));
        view.findViewById(R.id.deleteButton).setOnClickListener(view1 -> delete(navController));

        name = view.findViewById(R.id.nameLayoutDetail);
        age = view.findViewById(R.id.ageLayoutDetail);

        Bundle arguments = requireArguments();
        personId = arguments.getInt("personId", 0);
        if (personId > 0) {
            name.setText(arguments.getString("name", ""));
            age.setText(String.valueOf(arguments.getInt("age", 0)));
            view.findViewById(R.id.deleteButton).setEnabled(true);
        }
    }

    private void save(NavController navController) {
        String nameValue = name.getText().toString().trim();
        String ageValue = age.getText().toString().trim();

        if (nameValue.isEmpty()) {
            Toast.makeText(requireContext(), R.string.invalid_name, Toast.LENGTH_SHORT).show();
            return;
        }

        int ageNumber;
        try {
            ageNumber = Integer.parseInt(ageValue);
        } catch (NumberFormatException exception) {
            Toast.makeText(requireContext(), R.string.invalid_age, Toast.LENGTH_SHORT).show();
            return;
        }

        if (personId > 0) {
            databaseHelper.updatePerson(personId, nameValue, ageNumber);
        } else {
            databaseHelper.createPerson(nameValue, ageNumber);
        }
        navController.popBackStack();
    }

    private void delete(NavController navController) {
        if (personId > 0) {
            databaseHelper.deletePerson(personId);
            navController.popBackStack();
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
