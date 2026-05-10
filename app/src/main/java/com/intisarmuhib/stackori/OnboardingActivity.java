package com.intisarmuhib.stackori;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import android.content.SharedPreferences;

public class OnboardingActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        viewPager = findViewById(R.id.viewPager);
        btnNext = findViewById(R.id.btnGetStarted);
        TabLayout tabLayout = findViewById(R.id.indicatorLayout);

        OnboardingAdapter adapter = new OnboardingAdapter(this);
        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            // Indicators are handled by tabBackground selector
        }).attach();

        btnNext.setOnClickListener(v -> {
            if (viewPager.getCurrentItem() < 2) {
                viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
            } else {
                launchMain();
            }
        });

        findViewById(R.id.btnSkip).setOnClickListener(v -> launchMain());

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                if (position == 2) {
                    btnNext.setText("Get Started");
                } else {
                    btnNext.setText("Next");
                }
            }
        });
    }

    private void launchMain() {
        // Save onboarding completion status
        SharedPreferences preferences = getSharedPreferences("stackori_prefs", MODE_PRIVATE);
        preferences.edit().putBoolean("onboarding_complete", true).apply();

        startActivity(new Intent(OnboardingActivity.this, LoginActivity.class));
        finish();
    }

    private static class OnboardingAdapter extends FragmentStateAdapter {

        public OnboardingAdapter(@NonNull FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            switch (position) {
                case 0:
                    return OnboardingSlideFragment.newInstance(
                            "Architect the Void",
                            "Design complex distributed systems with our proprietary Precision engine.",
                            R.drawable.ic_launcher_background,
                            "ULTRA LATENCY",
                            "Optimized monolithic architecture ensures sub-millisecond access to your assets.",
                            0xFF00d2ff // secondary color
                    );
                case 1:
                    return OnboardingSlideFragment.newInstance(
                            "Secure Core",
                            "Military-grade encryption for all your documentation and snippets.",
                            R.drawable.ic_launcher_foreground,
                            "SECURE CORE",
                            "End-to-end encryption for all your snippets. Your data stays in the Precision Void.",
                            0xFF73ffe3 // primary color
                    );
                case 2:
                default:
                    return OnboardingSlideFragment.newInstance(
                            "Execute with Precision",
                            "Manage your documentation in a high-performance environment designed for modern developers.",
                            R.drawable.ic_launcher_background,
                            "MODERN STACK",
                            "Built with the latest developer technologies to ensure future-proof stability.",
                            0xFF00e8c9 // primary_dim
                    );
            }
        }

        @Override
        public int getItemCount() {
            return 3;
        }
    }
}