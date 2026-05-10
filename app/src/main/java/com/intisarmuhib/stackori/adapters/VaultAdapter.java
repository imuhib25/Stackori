package com.intisarmuhib.stackori.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.intisarmuhib.stackori.R;
import com.intisarmuhib.stackori.SupabaseManager;
import com.intisarmuhib.stackori.models.VaultItem;
import java.util.List;

public class VaultAdapter extends RecyclerView.Adapter<VaultAdapter.VaultViewHolder> {

    public interface OnVaultClickListener {
        void onVaultClick(VaultItem item);
    }

    private List<VaultItem> vaultItems;
    private OnVaultClickListener listener;

    public VaultAdapter(List<VaultItem> vaultItems, OnVaultClickListener listener) {
        this.vaultItems = vaultItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VaultViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_vault, parent, false);
        return new VaultViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VaultViewHolder holder, int position) {
        VaultItem item = vaultItems.get(position);
        holder.tvTitle.setText(item.getTitle());
        holder.tvContent.setText(item.getContent());
        holder.tvType.setText(item.getType().toString());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onVaultClick(item);
        });

        holder.itemView.setOnLongClickListener(v -> {
            SupabaseManager.deleteItem("vault", item.getId(), new SupabaseManager.AuthCallback() {
                @Override
                public void onSuccess() {
                    vaultItems.remove(holder.getAdapterPosition());
                    notifyItemRemoved(holder.getAdapterPosition());
                }

                @Override
                public void onError(String message) {}
            });
            return true;
        });

        holder.tagsContainer.removeAllViews();
        if (item.getTags() != null) {
            for (String tag : item.getTags()) {
                TextView tagView = new TextView(holder.itemView.getContext());
                tagView.setText("#" + tag);
                tagView.setTextSize(10);
                tagView.setTextColor(0xFFA8ABB3); // on_surface_variant
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                params.setMargins(0, 0, 16, 0);
                tagView.setLayoutParams(params);
                holder.tagsContainer.addView(tagView);
            }
        }
    }

    @Override
    public int getItemCount() {
        return vaultItems.size();
    }

    static class VaultViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvContent, tvType;
        LinearLayout tagsContainer;

        public VaultViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvVaultTitle);
            tvContent = itemView.findViewById(R.id.tvVaultContent);
            tvType = itemView.findViewById(R.id.tvVaultType);
            tagsContainer = itemView.findViewById(R.id.tagsContainer);
        }
    }
}