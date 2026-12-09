package com.example.whackamole;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PlayerActivity extends AppCompatActivity {

    private TextView tvPlayerScore;
    private EditText etPlayerName;
    private RadioGroup rgAvatar;
    private int finalScore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tvPlayerScore = findViewById(R.id.tv_playerscore);
        etPlayerName = findViewById(R.id.et_playername);
        rgAvatar = findViewById(R.id.rg_avatar);

        // Receive score value passed from GameActivity
        Intent intent = getIntent();
        finalScore = intent.getIntExtra("score",0);
        tvPlayerScore.setText("Score: " + finalScore);
    }

    /**
     * Triggered when user clicks the Submit button
     * @param view submit button view
     */
    public void onClickSubmit(View view) {
        // Get player name input and remove leading/trailing whitespace
        String name = etPlayerName.getText().toString().trim();
        // Validate: name cannot be empty
        if(name.isEmpty()){
            etPlayerName.setError("Please enter your name");
            return;
        }

        // Get selected avatar colour radio button id
        int checkedId = rgAvatar.getCheckedRadioButtonId();
        int avatarColour;

        if(checkedId == R.id.rb_grey){
            avatarColour = 0;
        }else if(checkedId == R.id.rb_blue){
            avatarColour =1;
        }else if(checkedId == R.id.rb_orange){
            avatarColour =2;
        }else if(checkedId == R.id.rb_green){
            avatarColour =3;
        }else if(checkedId == R.id.rb_purple){
            avatarColour =4;
        }else{
            // Default value for Pink colour
            avatarColour =5;
        }

        // Create new Player instance and add to leaderboard singleton
        Player newPlayer = new Player(name, avatarColour, finalScore);
        Leaderboard.getInstance().addPlayer(newPlayer);

        // Navigate to LeaderboardActivity
        Intent intent = new Intent(PlayerActivity.this, LeaderboardActivity.class);
        startActivity(intent);
    }
}
