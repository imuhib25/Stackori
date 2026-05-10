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
import com.intisarmuhib.stackori.adapters.TaskAdapter;
import com.intisarmuhib.stackori.models.Task;
import java.util.List;

public class TasksFragment extends Fragment {

    private RecyclerView recyclerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tasks, container, false);

        recyclerView = view.findViewById(R.id.rvTasks);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        view.findViewById(R.id.fabAddTask).setOnClickListener(v -> {
            AddTaskDialogFragment dialog = new AddTaskDialogFragment();
            dialog.setOnTaskAddedListener(this::fetchTasks);
            dialog.show(getParentFragmentManager(), "add_task");
        });

        fetchTasks();

        return view;
    }

    private void fetchTasks() {
        SupabaseManager.fetchTasks(new SupabaseManager.DbCallback<List<Task>>() {
            @Override
            public void onSuccess(List<Task> result) {
                recyclerView.setAdapter(new TaskAdapter(result, task -> {
                    Toast.makeText(getContext(), "Task: " + task.getTitle(), Toast.LENGTH_SHORT).show();
                }));
            }

            @Override
            public void onError(String message) {
                Toast.makeText(getContext(), "Error: " + message, Toast.LENGTH_SHORT).show();
            }
        });
    }
}