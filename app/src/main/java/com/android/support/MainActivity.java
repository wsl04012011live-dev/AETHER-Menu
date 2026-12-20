package com.android.support;

import android.app.Activity;
import android.os.Bundle;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Launch mod menu directly for standalone testing without permission checks
        Main.StartWithoutPermission(this);
    }
}
