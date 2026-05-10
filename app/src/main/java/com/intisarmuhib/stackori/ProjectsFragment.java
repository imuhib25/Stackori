package com.intisarmuhib.stackori;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.intisarmuhib.stackori.adapters.ProjectAdapter;
import com.intisarmuhib.stackori.models.Project;
import java.util.List;

public class ProjectsFragment extends Fragment {

    private RecyclerView recyclerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_projects, container, false);

        recyclerView = view.findViewById(R.id.rvProjects);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        view.findViewById(R.id.fabAddProject).setOnClickListener(v -> {
            AddProjectDialogFragment dialog = new AddProjectDialogFragment();
            dialog.setOnProjectAddedListener(this::fetchProjects);
            dialog.show(getParentFragmentManager(), "add_project");
        });

        fetchProjects();

        return view;
    }

    private void fetchProjects() {
        SupabaseManager.fetchProjects(new SupabaseManager.DbCallback<List<Project>>() {
            @Override
            public void onSuccess(List<Project> result) {
                recyclerView.setAdapter(new ProjectAdapter(result, project -> {
                    // Show details or edit
                    Toast.makeText(getContext(), "Project Details: " + project.getName(), Toast.LENGTH_SHORT).show();
                }));
            }

            @Override
            public void onError(String message) {
                Toast.makeText(getContext(), "Error: " + message, Toast.LENGTH_SHORT).show();
            }
        });
    }
}