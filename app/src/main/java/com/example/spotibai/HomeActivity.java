
package com.example.spotibai;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class HomeActivity extends AppCompatActivity {

    TextView tvSong1, tvSong2, tvSong3, tvNowPlaying;
    Button btnLogout, btnPrevious, btnPlayPause, btnNext;

    String[] songs = {
            "Golden Hour",
            "Midnight Dreams",
            "Summer Vibes",
            "Snooze - SZA",
            "Best Part - Daniel Caesar ft. H.E.R.",
            "Get You - Daniel Caesar ft. Kali Uchis",
            "Japanese Denim - Daniel Caesar",
            "Adorn - Miguel",
            "Sure Thing - Miguel",
            "Focus - H.E.R."
    };

    int currentSong = -1;
    boolean isPlaying = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Connect XML elements
        tvSong1 = findViewById(R.id.tvSong1);
        tvSong2 = findViewById(R.id.tvSong2);
        tvSong3 = findViewById(R.id.tvSong3);
        tvNowPlaying = findViewById(R.id.tvNowPlaying);

        btnLogout = findViewById(R.id.btnLogout);
        btnPrevious = findViewById(R.id.btnPrevious);
        btnPlayPause = findViewById(R.id.btnPlayPause);
        btnNext = findViewById(R.id.btnNext);

        // Connect all 10 songs
        TextView[] songViews = {
                tvSong1,
                tvSong2,
                tvSong3,
                findViewById(R.id.tvSong4),
                findViewById(R.id.tvSong5),
                findViewById(R.id.tvSong6),
                findViewById(R.id.tvSong7),
                findViewById(R.id.tvSong8),
                findViewById(R.id.tvSong9),
                findViewById(R.id.tvSong10)
        };

        // Make songs clickable
        for (int i = 0; i < songs.length; i++) {
            final int index = i;
            songViews[i].setOnClickListener(v -> selectSong(index));
        }

        // Next button
        btnNext.setOnClickListener(v -> {
            int next = currentSong < 0 ? 0 :
                    (currentSong + 1) % songs.length;

            selectSong(next);
        });

        // Previous button
        btnPrevious.setOnClickListener(v -> {
            int previous = currentSong < 0 ? 0 :
                    (currentSong - 1 + songs.length) % songs.length;

            selectSong(previous);
        });

        // Play/Pause button
        btnPlayPause.setOnClickListener(v -> {

            if (currentSong == -1) {
                Toast.makeText(this,
                        "Please select a song first!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            isPlaying = !isPlaying;

            btnPlayPause.setText(isPlaying ? "PAUSE" : "PLAY");
        });

        // Logout button
        btnLogout.setOnClickListener(v -> {

            FirebaseAuth.getInstance().signOut();

            Intent intent = new Intent(
                    HomeActivity.this,
                    MainActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
            finish();
        });
    }

    // Select song
    private void selectSong(int index) {

        currentSong = index;
        isPlaying = false;

        tvNowPlaying.setText(songs[index]);

        btnPlayPause.setText("PLAY");

        Toast.makeText(this,
                "Selected: " + songs[index],
                Toast.LENGTH_SHORT).show();
    }
}
