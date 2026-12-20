package com.android.launcher3.qsb;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import com.android.launcher3.Utilities;

public class AssistantIconView extends ImageView {

    private static final String TAG = "AssistantIconView";

    public AssistantIconView(Context context, AttributeSet attrs) {
        super(context, attrs);
        setScaleType(ScaleType.CENTER);
        setListener(context);
    }

    public AssistantIconView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        setScaleType(ScaleType.CENTER);
        setListener(context);
    }

    public void setListener(Context context) {
        setOnClickListener(view -> {
            // The Google app only accepts VOICE_COMMAND while a Bluetooth headset is connected
            // and silently finishes otherwise, so open its voice search with VOICE_ASSIST.
            Intent intent = new Intent(Utilities.isMusicSearchEnabled(context)
                    ? "com.google.android.googlequicksearchbox.MUSIC_SEARCH"
                    : Intent.ACTION_VOICE_ASSIST)
                    .setPackage(Utilities.GSA_PACKAGE)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            try {
                context.startActivity(intent);
            } catch (ActivityNotFoundException e) {
                Log.w(TAG, "No activity found for " + intent.getAction(), e);
            }
        });
    }
}
