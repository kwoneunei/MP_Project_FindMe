package com.example.findme;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ChatFragment extends Fragment {

    private LinearLayout chatContainer;
    private EditText etMessage;
    private Button btnSend;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_chat, container, false);

        chatContainer = v.findViewById(R.id.chatContainer);
        etMessage = v.findViewById(R.id.etMessage);
        btnSend = v.findViewById(R.id.btnSend);

        btnSend.setOnClickListener(view -> {
            String msg = etMessage.getText().toString().trim();
            if (msg.isEmpty()) return;

            TextView bubble = new TextView(getContext());
            bubble.setText(msg);
            bubble.setTextSize(16f);
            bubble.setPadding(20, 12, 20, 12);
            bubble.setBackgroundResource(android.R.drawable.dialog_holo_light_frame);

            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            lp.topMargin = 12;
            bubble.setLayoutParams(lp);

            chatContainer.addView(bubble);
            etMessage.setText("");
        });

        return v;
    }
}