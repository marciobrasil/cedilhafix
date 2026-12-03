package com.marci.cedilha;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

public class MainActivity extends Activity {
    private CheckBox mConsent;
    private Button mOpenSettings;
    private TextView mStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mConsent = (CheckBox) findViewById(R.id.consent);
        mOpenSettings = (Button) findViewById(R.id.open_settings);
        mStatus = (TextView) findViewById(R.id.status);

        mConsent.setOnCheckedChangeListener((buttonView, isChecked) ->
                mOpenSettings.setEnabled(isChecked));

        mOpenSettings.setOnClickListener(view ->
                startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        mStatus.setText(isServiceEnabled() ? R.string.status_on : R.string.status_off);
    }

    private boolean isServiceEnabled() {
        String enabled = Settings.Secure.getString(getContentResolver(),
                Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES);
        if (enabled == null) {
            return false;
        }
        String pkg = getPackageName();
        String full = pkg + "/" + CedilhaService.class.getName();
        String shortForm = pkg + "/." + CedilhaService.class.getSimpleName();
        for (String part : enabled.split(":")) {
            if (part.equalsIgnoreCase(full) || part.equalsIgnoreCase(shortForm)) {
                return true;
            }
        }
        return false;
    }
}
