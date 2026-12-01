package com.baidu.navisdk.p159ui.widget.debug;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityResultUtil {
    private static ActivityResultUtil mInstance;
    private Callback mCallback;

    public interface Callback {
        void onActivityForResult(int i10, int i11, Intent intent);
    }

    private ActivityResultUtil() {
    }

    public static ActivityResultUtil getInstance() {
        if (mInstance == null) {
            mInstance = new ActivityResultUtil();
        }
        return mInstance;
    }

    public void onActivityResult(int i10, int i11, Intent intent) {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onActivityForResult(i10, i11, intent);
        }
        this.mCallback = null;
    }

    public void startActivityForResult(Activity activity, Intent intent, int i10, Callback callback) {
        if (activity == null) {
            return;
        }
        this.mCallback = callback;
        activity.startActivityForResult(intent, i10);
    }
}
