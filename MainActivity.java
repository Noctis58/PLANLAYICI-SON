package com.benim.planlayici;

import android.os.Bundle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(WaterPanelPlugin.class);
        super.onCreate(savedInstanceState);
    }
}
