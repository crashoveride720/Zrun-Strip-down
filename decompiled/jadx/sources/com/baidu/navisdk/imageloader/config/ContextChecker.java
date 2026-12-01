package com.baidu.navisdk.imageloader.config;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class ContextChecker {
    public static boolean check(Context context) {
        return isValidContext(context);
    }

    private static boolean isValidContext(Context context) {
        if (context == null) {
            return false;
        }
        if (!(context instanceof Activity)) {
            return true;
        }
        Activity activity = (Activity) context;
        return (activity.isDestroyed() || activity.isFinishing()) ? false : true;
    }
}
