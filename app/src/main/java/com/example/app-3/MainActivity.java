package com.example.app-3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private TextView stepCountValue;
    private TextView workoutLogText;
    private int steps = 0;
    private String workoutLog = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        stepCountValue = findViewById(R.id.stepCountValue);
        workoutLogText = findViewById(R.id.workoutLogText);

        Button incrementStepsButton = findViewById(R.id.incrementStepsButton);
        incrementStepsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                steps += 100;
                stepCountValue.setText(String.valueOf(steps));
                Toast.makeText(MainActivity.this, "100 steps added!", Toast.LENGTH_SHORT).show();
            }
        });

        Button startWorkoutButton = findViewById(R.id.startWorkoutButton);
        startWorkoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                workoutLog += "Workout at " + System.currentTimeMillis() + "
";
                workoutLogText.setText(workoutLog);
                Toast.makeText(MainActivity.this, "Workout started!", Toast.LENGTH_SHORT).show();
            }
        });

        Button viewHistoryButton = findViewById(R.id.viewHistoryButton);
        viewHistoryButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "History would open here.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
