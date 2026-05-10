package com.intisarmuhib.stackori;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.intisarmuhib.stackori.models.Project;
import com.intisarmuhib.stackori.models.Task;
import java.util.List;

public class DashboardFragment extends Fragment {

    private TextView tvProjectCount, tvTaskCount;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        tvProjectCount = view.findViewById(R.id.tvProjectCount);
        tvTaskCount = view.findViewById(R.id.tvTaskCount);

        view.findViewById(R.id.btnLogout).setOnClickListener(v -> {
            SupabaseManager.logout(new SupabaseManager.AuthCallback() {
                @Override
                public void onSuccess() {
                    if (getActivity() != null) {
                        startActivity(new Intent(getActivity(), LoginActivity.class));
                        getActivity().finish();
                    }
                }

                @Override
                public void onError(String message) {
                    Toast.makeText(getContext(), "Error: " + message, Toast.LENGTH_SHORT).show();
                }
            });
        });

        // Make stats clickable to show add dialogs
        view.findViewById(R.id.cardProjects).setOnClickListener(v -> {
            AddProjectDialogFragment dialog = new AddProjectDialogFragment();
            dialog.setOnProjectAddedListener(this::fetchStats);
            dialog.show(getParentFragmentManager(), "add_project_dash");
        });

        view.findViewById(R.id.cardTasks).setOnClickListener(v -> {
            AddTaskDialogFragment dialog = new AddTaskDialogFragment();
            dialog.setOnTaskAddedListener(this::fetchStats);
            dialog.show(getParentFragmentManager(), "add_task_dash");
        });

        fetchStats();

        return view;
    }

    private void fetchStats() {
        SupabaseManager.fetchProjects(new SupabaseManager.DbCallback<List<Project>>() {
            @Override
            public void onSuccess(List<Project> result) {
                tvProjectCount.setText(String.valueOf(result.size()));
            }

            @Override
            public void onError(String message) {}
        });

        SupabaseManager.fetchTasks(new SupabaseManager.DbCallback<List<Task>>() {
            @Override
            public void onSuccess(List<Task> result) {
                tvTaskCount.setText(String.valueOf(result.size()));
            }

            @Override
            public void onError(String message) {}
        });
    }
}