package com.intisarmuhib.stackori;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class OnboardingSlideFragment extends Fragment {

    private static final String ARG_TITLE = "title";
    private static final String ARG_BODY = "body";
    private static final String ARG_IMAGE_RES = "image_res";
    private static final String ARG_EXTRA_TITLE = "extra_title";
    private static final String ARG_EXTRA_BODY = "extra_body";
    private static final String ARG_EXTRA_COLOR = "extra_color";

    public static OnboardingSlideFragment newInstance(String title, String body, int imageRes, String extraTitle, String extraBody, int extraColor) {
        OnboardingSlideFragment fragment = new OnboardingSlideFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TITLE, title);
        args.putString(ARG_BODY, body);
        args.putInt(ARG_IMAGE_RES, imageRes);
        args.putString(ARG_EXTRA_TITLE, extraTitle);
        args.putString(ARG_EXTRA_BODY, extraBody);
        args.putInt(ARG_EXTRA_COLOR, extraColor);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_onboarding_slide, container, false);
        
        TextView headline = view.findViewById(R.id.slideHeadline);
        TextView body = view.findViewById(R.id.slideBody);
        ImageView image = view.findViewById(R.id.slideImage);
        LinearLayout extraContainer = view.findViewById(R.id.extraInfoContainer);

        if (getArguments() != null) {
            headline.setText(getArguments().getString(ARG_TITLE));
            body.setText(getArguments().getString(ARG_BODY));
            image.setImageResource(getArguments().getInt(ARG_IMAGE_RES));

            // Add extra info section
            View extraInfoView = inflater.inflate(R.layout.layout_extra_info, extraContainer, false);
            TextView extraTitle = extraInfoView.findViewById(R.id.extraTitle);
            TextView extraBody = extraInfoView.findViewById(R.id.extraBody);
            
            extraTitle.setText(getArguments().getString(ARG_EXTRA_TITLE));
            extraBody.setText(getArguments().getString(ARG_EXTRA_BODY));
            extraTitle.setTextColor(getArguments().getInt(ARG_EXTRA_COLOR));
            
            extraContainer.addView(extraInfoView);
            
            // Add a second static info for depth if it's the first or last slide
            addStaticInfo(inflater, extraContainer);
        }

        return view;
    }

    private void addStaticInfo(LayoutInflater inflater, LinearLayout container) {
        // First static info
        View staticView1 = inflater.inflate(R.layout.layout_extra_info, container, false);
        ((TextView) staticView1.findViewById(R.id.extraTitle)).setText("SYSTEM UPTIME");
        ((TextView) staticView1.findViewById(R.id.extraBody)).setText("99.99% guaranteed availability across all distributed nodes in the cluster.");
        ((TextView) staticView1.findViewById(R.id.extraTitle)).setTextColor(0xFF64d0ff);
        container.addView(staticView1);

        // Second static info for more "fullness"
        View staticView2 = inflater.inflate(R.layout.layout_extra_info, container, false);
        ((TextView) staticView2.findViewById(R.id.extraTitle)).setText("NODE STATUS");
        ((TextView) staticView2.findViewById(R.id.extraBody)).setText("Active connection to MAINNET_V2. All protocols are currently operational.");
        ((TextView) staticView2.findViewById(R.id.extraTitle)).setTextColor(0xFF00e8c9);
        container.addView(staticView2);
    }
}