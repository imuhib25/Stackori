package com.intisarmuhib.stackori;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.intisarmuhib.stackori.models.VaultItem;

public class AddVaultDialogFragment extends BottomSheetDialogFragment {

    public interface OnVaultItemAddedListener {
        void onVaultItemAdded();
    }

    private OnVaultItemAddedListener listener;

    public void setOnVaultItemAddedListener(OnVaultItemAddedListener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_add_vault, container, false);

        EditText etTitle = view.findViewById(R.id.etVaultTitle);
        EditText etContent = view.findViewById(R.id.etVaultContent);
        RadioGroup rgType = view.findViewById(R.id.rgVaultType);

        view.findViewById(R.id.btnSubmitVault).setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String content = etContent.getText().toString().trim();
            int selectedId = rgType.getCheckedRadioButtonId();
            String type = "IDEA";
            
            if (selectedId == R.id.rbSnippet) type = "SNIPPET";
            else if (selectedId == R.id.rbDoc) type = "DOC";

            if (title.isEmpty()) {
                Toast.makeText(getContext(), "Title required", Toast.LENGTH_SHORT).show();
                return;
            }

            VaultItem item = new VaultItem(null, title, content, type, null, SupabaseManager.getCurrentUserId());
            SupabaseManager.insertVaultItem(item, new SupabaseManager.AuthCallback() {
                @Override
                public void onSuccess() {
                    if (listener != null) listener.onVaultItemAdded();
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