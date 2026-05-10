package com.intisarmuhib.stackori.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.intisarmuhib.stackori.R;
import com.intisarmuhib.stackori.SupabaseManager;
import com.intisarmuhib.stackori.models.Task;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    public interface OnTaskClickListener {
        void onTaskClick(Task task);
    }

    private List<Task> taskList;
    private OnTaskClickListener listener;

    public TaskAdapter(List<Task> taskList, OnTaskClickListener listener) {
        this.taskList = taskList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = taskList.get(position);
        holder.tvTitle.setText(task.getTitle());
        holder.tvStatus.setText(task.getStatus());
        holder.tvPriority.setText(task.getPriority().toUpperCase());

        if (task.getPriority().equalsIgnoreCase("High")) {
            holder.priorityIndicator.setBackgroundColor(Color.parseColor("#d7383b")); // error-dim
        } else if (task.getPriority().equalsIgnoreCase("Medium")) {
            holder.priorityIndicator.setBackgroundColor(Color.parseColor("#00d2ff")); // secondary
        } else {
            holder.priorityIndicator.setBackgroundColor(Color.parseColor("#73ffe3")); // primary
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onTaskClick(task);
        });

        holder.itemView.setOnLongClickListener(v -> {
            SupabaseManager.deleteItem("tasks", task.getId(), new SupabaseManager.AuthCallback() {
                @Override
                public void onSuccess() {
                    taskList.remove(holder.getAdapterPosition());
                    notifyItemRemoved(holder.getAdapterPosition());
                }

                @Override
                public void onError(String message) {}
            });
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvStatus, tvPriority;
        View priorityIndicator;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTaskTitle);
            tvStatus = itemView.findViewById(R.id.tvTaskStatus);
            tvPriority = itemView.findViewById(R.id.tvPriority);
            priorityIndicator = itemView.findViewById(R.id.priorityIndicator);
        }
    }
}