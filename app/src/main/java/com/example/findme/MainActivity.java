package com.example.findme;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends BaseActivity {

    private static final String KEY_SELECTED = "selected_tab";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottom = findViewById(R.id.bottomNav);

        // 기본 탭 선택 (복원 지원)
        int selected = savedInstanceState == null ? R.id.tab_lost
                : savedInstanceState.getInt(KEY_SELECTED, R.id.tab_lost);
        bottom.setSelectedItemId(selected);
        switchTo(selected, false);

        bottom.setOnItemSelectedListener(item -> {
            switchTo(item.getItemId(), true);
            return true;
        });
    }

    private void switchTo(int itemId, boolean animate) {
        Fragment f; String tag;
        if (itemId == R.id.tab_lost) { f = new LostFeedFragment(); tag = "lost"; }
        else if (itemId == R.id.tab_found) { f = new FoundFeedFragment(); tag = "found"; }
        else if (itemId == R.id.tab_chat) {f = new ChatFragment(); tag = "chat";}
        else { f = new MyPageFragment(); tag = "mypage"; }

        if (animate) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .setCustomAnimations(
                            android.R.anim.fade_in, android.R.anim.fade_out,
                            android.R.anim.fade_in, android.R.anim.fade_out
                    )
                    .replace(R.id.container, f, tag)
                    .commit();
        } else {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.container, f, tag)
                    .commit();
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        BottomNavigationView bottom = findViewById(R.id.bottomNav);
        outState.putInt(KEY_SELECTED, bottom.getSelectedItemId());
        super.onSaveInstanceState(outState);
    }
}