package com.sambal0x.vulncontacts;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String CHANNEL_ID = "vuln_channel";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        createVulnerableNotification();
    }

    private void createVulnerableNotification() {
        // Vulnerable mutable PendingIntent
        Intent baseIntent = new Intent(); // Target activity
        PendingIntent vulnerablePI = PendingIntent.getActivity(
                this,
                0,
                baseIntent,
                PendingIntent.FLAG_UPDATE_CURRENT //| PendingIntent.FLAG_MUTABLE
        );


        // Create notification channel for Android 8+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID, "Vulnerable Channel", NotificationManager.IMPORTANCE_DEFAULT);
            NotificationManager nm = getSystemService(NotificationManager.class);
            nm.createNotificationChannel(channel);
        }

        // Build and show notification
        Notification notification = new Notification.Builder(this, CHANNEL_ID)
                .setContentTitle("Vulnerable Notification")
                .setContentText("Welcome to Android App Hacking Mastery!")
                .setSmallIcon(R.drawable.ic_launcher_foreground)
                .setContentIntent(vulnerablePI)
                .build();

        NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        nm.notify(1, notification);
    }
}
