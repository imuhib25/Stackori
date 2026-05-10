package com.intisarmuhib.stackori;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.intisarmuhib.stackori.models.Project;

public class AddProjectDialogFragment extends BottomSheetDialogFragment {

    public interface OnProjectAddedListener {
        void onProjectAdded();
    }

    private OnProjectAddedListener listener;

    public void setOnProjectAddedListener(OnProjectAddedListener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_add_project, container, false);

        EditText etName = view.findViewById(R.id.etProjectName);
        EditText etDesc = view.findViewById(R.id.etProjectDesc);

        view.findViewById(R.id.btnSubmitProject).setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String desc = etDesc.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(getContext(), "Name required", Toast.LENGTH_SHORT).show();
                return;
            }

            Project project = new Project(null, name, desc, "Active", SupabaseManager.getCurrentUserId());
            SupabaseManager.insertProject(project, new SupabaseManager.AuthCallback() {
                @Override
                public void onSuccess() {
                    if (listener != null) listener.onProjectAdded();
                    dismiss();
                }

                @Override
                public void onError(String message) {
                    Toast.makeText(getContext(), "Error: " + message, Toast.LENGTH_SHORT).show();
                }
            });
        });

        return view;
    }
}