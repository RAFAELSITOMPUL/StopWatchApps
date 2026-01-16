package com.example.stopwatchapps;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.stopwatchapps.adapter.TimeHistoryAdapter;
import com.example.stopwatchapps.dao.StudySessionDao;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextView tvTime, tvStatus, tvDailyStats;
    private Button btnStart, btnPause, btnReset;
    private RadioGroup rgMode;
    private RecyclerView rvHistory;
    private SwitchCompat swBatterySave;
    private TimeHistoryAdapter adapter;

    private Handler handler = new Handler();
    private long startTime, timeInMilliseconds, timeSwapBuff, updatedTime = 0L;
    private boolean isTimerMode = false;
    private boolean isBatterySaveMode = false;
    private long timerDuration = 25 * 60 * 1000L; // Default Pomodoro 25 min

    private StudySessionDao dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTime = findViewById(R.id.tvTime);
        tvStatus = findViewById(R.id.tvStatus);
        tvDailyStats = findViewById(R.id.tvDailyStats);
        btnStart = findViewById(R.id.btnStart);
        btnPause = findViewById(R.id.btnPause);
        btnReset = findViewById(R.id.btnReset);
        rgMode = findViewById(R.id.rgMode);
        rvHistory = findViewById(R.id.rvHistory);
        swBatterySave = findViewById(R.id.swBatterySave);

        dao = new StudySessionDao(this);
        dao.open();

        setupRecyclerView();
        updateDailyStats();
        createNotificationChannel();

        btnStart.setOnClickListener(v -> startAction());
        btnPause.setOnClickListener(v -> pauseAction());
        btnReset.setOnClickListener(v -> resetAction());

        rgMode.setOnCheckedChangeListener((group, checkedId) -> {
            isTimerMode = (checkedId == R.id.rbTimer);
            resetAction();
            tvStatus.setText(isTimerMode ? "Pomodoro Mode (25 min)" : "Stopwatch Mode");
            tvTime.setText(isTimerMode ? "00:25:00.000" : "00:00:00.000");
        });

        swBatterySave.setOnCheckedChangeListener((buttonView, isChecked) -> {
            isBatterySaveMode = isChecked;
        });
    }

    private void setupRecyclerView() {
        rvHistory.setLayoutManager(new LinearLayoutManager(this));
        Cursor cursor = dao.getAllSessions();
        adapter = new TimeHistoryAdapter(cursor);
        rvHistory.setAdapter(adapter);
    }

    private void startAction() {
        startTime = SystemClock.uptimeMillis();
        handler.postDelayed(updateTimeRunnable, 0);
        btnStart.setVisibility(View.GONE);
        btnPause.setVisibility(View.VISIBLE);
        rgMode.setEnabled(false); // Disable mode change during active session
    }

    private void pauseAction() {
        timeSwapBuff += timeInMilliseconds;
        handler.removeCallbacks(updateTimeRunnable);
        btnStart.setVisibility(View.VISIBLE);
        btnPause.setVisibility(View.GONE);
    }

    private void resetAction() {
        if (updatedTime > 0) {
            dao.insertSession(isTimerMode ? "TIMER" : "STOPWATCH", updatedTime, "");
            updateDailyStats();
            updateHistoryList();
        }
        startTime = 0L;
        timeInMilliseconds = 0L;
        timeSwapBuff = 0L;
        updatedTime = 0L;
        tvTime.setText(isTimerMode ? "00:25:00.000" : "00:00:00.000");
        handler.removeCallbacks(updateTimeRunnable);
        btnStart.setVisibility(View.VISIBLE);
        btnPause.setVisibility(View.GONE);
        rgMode.setEnabled(true);
    }

    private Runnable updateTimeRunnable = new Runnable() {
        public void run() {
            timeInMilliseconds = SystemClock.uptimeMillis() - startTime;
            updatedTime = timeSwapBuff + timeInMilliseconds;

            long displayTime = isTimerMode ? (timerDuration - updatedTime) : updatedTime;

            if (isTimerMode && displayTime <= 0) {
                displayTime = 0;
                tvTime.setText("00:00:00.000");
                sendNotification();
                resetAction();
                return;
            }

            int secs = (int) (displayTime / 1000);
            int mins = secs / 60;
            int hrs = mins / 60;
            secs = secs % 60;
            int milliseconds = (int) (displayTime % 1000);
            
            if (isBatterySaveMode) {
                // In battery save mode, we only update every second and hide milliseconds
                tvTime.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", hrs, mins % 60, secs));
                handler.postDelayed(this, 1000);
            } else {
                tvTime.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d.%03d", hrs, mins % 60, secs, milliseconds));
                handler.postDelayed(this, 30); // ~33 FPS for smooth millisecond update
            }
        }
    };

    private void updateDailyStats() {
        long totalMs = dao.getTotalStudyTimeToday();
        long totalMins = totalMs / (60 * 1000);
        tvDailyStats.setText("Total Belajar Hari Ini: " + totalMins + " menit");
    }

    private void updateHistoryList() {
        adapter.swapCursor(dao.getAllSessions());
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel("timer_channel", "Timer Notification", NotificationManager.IMPORTANCE_HIGH);
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) manager.createNotificationChannel(channel);
        }
    }

    private void sendNotification() {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "timer_channel")
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Timer Selesai!")
                .setContentText("Sesi belajar Pomodoro Anda telah berakhir.")
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true);
        NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        if (manager != null) manager.notify(1, builder.build());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        dao.close();
    }
}
