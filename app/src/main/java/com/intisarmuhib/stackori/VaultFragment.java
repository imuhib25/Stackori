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
import com.intisarmuhib.stackori.adapters.VaultAdapter;
import com.intisarmuhib.stackori.models.VaultItem;
import java.util.List;

public class VaultFragment extends Fragment {

    private RecyclerView recyclerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_vault, container, false);

        recyclerView = view.findViewById(R.id.rvVault);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        view.findViewById(R.id.fabAddVault).setOnClickListener(v -> {
            AddVaultDialogFragment dialog = new AddVaultDialogFragment();
            dialog.setOnVaultItemAddedListener(this::fetchVaultItems);
            dialog.show(getParentFragmentManager(), "add_vault");
        });

        fetchVaultItems();

        return view;
    }

    private void fetchVaultItems() {
        SupabaseManager.fetchVaultItems(new SupabaseManager.DbCallback<List<VaultItem>>() {
            @Override
            public void onSuccess(List<VaultItem> result) {
                recyclerView.setAdapter(new VaultAdapter(result, item -> {
                    Toast.makeText(getContext(), "Vault Item: " + item.getTitle(), Toast.LENGTH_SHORT).show();
                }));
            }

            @Override
            public void onError(String message) {
                Toast.makeText(getContext(), "Error: " + message, Toast.LENGTH_SHORT).show();
            }
        });
    }
}