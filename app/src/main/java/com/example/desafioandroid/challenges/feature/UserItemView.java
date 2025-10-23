package com.example.desafioandroid.challenges.feature;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.desafioandroid.R;

public class UserItemView extends LinearLayout {

    private TextView tvUserName;
    private TextView tvUserEmail;

    public interface OnFavoriteClickListener {
        void onFavoriteClicked();
    }

    private OnFavoriteClickListener listener;

    public void setOnFavoriteClickListener(OnFavoriteClickListener listener) {
        this.listener = listener;
    }

    public UserItemView(Context context) {
        super(context);
        init(context);
    }

    public UserItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    private void init(Context context) {
        inflate(context, R.layout.user_item, this);
        setOrientation(VERTICAL);

        tvUserName = findViewById(R.id.tvUserName);
        tvUserEmail = findViewById(R.id.tvUserEmail);
        Button btnFavorite = findViewById(R.id.btnFavorite);

        btnFavorite.setOnClickListener(v -> {
            if (listener != null) listener.onFavoriteClicked();
        });
    }

    public void setUserName(String name) {
        tvUserName.setText(name);
    }

    public void setUserEmail(String email) {
        tvUserEmail.setText(email);
    }
}

