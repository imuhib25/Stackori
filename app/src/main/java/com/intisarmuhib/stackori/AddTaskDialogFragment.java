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
import com.intisarmuhib.stackori.models.Task;

public class AddTaskDialogFragment extends BottomSheetDialogFragment {

    public interface OnTaskAddedListener {
        void onTaskAdded();
    }

    private OnTaskAddedListener listener;

    public void setOnTaskAddedListener(OnTaskAddedListener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_add_task, container, false);

        EditText etTitle = view.findViewById(R.id.etTaskTitle);
        RadioGroup rgPriority = view.findViewById(R.id.rgPriority);

        view.findViewById(R.id.btnSubmitTask).setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            int selectedId = rgPriority.getCheckedRadioButtonId();
            String priority = "Medium";
            
            if (selectedId == R.id.rbHigh) priority = "High";
            else if (selectedId == R.id.rbLow) priority = "Low";

            if (title.isEmpty()) {
                Toast.makeText(getContext(), "Title required", Toast.LENGTH_SHORT).show();
                return;
            }

            Task task = new Task(null, title, "Todo", priority, SupabaseManager.getCurrentUserId());
            SupabaseManager.insertTask(task, new SupabaseManager.AuthCallback() {
                @Override
                public void onSuccess() {
                    if (listener != null) listener.onTaskAdded();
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