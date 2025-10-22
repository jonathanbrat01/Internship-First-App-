package The.APP;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import android.widget.RadioGroup;
import android.widget.Button;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextView timerText;
    private TextView messageText;
    private Button startStopbtn;
    private RadioGroup radioGroup;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private boolean isRunning = false;
    private double time = 0.0;
    private Thread timerThread;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // set xml layout
        setContentView(R.layout.activity_main);
        // textview
        timerText = findViewById(R.id.timerText);
        messageText = findViewById(R.id.messageText);

        // buttons
        startStopbtn = findViewById(R.id.startStopbtn);

        // for radio buttons
        radioGroup = findViewById(R.id.radioGroup);

        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            String message;
            // this is for button a
            if (checkedId == R.id.radioAlpha) {
                message = "Option Alpha Selected";
            } else if (checkedId == R.id.radioBravo) {
                message = "Option Bravo Selected";
            } else if (checkedId == R.id.radioCharlie) {
                message = "Option Charlie Selected";
            } else {
                message = " ";
            }
                messageText.setText(message);
        });

        startStopbtn.setOnClickListener(v -> {
            if (isRunning) {
                stopTimer();
            } else {
                startTimer();
            }
        });
    }
    private void startTimer() {
        isRunning = true;
        startStopbtn.setText("Stop");

        timerThread = new Thread(() -> {
            while (isRunning) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    return;
                }

                time += 0.1;
                handler.post(() ->
                        timerText.setText(String.format(Locale.US, "%.1f s", time)));
            }
        });
        timerThread.start();
    }
    private void stopTimer() {
        isRunning = false;
        startStopbtn.setText("Start");
        if (timerThread != null) {
            timerThread.interrupt();
            timerThread = null;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopTimer();
    }
}