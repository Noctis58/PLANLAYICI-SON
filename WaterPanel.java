package com.benim.planlayici;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class WaterPanel {
    static final String CH = "su_paneli";
    static final String PREF = "planlayici_su";
    static final int ID = 7001;

    static String today() {
        return new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date());
    }

    static void ensureDay(SharedPreferences sp) {
        if (!today().equals(sp.getString("day", ""))) {
            sp.edit().putString("day", today()).putInt("pend", 0).putInt("total", 0).apply();
        }
    }

    static PendingIntent drinkIntent(Context c, int ml, int code) {
        Intent i = new Intent(c, WaterReceiver.class);
        i.setAction("com.benim.planlayici.DRINK");
        i.putExtra("ml", ml);
        int flags = PendingIntent.FLAG_UPDATE_CURRENT;
        if (Build.VERSION.SDK_INT >= 23) flags |= PendingIntent.FLAG_IMMUTABLE;
        return PendingIntent.getBroadcast(c, code, i, flags);
    }

    static void post(Context c) {
        SharedPreferences sp = c.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        ensureDay(sp);
        int ml = sp.getInt("total", 0) + sp.getInt("pend", 0);
        NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
        if (nm == null) return;
        if (Build.VERSION.SDK_INT >= 26) {
            nm.createNotificationChannel(new NotificationChannel(CH, "Su paneli", NotificationManager.IMPORTANCE_LOW));
        }
        int flags = PendingIntent.FLAG_UPDATE_CURRENT;
        if (Build.VERSION.SDK_INT >= 23) flags |= PendingIntent.FLAG_IMMUTABLE;
        Intent launch = c.getPackageManager().getLaunchIntentForPackage(c.getPackageName());
        String text = "Bugün " + String.format(Locale.US, "%.2f", ml / 1000.0).replace('.', ',') + " L · " + (ml / 250) + " bardak";
        NotificationCompat.Builder b = new NotificationCompat.Builder(c, CH)
                .setSmallIcon(c.getApplicationInfo().icon)
                .setContentTitle("Su paneli")
                .setContentText(text)
                .setOngoing(true)
                .setOnlyAlertOnce(true)
                .addAction(0, "+250 ml", drinkIntent(c, 250, 11))
                .addAction(0, "+500 ml", drinkIntent(c, 500, 12));
        if (launch != null) {
            b.setContentIntent(PendingIntent.getActivity(c, 2, launch, flags));
        }
        Notification n = b.build();
        nm.notify(ID, n);
    }

    static void hide(Context c) {
        NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
        if (nm != null) nm.cancel(ID);
    }
}
