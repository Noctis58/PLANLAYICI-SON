package com.benim.planlayici;

import android.content.Context;
import android.content.SharedPreferences;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "WaterPanel")
public class WaterPanelPlugin extends Plugin {

    @PluginMethod
    public void sync(PluginCall call) {
        Integer total = call.getInt("total", 0);
        Boolean post = call.getBoolean("post", false);
        SharedPreferences sp = getContext().getSharedPreferences(WaterPanel.PREF, Context.MODE_PRIVATE);
        WaterPanel.ensureDay(sp);
        int pend = sp.getInt("pend", 0);
        int nt = (total == null ? 0 : total) + pend;
        sp.edit().putInt("pend", 0).putInt("total", nt).apply();
        if (pend > 0 || (post != null && post)) {
            WaterPanel.post(getContext());
        }
        JSObject r = new JSObject();
        r.put("added", pend);
        r.put("total", nt);
        call.resolve(r);
    }

    @PluginMethod
    public void hide(PluginCall call) {
        WaterPanel.hide(getContext());
        call.resolve();
    }
}
