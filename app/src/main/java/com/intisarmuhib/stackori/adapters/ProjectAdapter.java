package com.intisarmuhib.stackori.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.intisarmuhib.stackori.R;
import com.intisarmuhib.stackori.SupabaseManager;
import com.intisarmuhib.stackori.models.Project;
import java.util.List;

public class ProjectAdapter extends RecyclerView.Adapter<ProjectAdapter.ProjectViewHolder> {

    private List<Project> projectList;

    public interface OnProjectClickListener {
        void onProjectClick(Project project);
    }

    private OnProjectClickListener listener;

    public ProjectAdapter(List<Project> projectList, OnProjectClickListener listener) {
        this.projectList = projectList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ProjectViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_project, parent, false);
        return new ProjectViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProjectViewHolder holder, int position) {
        Project project = projectList.get(position);
        holder.tvName.setText(project.getName());
        holder.tvDesc.setText(project.getDescription());
        holder.tvStatus.setText("STATUS: " + project.getStatus().toUpperCase());
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onProjectClick(project);
        });

        holder.itemView.setOnLongClickListener(v -> {
            SupabaseManager.deleteItem("projects", project.getId(), new SupabaseManager.AuthCallback() {
                @Override
                public void onSuccess() {
                    projectList.remove(holder.getAdapterPosition());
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
        return projectList.size();
    }

    static class ProjectViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDesc, tvStatus;

        public ProjectViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvProjectName);
            tvDesc = itemView.findViewById(R.id.tvProjectDesc);
            tvStatus = itemView.findViewById(R.id.tvProjectStatus);
        }
    }
}