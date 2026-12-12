package com.benim.planlayici;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

public class WaterReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context c, Intent i) {
        int ml = i.getIntExtra("ml", 250);
        SharedPreferences sp = c.getSharedPreferences(WaterPanel.PREF, Context.MODE_PRIVATE);
        WaterPanel.ensureDay(sp);
        sp.edit().putInt("pend", sp.getInt("pend", 0) + ml).apply();
        WaterPanel.post(c);
    }
}
