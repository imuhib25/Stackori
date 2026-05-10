package com.intisarmuhib.stackori;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

public class AddBottomSheetDialogFragment extends BottomSheetDialogFragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.bottom_sheet_add, container, false);

        view.findViewById(R.id.btnAddProject).setOnClickListener(v -> {
            Toast.makeText(getContext(), "Project Creation Module: LOADING...", Toast.LENGTH_SHORT).show();
            dismiss();
        });

        view.findViewById(R.id.btnAddTask).setOnClickListener(v -> {
            Toast.makeText(getContext(), "Task Initialization: LOADING...", Toast.LENGTH_SHORT).show();
            dismiss();
        });

        view.findViewById(R.id.btnAddVault).setOnClickListener(v -> {
            Toast.makeText(getContext(), "Vault Storage: LOADING...", Toast.LENGTH_SHORT).show();
            dismiss();
        });

        return view;
    }
}